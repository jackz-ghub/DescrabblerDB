
package com.mycompany.mavenproject3;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.nio.file.StandardOpenOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.geometry.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

public class DescrabblerDB extends Application {
    
    private static int[] values = {
        1, 3, 3, 2, 1, 4, 2, 4, 1, 8, 5, 1, 3, 1, 1, 3, 10,
        1, 1, 1, 1, 4, 4, 8, 4, 10
    };
    String wordsPath = 
            "src/main/java/com/mycompany/mavenproject3/descrabblerWordList.txt";
    Path wordList = Path.of
        ("src/main/java/com/mycompany/mavenproject3/descrabblerWordList.txt");
        Scanner input = new Scanner(System.in);
        //input page
        String main = "";
  
     @Override
    public void start(Stage stage) {
        
        var inputButton = new Button("Input");
        var optionsButton = new Button("Options");
        var adminButton = new Button("Admin");

        var siteLabel = new Label("Descrabbler");
        siteLabel.setStyle("-fx-font-size: 24px;");

        var orderButtonsLabel = new Label("Order: Descending");
        orderButtonsLabel.setStyle("-fx-font-size: 15px;");
        ToggleGroup orderButtons = new ToggleGroup();
	RadioButton orderAsc = new RadioButton();
	orderAsc.setText("Ascending");
	orderAsc.setToggleGroup(orderButtons);
        orderAsc.setStyle("-fx-font-size: 18px;");
	RadioButton orderDesc = new RadioButton();
	orderDesc.setText("Descending");
	orderDesc.setToggleGroup(orderButtons);
        orderDesc.setStyle("-fx-font-size: 18px;");
        orderDesc.setSelected(true);
        
        var minLengthLabel = new Label("Minimum Length:");
        minLengthLabel.setStyle("-fx-font-size: 15px;");
        Spinner minLengthCount = new Spinner(1, 50, 1);
        var maxLengthLabel = new Label("Maximum Length:");
        maxLengthLabel.setStyle("-fx-font-size: 15px;");
        Spinner maxLengthCount = new Spinner(1, 50, 50);
        
        var startingLettersLabel = new Label("Only show words starting with:");
        startingLettersLabel.setStyle("-fx-font-size: 15px;");
        TextField startingLetters = new TextField();
        var endingLettersLabel = new Label("Only show words ending with:");
        endingLettersLabel.setStyle("-fx-font-size: 15px;");
        TextField endingLetters = new TextField();
        
        StackPane input = new StackPane();
        StackPane options = new StackPane();
        StackPane admin = new StackPane();
        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-background-color: #f7DEB7;");
        siteLabel.setStyle("-fx-text-fill: #DE552C;"
                + "-fx-font-size: 36px;");
        
        HBox buttonBox = new HBox(100);
        VBox siteHeader = new VBox(5);
        VBox inputBox = new VBox(5);
        HBox adminAdd = new HBox(10);
        VBox adminBox = new VBox(10);
        VBox orderOptions = new VBox(10);
        VBox wordLengths = new VBox(10);
        VBox requiredLetters = new VBox(10);
        HBox allOptions = new HBox(10);
        
        buttonBox.setAlignment(Pos.TOP_CENTER);
        buttonBox.setPadding(new Insets(25, 50, 50, 50));
        inputBox.setPadding(new Insets(0, 50, 0, 50));
        orderOptions.setPadding(new Insets(50, 25, 0, 25));
        wordLengths.setPadding(new Insets(50, 25, 0, 25));
        requiredLetters.setPadding(new Insets(50, 25, 0, 25));
        allOptions.setAlignment(Pos.CENTER);
        
        adminBox.setPadding(new Insets(0, 50, 0, 50));
        siteLabel.setPadding(new Insets(50, 0, 0, 0));
        
        
        inputButton.setPrefWidth(150);
        inputButton.setPrefHeight(50);
        inputButton.setStyle("-fx-font-size: 24px;");
        
        optionsButton.setPrefWidth(150);
        optionsButton.setPrefHeight(50);
        optionsButton.setStyle("-fx-font-size: 24px;");
        
        adminButton.setPrefWidth(150);
        adminButton.setPrefHeight(50);
        adminButton.setStyle("-fx-font-size: 24px;");
       
        
        //input page
        TextField letterInput = new TextField();
        letterInput.setPromptText("Enter letters:");
        letterInput.setStyle("-fx-font-size: 24px;");
        letterInput.setPadding(new Insets(5, 5, 5, 5));
        letterInput.setAlignment(Pos.BOTTOM_CENTER);
        
        Label letterOutput = new Label();
        letterOutput.setStyle("-fx-font-size: 24px;");
        letterOutput.setPadding(new Insets(10, 0, 10, 100));
        
        letterInput.setOnAction(event -> {try {
        String letterResults = "";
        String enteredLetters = letterInput.getText().toLowerCase();
        
        int minValue = (Integer) minLengthCount.getValue();
        minLength = minValue - 1;
        int maxValue = (Integer) maxLengthCount.getValue();
        maxLength = maxValue + 1;
        
        firstLetterSelect = startingLetters.getText();
        lastLetterSelect = endingLetters.getText();
        
        List<String> validWords = getWords(wordsPath, enteredLetters);

        if (validWords.isEmpty()) {
            letterOutput.setText("N/A - 0 points");
        }
        
        if (changeOrder == false) {
            validWords.sort((a, b) -> getValue(b) - getValue(a)); 
        }
        else {
            validWords.sort((a, b) -> getValue(a) - getValue(b));
        }
        for (String word : validWords) {
            
            letterResults = letterResults + 
                    (word + " - " + getValue(word) + " points" + "\n");
            letterOutput.setText(letterResults);
        }
        }
        catch (NumberFormatException e) {
            letterOutput.setText("Invalid letters");
        } } );
        //end input
        
        //options page
        orderDesc.setOnAction (event ->  {
            changeOrder = false;
            orderButtonsLabel.setText("Order: Descending");
        });
        orderAsc.setOnAction (event -> {
            changeOrder = true;
            orderButtonsLabel.setText("Order: Ascending");
        });
        
        
        //end options
        
        
        //admin page
        TextField wordListInput = new TextField();
        wordListInput.setPromptText("Enter letters:");
        wordListInput.setStyle("-fx-font-size: 24px;");
        wordListInput.setPadding(new Insets(5, 5, 5, 5));
        wordListInput.setAlignment(Pos.BOTTOM_CENTER);
        
        Label adminLabel = new Label("Add word to list:");
        adminLabel.setStyle("-fx-font-size: 24px;");
        
        
        wordListInput.setOnAction(event -> {
        try {
            String newWordEntry = wordListInput.getText();
            String listContents = Files.readString(wordList);

            String[] existingWords = listContents.split("\\s+");
            if (Arrays.asList(existingWords).contains(newWordEntry.toLowerCase())) {
                adminLabel.setText("Word already exists in list!");
            } else {
                try {
                    String wordUpdate = newWordEntry.toLowerCase();

                    Files.writeString(Path.of(wordsPath), "\n" + wordUpdate,
                            StandardOpenOption.APPEND);
                    adminLabel.setText("\"" + wordUpdate 
                            + "\"" + " has been added to the list!");
                } catch (IOException e) {
                    adminLabel.setText("Could not update list");
                }
            }
        } catch (IOException e) {
            adminLabel.setText("Could not verify input");
        } } );

        
        //end admin
        
        buttonBox.getChildren().addAll(inputButton, optionsButton, adminButton);
        siteHeader.getChildren().addAll(siteLabel, buttonBox);
        siteHeader.setAlignment(Pos.TOP_CENTER);
        
        inputBox.getChildren().addAll(letterInput, letterOutput);
        input.getChildren().addAll(inputBox);
        
        orderOptions.getChildren().addAll(orderButtonsLabel, orderDesc, orderAsc);
        wordLengths.getChildren().addAll(minLengthLabel, minLengthCount,
                maxLengthLabel, maxLengthCount);
        requiredLetters.getChildren().addAll(startingLettersLabel, 
                startingLetters, endingLettersLabel, endingLetters);
        allOptions.getChildren().addAll(orderOptions, wordLengths, requiredLetters);
        options.getChildren().addAll(allOptions);
        
        adminBox.getChildren().addAll(adminLabel, wordListInput);
        admin.getChildren().addAll(adminBox);

        mainPane.setTop(siteHeader);
        mainPane.setCenter(input);
      
        
        var mainScene = new Scene(new BorderPane(mainPane), 800, 600);
       
        inputButton.setOnAction(event -> {
                letterInput.setText("");
                letterOutput.setText("");
                mainPane.setCenter(input);
        });
        optionsButton.setOnAction(event -> mainPane.setCenter(options));
        adminButton.setOnAction(event -> mainPane.setCenter(admin));
        
        
        
        stage.setScene(mainScene);
        stage.show();
    }

    
    public static void main(String[] args) {
        launch();
    }
    
        //options
        public static boolean changeOrder = false; //changes asc/desc sort
        
        public static int maxLength = 100;
        
        public static int minLength = 1;
        
        public static String firstLetterSelect = ""; //first letter
        
        public static String lastLetterSelect = ""; //last letter

        
         /*   boolean valueChanger = true;
                while (valueChanger == true){
                System.out.println("Change letter values? (Y/N)");
                if ("N".equals(input.next())) {
                    valueChanger = false;
                }
                else {
                    System.out.println("Enter letter:");
                    char letter = input.next().charAt(0);
                    int number = letter - 'a';
                    System.out.println("Enter new value:");
                    values[number]=input.nextInt(); 
                } */

    
    private static List<String> getWords(String wordsPath, 
    String enteredLetters) {
        ArrayList<String> result = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader
        (new FileReader(wordsPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                
                String possibleWord = line.toLowerCase();
                if (workableLetters(possibleWord, enteredLetters)) {
                    if (possibleWord.startsWith(firstLetterSelect) &&
                            possibleWord.endsWith(lastLetterSelect) &&
                            possibleWord.length() < maxLength &&
                            possibleWord.length() > minLength) {
                    result.add(possibleWord); }
                    
                }
            }
        }
        catch (IOException e) {
            System.err.println("Word list could not be accessed");
        }
        return result;
    }
    
    private static boolean workableLetters(String word, String enteredLetters) {
        int[] alphabet = new int[26];
        
        for (char x : enteredLetters.toCharArray()) {
            if (x >= 'a' && x <= 'z') alphabet [x - 'a']++;
        }
        for (char x : word.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                if (--alphabet[x-'a'] < 0)
                    return false;
            }   
        }
        return true;
    }
    
    private static int getValue(String word) {
        int letterValue = 0;
        
        for (char x: word.toCharArray()) {
            if (x >= 'a' && x <= 'z') {
                letterValue += values [x - 'a'];
            }
        }
        return letterValue;
    }
}
