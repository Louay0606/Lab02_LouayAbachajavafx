/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Lab02_LouayAbacha;

import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author 6313901
 */
public class JavaApplication1 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch (args);
    }

    @Override
    public void start(Stage PrimaryStage) throws Exception {
    
     BorderPane root = new BorderPane();
     
    //creating my labels  
    Label lblTop = new Label("Random Game");
    root.setTop(lblTop);
    Label lblBtm = new Label("Waiting...");
    root.setBottom(lblBtm);
    Label lblLeft = new Label(" ");
    Label lblRight = new Label(" ");
    root.setLeft(lblLeft);
    root.setRight(lblRight);
    
    //creating Vbox with image label
    VBox middle = new VBox();
    middle.setAlignment(Pos.CENTER);
    Label lblImage = new Label();
    middle.getChildren().add(lblImage);
    root.setCenter(middle);
    
    //Random number generator between 1 and 20
    Random rand = new Random();
    int randomNum = 101 +rand.nextInt(20);
    
    //create the filepath for the images
    String rdmPath = "file:src/" + randomNum +".jpg";
    
    Image image = new Image(rdmPath);
    lblImage.setGraphic(new ImageView(image));
    
   
    //Scene
    Scene scene = new Scene(root, 250 ,300);
    PrimaryStage.setTitle("java Games");
    PrimaryStage.setScene(scene);
    PrimaryStage.show();
    
    
    
    
    }
    
}
