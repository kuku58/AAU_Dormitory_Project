package MyDorm;

import javafx.fxml.FXML;

public class Controller
{
    private static Controller instance; // Singleton
    private String username;

    private Controller() {} // private constructor

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


}
