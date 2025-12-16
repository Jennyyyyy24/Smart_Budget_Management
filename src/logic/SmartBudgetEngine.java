package logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;

public class SmartBudgetEngine {

    public static double getTotalIncome(int userId) {
        double total = 0;
        try (Connection conn = DBConnection.getConnection()) {
            String sql =
                "SELECT IFNULL(SUM(amount),0) FROM income WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    public static double getTotalExpenses(int userId) {
        double total = 0;
        try (Connection conn = DBConnection.getConnection()) {
            String sql =
                "SELECT IFNULL(SUM(amount),0) FROM expenses WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }

    public static double getBalance(int userId) {
        return getTotalIncome(userId) - getTotalExpenses(userId);
    }

    // 🔽 ADD INCOME LOGIC
    public static boolean addIncome(int userId, double amount, String date) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql =
                "INSERT INTO income (user_id, amount, date) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setDouble(2, amount);
            ps.setString(3, date);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 // 🔽 ADD EXPENSE LOGIC
    public static boolean addExpense(int userId, double amount, String date, String category) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql =
                "INSERT INTO expenses (user_id, amount, date, category) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setDouble(2, amount);
            ps.setString(3, date);
            ps.setString(4, category);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
 // 🔽 SIGNUP LOGIC
    public static boolean registerUser(String name, String email, String password) {
        try (Connection conn = DBConnection.getConnection()) {

            String sql =
                "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
