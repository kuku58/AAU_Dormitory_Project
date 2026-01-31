package MyDorm;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ApplyController {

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
    private Button applyButton;


    @FXML
    public void initialize() {
        categoryComboBox.getItems().setAll(category.values());
        genderComboBox.getItems().setAll(gender.values());
        yearComboBox.getItems().setAll(year.values());
        campusComboBox.getItems().setAll(campus.values());
        cityComboBox.getItems().setAll(city.values());
        subcityComboBox.getItems().setAll(subcity.values());
        woredaComboBox.getItems().setAll(woreda.values());

        applyButton.setOnAction(e -> Apply());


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



    public void Apply() {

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
        String loggedInUsername = Controller.getInstance().getUsername();



        try  {
                String sql = "INSERT INTO AAUStudents (firstname, lastname, phoneNumber, gender, IdNumber, campus, year, category, city, subcity, woreda, username) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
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
                stmt.setString(12, loggedInUsername);

                int rows = stmt.executeUpdate();
                if (rows > 0) {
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

                    applyMessage.setText("Application successfully completed");
                } else {
                    applyMessage.setText("Application failed.");
                }

        } catch (Exception ex) {
                ex.printStackTrace();
            }
        }


    }

