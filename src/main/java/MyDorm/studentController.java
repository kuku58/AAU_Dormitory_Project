package MyDorm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class studentController  {

    @FXML
    private Tab applyTab;

    @FXML
    public void Apply(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("ApplyTab.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("Apply");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void Update(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("updateTab.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("Update");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void View(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("ViewTab.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("View Application");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void Delete(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("deleteApp.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("Delete Application");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @FXML private TextField titleField;
    @FXML private TextArea contentArea;
    @FXML private Label statusLabel;

    @FXML
    private void sendMessage() {
        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();
        String loggedInUsername = Controller.getInstance().getUsername();
        String sql = "INSERT INTO messages ( title, content,username) VALUES (?, ?, ?)";

        try {
             PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, titleField.getText());
            stmt.setString(2, contentArea.getText());
            stmt.setString(3, loggedInUsername);

            stmt.executeUpdate();
            statusLabel.setText("Message sent to proctor");
            titleField.clear();
            contentArea.clear();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean StudentWhoPay(){
        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();
        String loggedInUsername = Controller.getInstance().getUsername();
        String selfSponseredStudents;
        boolean isSponsered = false;
        String sql = "SELECT category FROM AAUStudents WHERE username = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, loggedInUsername);


            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                selfSponseredStudents = rs.getString("category");
                if((selfSponseredStudents.equals("SELF_SPONSORED"))){
                    isSponsered = true;

                }
                else{
                    isSponsered = false;

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSponsered;


    }

     @FXML
     private Label paymentMessage;
    @FXML
    private void RequestApproval() {

        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();
        String loggedInUsername = Controller.getInstance().getUsername();

        String sql = "INSERT INTO payments (username, receiptPath) VALUES (?, ?)";

        try  {
            PreparedStatement stmt = conn.prepareStatement(sql);

            if(selectedFile == null ){
                paymentMessage.setText("Please Upload a file First");

            }
            else{

                stmt.setString(1, loggedInUsername);
                stmt.setString(2, selectedFile.getAbsolutePath());

                int rowsInserted = stmt.executeUpdate();
                if(rowsInserted > 0) {
                    paymentMessage.setText("request sent to proctor");

                }
                else{
                    paymentMessage.setText("request Not sent to proctor");

                }

            }



            stmt.close();
            conn.close();





           // sendNotification();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    File selectedFile;

    @FXML
    private void uploadReceipt() {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
        );

        selectedFile = chooser.showOpenDialog(null);

        if (selectedFile != null) {
            paymentMessage.setText("Receipt uploaded successfully ✔");
        } else {
            paymentMessage.setText("Upload cancelled");
        }
    }


}
