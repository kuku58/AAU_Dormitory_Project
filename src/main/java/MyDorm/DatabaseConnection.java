package MyDorm;
import java.sql.Connection;
import java.sql.DriverManager;


public class DatabaseConnection {

    public Connection databaseLink;

    public Connection getConnection(){
        String databaseName ="mydb";
        String databaseUser ="root";
        String databasePassword ="5889";
        String url = "jdbc:mysql://localhost:3306/";

        try{
            databaseLink =  DriverManager.getConnection(url+databaseName,databaseUser,databasePassword);


        }catch(Exception e){
            e.printStackTrace();
            e.getMessage();
        }

        return databaseLink;

    }
}
