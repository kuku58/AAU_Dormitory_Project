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
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SignUpController {

    @FXML
    private TextField firstname;
    @FXML
    private TextField lastname;
    @FXML
    private TextField username;
    @FXML
    private TextField email;
    @FXML
    private PasswordField password;
    @FXML
    private Label signupMessage;




    public void login(ActionEvent event) {

        try {
            Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // current stage
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void signUp(ActionEvent event){
        if(firstname.getText().isEmpty() || lastname.getText().isEmpty() || username.getText().isEmpty()|| email.getText().isEmpty()||password.getText().isEmpty()){
            signupMessage.setText("Error, Please fill all the fields");
        }
        else{
            signUpData();
        }


    }

    public void signUpData() {

        String firstnameText = firstname.getText();
        String lastnameText = lastname.getText();
        String usernameText = username.getText();
        String emailText = email.getText();
        String passwordText = password.getText();



        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();


        try{
            String myData = "INSERT INTO accounts(firstname, lastname, username, email, password) VALUES(?,?,?,?,?)";

            PreparedStatement stmt = conn.prepareStatement(myData);

            stmt.setString(1, firstnameText); // 1st ? -> name
            stmt.setString(2, lastnameText);
            stmt.setString(3, usernameText);
            stmt.setString(4, emailText);
            stmt.setString(5, passwordText);

            int rowsInserted = stmt.executeUpdate();
            if(rowsInserted > 0) {
                signupMessage.setText("Signup Successful");
                firstname.clear();
                lastname.clear();
                email.clear();
                username.clear();
                password.clear();
            }

            stmt.close();
            conn.close();

        } catch(Exception e){
            e.printStackTrace();
            e.getCause();
        }

    }



}
