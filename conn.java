package bank_management_system;
import java.sql.*;
public class conn {
        Connection c;
        Statement s;
            public conn() {
                //Connection c;
                //Statement s;
                try {
                    c =DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "chirag tyagi");
                    s = c.createStatement();
                } catch (Exception e) {
                    System.out.println(e);
                }   
    }
    
}
