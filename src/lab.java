
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
        
        Label welcomeMessage = new Label("Welcome");
        Label error = new Label("ERROR");
        Label FirstName = new Label("First Name");
        Label LastName = new Label("Last Name");
        Label Email = new Label("Email :");
        Label Password = new Label("Password :");
        Label Register = new Label("Register");
        Label Clear = new Label("Clear");
    }
}
    

