package largestfilelocator;

import java.io.IOException;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MainApp extends Application {

    LargestFileLocatorController controller;
    
    @Override
    public void start(Stage primaryStage) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("LargestFileLocator.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("LargestFileLocatorCSS.css").toExternalForm());
            controller = loader.getController();
            FileInfo fileInfo = new FileInfo();
            DirectoryVisitor dirVisitor = new DirectoryVisitor();
            controller.setModel(fileInfo, dirVisitor);

            primaryStage.setTitle("Largest File Locator");
            primaryStage.setScene(scene);
            Image icon = new Image("/res/imgs/file.png");
            primaryStage.getIcons().add(icon);

            primaryStage.setMinWidth(690);
            primaryStage.setMinHeight(270);

            primaryStage.show();
            
            primaryStage.setOnCloseRequest(
             (event) -> {
                 Platform.exit();
                 System.exit(0);
             }
            );

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            System.out.println(ex.getCause());
            ex.printStackTrace();
        }
    }//start

    public static void main(String[] args) {
        launch(args);
    }

}//class MainApp
