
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
import javafx.scene.control.Button;
import javafx.geometry.*;
import javafx.scene.layout.*;

public class DescrabblerDB extends Application {
    
    private static int[] values = {
        1, 3, 3, 2, 1, 4, 2, 4, 1, 8, 5, 1, 3, 1, 1, 3, 10,
        1, 1, 1, 1, 4, 4, 8, 4, 10
    };
  
     @Override
    public void start(Stage stage) {
        
        var inputButton = new Button("Input");
        var optionsButton = new Button("Options");
        var adminButton = new Button("Admin");

        inputButton.setOnAction(event -> System.out.println("main area"));
        StackPane root = new StackPane();
        HBox buttonBox = new HBox(100);
        
        buttonBox.setPadding(new Insets(50, 50, 50, 50));
        buttonBox.setAlignment(Pos.TOP_CENTER);
        
        inputButton.setPrefWidth(150);
        inputButton.setPrefHeight(50);
        inputButton.setStyle("-fx-font-size: 24px;");
        
        optionsButton.setPrefWidth(150);
        optionsButton.setPrefHeight(50);
        optionsButton.setStyle("-fx-font-size: 24px;");
        
        adminButton.setPrefWidth(150);
        adminButton.setPrefHeight(50);
        adminButton.setStyle("-fx-font-size: 24px;");
        
        var label = new Label("This window appearing means that"
                + " Descrabbler is running in JavaFX.");
        label.setStyle("-fx-font-size: 24px;");
        
        
        buttonBox.getChildren().addAll(inputButton, optionsButton, adminButton);
        root.getChildren().addAll(label, buttonBox);
        
        var scene = new Scene(new StackPane(root), 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    
    public static void main(String[] args) {
        launch();
    String wordsPath = 
            "src/main/java/com/mycompany/mavenproject3/descrabblerWordList.txt";
    Path wordList = Path.of
        ("src/main/java/com/mycompany/mavenproject3/descrabblerWordList.txt");
        Scanner input = new Scanner(System.in);
        //input page
        String main = "";
        System.out.println("Welome to Descrabbler!");
        while (!"-".equals(main)) {

        System.out.println("! for input");
        System.out.println("@ to login");
        System.out.println("* for options");
        System.out.println("+ to append");
        System.out.println("- to exit");
        
        main = input.next();
        if ("!".equals(main)) {
        
        System.out.println("Enter letters:");
        
        input.nextLine();
        String enteredLetters = input.nextLine().toLowerCase();
        
        List<String> validWords = getWords(wordsPath, enteredLetters);

        if (validWords.isEmpty()) {
            System.out.println("N/A - 0 points");
        }
        
        if (changeOrder == false) {
            validWords.sort((a, b) -> getValue(b) - getValue(a)); 
        }
        else {
            validWords.sort((a, b) -> getValue(a) - getValue(b));
        }
        for (String word : validWords) {
            System.out.println(word + " - " + getValue(word) + " points");
        }
        
        // end input
        }
        if ("*".equals(main)) {
            if (changeOrder == false) {
                System.out.println("Words are being sorted in descending"
                        + " point value");
            }
            else {
                System.out.println("Words are being sorted in ascending"
                        + " point value");
            }
            System.out.println("Enter DESC for descending sort order or ASC"
                    + " for ascending sort order:");
            String sort = input.next();
            if ("DESC".equals(sort)) {
                changeOrder = false;
            }
            else if ("ASC".equals(sort)) {
                changeOrder = true;
            }
            else {
                System.out.println("Invalid, order unchanged");
            }
            
            System.out.println("Enter starting letter(s), or - for default:");
            firstLetterSelect = input.next();
            if ("-".equals(firstLetterSelect)) {
                firstLetterSelect = "";
            }
            
            System.out.println("Enter ending letter(s), or - for default:");
            lastLetterSelect = input.next();
            if ("-".equals(lastLetterSelect)) {
                lastLetterSelect = "";
            }
            
            System.out.println("Enter minimum word length:");
            minLength = input.nextInt();
            
            System.out.println("Enter maximum word length:");
            maxLength = input.nextInt();
            
            boolean valueChanger = true;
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
                }

                }
        }
        //end options
        
        if("+".equals(main)) {
            System.out.println("Enter a new word for the accepted words list:");
            String newWordEntry = input.next();
            try {
            String listContents = Files.readString(wordList); 

            String[] existingWords = listContents.split("\\s+");
            if (Arrays.asList(existingWords).contains(newWordEntry)) {
                System.out.println("Word already exists in list!");
            }
            else{try {String wordUpdate = "\n" + newWordEntry; 

    Files.writeString(Path.of(wordsPath), wordUpdate, 
            StandardOpenOption.APPEND);
            System.out.println(wordUpdate + " has been added to the list");
    }
    catch (IOException e) {
    System.err.println("Could not update list"); } } }
          catch (IOException e){
                System.out.println("Could not verify input");
            } 
        }
        //end add
        }
    }
    
        //options
        public static boolean changeOrder = false; //changes asc/desc sort
        
        
        public static int maxLength = 100;
        
        public static int minLength = 1;
        
        public static String firstLetterSelect = ""; //first letter
        
        public static String lastLetterSelect = ""; //last letter

   
    
    
    public class Login {
    }
    
    
    //word list update demo
   
    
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
