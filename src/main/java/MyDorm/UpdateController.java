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

public class UpdateController{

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
    private Button UpdateButton;
    Controller controller;





    @FXML
    public void initialize() {
        categoryComboBox.getItems().setAll(category.values());
        genderComboBox.getItems().setAll(gender.values());
        yearComboBox.getItems().setAll(year.values());
        campusComboBox.getItems().setAll(campus.values());
        cityComboBox.getItems().setAll(city.values());
        subcityComboBox.getItems().setAll(subcity.values());
        woredaComboBox.getItems().setAll(woreda.values());

        UpdateButton.setOnAction(e -> UpdateValues());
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


    public void UpdateValues(){

        String firstname = firstnameTextField.getText();
        String lastname = lastnameTextField.getText();
        String phone = phoneTextField.getText();
        String genderValue = genderComboBox.getValue().toString();
        String idNumber = IDTextField.getText();
        String campusValue = campusComboBox.getValue().toString();
        String yearValue = yearComboBox.getValue().toString();
        String categoryValue = categoryComboBox.getValue().toString();
        String cityValue = cityComboBox.getValue().toString();
        String subcityValue = subcityComboBox.getValue().toString();
        String woredaValue = woredaComboBox.getValue().getValue();

        DatabaseConnection connect = new DatabaseConnection();
        Connection conn = connect.getConnection();


        try{
            String sql = "UPDATE AAUStudents SET firstname = ?, lastname = ?, phoneNumber = ?, " +
                    "gender = ?, IdNumber = ?, campus = ?, year = ?, category = ?, " +
                    "city = ?, subcity = ?, woreda = ? WHERE username = ?";


            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, firstname);
            stmt.setString(2, lastname);
            stmt.setString(3, phone);
            stmt.setString(4, genderValue);
            stmt.setString(5, idNumber);
            stmt.setString(6, campusValue);
            stmt.setString(7, yearValue);
            stmt.setString(8, categoryValue);
            stmt.setString(9, cityValue);
            stmt.setString(10, subcityValue);
            stmt.setString(11, woredaValue);
             // WHERE condition

            int rowsInserted = stmt.executeUpdate();
            if(rowsInserted > 0) {
                firstnameTextField.clear();
                lastnameTextField.clear();
                phoneTextField.clear();
                IDTextField.clear();
                campusComboBox.getSelectionModel().clearSelection();
                subcityComboBox.getSelectionModel().clearSelection();
                woredaComboBox.getSelectionModel().clearSelection();
                cityComboBox.getSelectionModel().clearSelection();
                yearComboBox.getSelectionModel().clearSelection();
                categoryComboBox.getSelectionModel().clearSelection();
                genderComboBox.getSelectionModel().clearSelection();
                applyMessage.setText("Update Successful");

            }

            stmt.close();
            conn.close();

        } catch(Exception e){
            e.printStackTrace();
            e.getCause();
        }




    }


}
