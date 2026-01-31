package MyDorm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteController {
    @FXML
    private Label DeleteMessage;

    public void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("student.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("Student");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void NotDeleted(){
        DeleteMessage.setText("Application Not deleted.");

    }

    public void DeleteStudent(){
        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();
        String loggedInUsername = Controller.getInstance().getUsername();



        try  {
            String sql = "DELETE FROM AAUStudents WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, loggedInUsername);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                DeleteMessage.setText("Application deleted.");


            } else {
                DeleteMessage.setText("Application Not deleted.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


}


