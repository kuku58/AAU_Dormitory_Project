package MyDorm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewController {

    @FXML
    private ComboBox<category> categoryComboBox;
    @FXML
    private ComboBox<gender> genderComboBox;
    @FXML
    private ComboBox<city> cityComboBox;
    @FXML
    private ComboBox<subcity> subcityComboBox;
    @FXML
    private ComboBox<woreda> woredaComboBox;
    @FXML
    private ComboBox<year> yearComboBox;
    @FXML
    private ComboBox<campus> campusComboBox;
    @FXML
    private TextField firstnameTextField;
    @FXML
    private TextField lastnameTextField;
    @FXML
    private TextField phoneTextField;
    @FXML
    private TextField IDTextField;
    @FXML
    private Label applyMessage;

    @FXML
    public void initialize() {
        setValues();


    }



    public void setValues() {


        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();
        String loggedInUsername = Controller.getInstance().getUsername();




        try  {
            String sql = "SELECT * FROM AAUStudents WHERE username = ? ";
            PreparedStatement stmt = conn.prepareStatement(sql);


// Set the parameter to the actual username
            stmt.setString(1, loggedInUsername);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                firstnameTextField.setText(rs.getString("firstname"));
                lastnameTextField.setText(rs.getString("lastname"));
                phoneTextField.setText(rs.getString("phoneNumber"));
                genderComboBox.setValue(gender.valueOf(rs.getString("gender").toUpperCase()));
                IDTextField.setText(rs.getString("IdNumber"));
                campusComboBox.setValue(campus.valueOf(rs.getString("campus").toUpperCase()));
                yearComboBox.setValue(year.valueOf(rs.getString("year").toUpperCase()));
                categoryComboBox.setValue(category.valueOf(rs.getString("category").toUpperCase()));
                cityComboBox.setValue(city.valueOf(rs.getString("city").toUpperCase()));
                subcityComboBox.setValue(subcity.valueOf(rs.getString("subcity").toUpperCase()));
                woredaComboBox.setValue(woreda.valueOf(rs.getString("woreda").toUpperCase()));
            }


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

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
}
