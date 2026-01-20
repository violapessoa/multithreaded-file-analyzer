package largestfilelocator;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class LargestFileLocatorController implements Initializable {

    @FXML
    private Button btnLargestFile;
    @FXML
    private TextField txtDirInput;
    @FXML
    private TextField txtFileName;
    @FXML
    private TextField txtContainingDir;
    @FXML
    private TextField txtSize;
    @FXML
    private TextField txtLastModify;
    @FXML
    private ProgressIndicator progressIndicator;
    @FXML
    private Pane loadingOverlay;

    private FileInfo fileInfo;
    private DirectoryVisitor dirVisitor;

    public void setModel(FileInfo fileInfo, DirectoryVisitor dirVisitor) {
        this.fileInfo = fileInfo;
        this.dirVisitor = dirVisitor;
        fileInfo.addListener((fi) -> {
            updateFileInfoUI();
            btnLargestFile.setDisable(false);
        });
        fileInfo.addListener((fi) -> {
            progressIndicator.setVisible(false);
            loadingOverlay.setVisible(false);
        });
    }//setModel

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        txtDirInput.setText("");
    }

    @FXML
    private void onclickFindLargestFile(ActionEvent event) {
        try {
            dirVisitor.clearFile();
            String input = txtDirInput.getText();

            if (input.isBlank()) {
                throw new IllegalArgumentException("Directory path is empty.");
            }

            Path path = fileInfo.stringToPath(input);

            if (!Files.exists(path) || !Files.isDirectory(path)) {
                throw new IOException("Directory path is invalid.");
            }

            if (dirVisitor.isEmpty(path)) {

                showInformation();

            }

            btnLargestFile.setDisable(true);
            new DirectorySearchService(dirVisitor, path, fileInfo).start();
            loadingOverlay.setVisible(true);
            progressIndicator.setVisible(true);

        } catch (IllegalArgumentException ex) {

            showWarning();

        } catch (IOException ex) {

            showError();

        }
    }//onclickFindLargestFile

    private void showWarning() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Empty Path");
        alert.setContentText("Please enter a directory path.");
        alert.showAndWait();

    }//showWarning

    private void showError() {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Path");
        alert.setContentText(
                "Directory Path does not exist or is not a directory.");
        alert.showAndWait();
    }//showError

    private void showInformation() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Empty Directory");
        alert.setHeaderText(null);
        alert.setContentText("The selected directory is empty and contains no files.");
        alert.showAndWait();
    }//showInformation

    public Button getBtnLargestFile() {
        return btnLargestFile;
    }

    private void updateFileInfoUI() {
        if (!txtDirInput.getText().isBlank()) {
            txtFileName.setText(fileInfo.getFileName());
            txtContainingDir.setText(fileInfo.getContainerDir());
            txtSize.setText(String.valueOf(fileInfo.getFileSize()));
            txtLastModify.setText(fileInfo.getModifiedDate());
        }
    }//updateFileInfoUI

}//class LargestFileLocatorController
