package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.Class.forName;

public class  DatabaseUtils {

    private static Connection conn = null;

    public static Connection getConnection(){
        try{
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/postgres";
            String userName = "postgres";
            String password = "root";

            conn = DriverManager.getConnection(url,userName,password);
//            if(conn.isValid(2)){
//                System.out.println("Connected to database successfully");
//            }
        }catch(ClassNotFoundException | SQLException e ){
            throw new RuntimeException(e);
        }
        return conn;
    }
}
