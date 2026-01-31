package MyDorm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// This class in the controller of the login screen it implements the login and signup method from the User class
public class loginController {

    // Declare the FXML variables used in the login screen
    @FXML
    private Label errorLabel;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;






    public void login(ActionEvent event) {

        if(usernameField.getText().isBlank() == false && passwordField.getText().isBlank() == false) {
            String currentRole = loginData();
            openScreen(event, currentRole);
            Controller.getInstance().setUsername(usernameField.getText());
        }
        else{
            errorLabel.setText("Please enter username and password");
        }
    }



    public String loginData(){
        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();
        String role = "student";
        try{
            String myData =  "SELECT username, password, user_role FROM accounts WHERE username = ? AND password = ?";

            PreparedStatement stmt = conn.prepareStatement(myData);
            stmt.setString(1, usernameField.getText());
            stmt.setString(2, passwordField.getText());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                role = rs.getString("user_role");
                errorLabel.setText("Login Successfull");
            }
            else{
                errorLabel.setText("Wrong username or password");
            }

            stmt.close();
            conn.close();

        } catch(Exception e){
            e.printStackTrace();
            e.getCause();
        }

        return role;
    }


    public void signUp(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("signUp.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("Signup");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void openScreen(ActionEvent event, String role) {
        try {
            String fxmlFile = "";
            switch(role.toLowerCase()) {
                case "admin":
                    fxmlFile = "Admin.fxml";
                    break;
                case "student":
                    fxmlFile = "student.fxml";
                    break;
                case "proctor":
                    fxmlFile = "Proctor.fxml";
                    break;
            }

            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // get current window
            stage.setScene(new Scene(root));
            stage.setTitle(role.toUpperCase() + " Screen");
            stage.show();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }


}
