
package Canteen;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/canteen_db";

        String user = "root";
        String password = "adarsh@2007";

        return DriverManager.getConnection(url, user, password);
    }
}
