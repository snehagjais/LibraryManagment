package com.example.demo;

import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;

@Repository
public class UserDAO {


    // ✅ Get ALL Users
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                list.add(new User(
                        (long) rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("address")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return list;
    }       

    // Get User by id
    public User getUserById(Long id) {
        String sql = "SELECT * FROM users where id=?";

        User userData = null;
        try (
                Connection conn = DBConnection.getConnection();
        ) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id.intValue());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                userData = new User(
                        (long) rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("address")

                );
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return userData;
    }

    public User getUserByName(String name) {
        String sql = "SELECT * FROM users where name=?";

        User userData = null;
        try (
                Connection conn = DBConnection.getConnection();
        ) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            //stmt.setInt(1, name.StringValue());
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                userData = new User(
                        (long) rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("address")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return userData;
    }

    // ==========================================
    // ✅ CREATE — Insert new user
    // ==========================================
    public int createUser(User user) {
        String sql = "INSERT INTO users (name, email, address) VALUES (?, ?,?)";

        try (
                Connection conn         = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getAddress());

            stmt.executeUpdate();

//            // ✅ Return generated ID
//            ResultSet keys = stmt.getGeneratedKeys();
//            if (keys.next()) {
//                return keys.getInt(1);
//            }

        } catch (SQLException e) {
            System.err.println("Save Error: " + e.getMessage());
        }
        return -1;
    }


    // ==========================================
    // ✅ UPDATE — Update user by ID
    // ==========================================
    public boolean update(int id, User user) {
        String sql = "UPDATE users SET name = ?, email = ?, address =? WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getAddress());
            stmt.setInt(4, id);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;   // true = updated, false = not found

        } catch (SQLException e) {
            System.err.println("Update Error: " + e.getMessage());
        }
        return false;
    }

    // ==========================================
    // ✅ DELETE — Delete user by ID
    // ==========================================
    public boolean deleteById(int id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;   // true = deleted, false = not found

        } catch (SQLException e) {
            System.err.println("Delete Error: " + e.getMessage());
        }
        return false;

    }
}
