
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
     
        BorderPane root = new BorderPane();
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);  
        gp.setPadding(new Insets(25,25,25,25));
        
        Label welcomeMessage = new Label("Welcome");
        Label error = new Label("ERROR");
        
        //label, text field, button and password field
        Label FirstName = new Label("First Name");
        TextField userFN = new TextField();
        Label LastName = new Label("Last Name");
        TextField userLN = new TextField();
        Label Email = new Label("Email :");
        TextField userEmail = new TextField();
        Label Password = new Label("Password :");
        PasswordField userpf = new PasswordField();
        Button Register = new Button("Register");
        Button clear = new Button("Clear");
        
        //clear button
        clear.setOnAction(event -> {
            userFN.clear();
            userLN.clear();
            userEmail.clear();
            userpf.clear();
        });
        
        //gridpane layout
        gp.add(FirstName, 0, 0);
        gp.add(LastName, 0,1 );
        gp.add(Email, 0, 2);
        gp.add(Password, 0, 3);
        gp.add(Register, 0, 4);
        gp.add(clear, 1, 4);
        gp.add(userFN, 1, 0);
        gp.add(userLN, 1, 1);
        gp.add(userEmail, 1, 2);
        gp.add(userpf, 1, 3);
        
        //scene
        root.setLeft(gp);
        Scene scene = new Scene(root,325, 325);
        stage.setScene(scene);
        stage.show();
    }
}
    

