
package Canteen;

import java.sql.*;
import java.util.*;

public class UserDAO {

    // REGISTER USER

    public boolean register(User u) {

        String sql = "INSERT INTO canteen_users "
                   + "(username, password, email) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // LOGIN USER

    public boolean login(String username, String password) {

        String sql = "SELECT * FROM canteen_users "
                   + "WHERE username=? AND password=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // DISPLAY ALL USERS

    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        String sql = "SELECT id, username, email "
                   + "FROM canteen_users ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));

                list.add(u);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}
