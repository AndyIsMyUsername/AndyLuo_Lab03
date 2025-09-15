
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author 6223602
 */
public class lab extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
     
        //setting up scene
        BorderPane root = new BorderPane();
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);  
        gp.setPadding(new Insets(25,25,25,25));
        
        //label, text field, button and password field
        Label welcomeMessage = new Label("Welcome");
        Label error = new Label("ERROR");
        Label FirstName = new Label("First Name");
        TextField userFN = new TextField();
        Label LastName = new Label("Last Name");
        TextField userLN = new TextField();
        Label Email = new Label("Email :");
        TextField userEmail = new TextField();
        Label Password = new Label("Password :");
        PasswordField userpf = new PasswordField();
        Button register = new Button("Register");
        Button clear = new Button("Clear");
        
        register.setDisable(false);
        
        //register button setOnAction
        register.setOnAction(event -> {
            
            
            if (!userFN.getText().isEmpty() ||
            !userEmail.getText().isEmpty() ||
            !userLN.getText().isEmpty() || 
            !userpf.getText().isEmpty()) {
                register.setDisable(true);
                return;
            }
            
            
            if (userEmail.getText().contains("@")&& userEmail.getText().contains(".")) {
                gp.add(welcomeMessage, 1, 5);
            } else {
                gp.add(error, 1, 5);
                Label label1 = new Label("Your email must contain a @ and ." );
                gp.add(label1, 1, 6);
            }
            
            boolean hasLetter = false;
            boolean hasDigit = false;
            
            for (char c : userpf.getText().toCharArray()) {
                if (Character.isLetter(c)) {
                    hasLetter = true;
                }
                
                if (Character.isDigit(c))
                    hasDigit = true;
            }
            
            if (!hasLetter || !hasDigit) {
                Label label2 = new Label("Your password must contain a letter and a number");
                gp.add(label2, 1, 7);
            }
            
        });
        
        gp.setOnMouseClicked(e -> {
            boolean allFilled = !userFN.getText().isEmpty()
                    && !userLN.getText().isEmpty()
                    && !userEmail.getText().isEmpty()
                    && !userpf.getText().isEmpty();
            register.setDisable(!allFilled);
        });
        
        
       
        
        //clear button
        clear.setOnAction(event -> {
            userFN.clear();
            userLN.clear();
            userEmail.clear();
            userpf.clear();
            register.setDisable(false);
        });
        
        //gridpane layout
        gp.add(FirstName, 0, 0);
        gp.add(LastName, 0,1 );
        gp.add(Email, 0, 2);
        gp.add(Password, 0, 3);
        gp.add(register, 0, 4);
        gp.add(clear, 1, 4);
        gp.add(userFN, 1, 0);
        gp.add(userLN, 1, 1);
        gp.add(userEmail, 1, 2);
        gp.add(userpf, 1, 3);
        
        //scene
        root.setCenter(gp);
        Scene scene = new Scene(root,500, 500);
        stage.setScene(scene);
        stage.show();
    }
}
    

