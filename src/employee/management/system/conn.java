package employee.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {


    Connection connection;
    Statement statement;


    public conn(){
        try{
 Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employeemanagement?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "123456789"
            );
 statement=connection.createStatement();
 System.out.println("Database connected susccessfully");
    }catch(Exception e){
            e.printStackTrace();
            System.out.println("Database Connection Failed");

        }

        }

}
