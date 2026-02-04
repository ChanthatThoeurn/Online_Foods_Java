package Company.Online.Foods.dao;

import Company.Online.Foods.config.DbConfig;
import Company.Online.Foods.model.CustomerModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerImp implements CustomerDao {

    private final Connection conn;

    public CustomerImp() {
        this.conn = DbConfig.getInstance();
    }

    // ================= REGISTER =================
    @Override
    public int register(CustomerModel customer) {
        String sql = """
            INSERT INTO customers (username, phone, password)
            VALUES (?, ?, ?)
        """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customer.getUsername());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getPassword());

            return ps.executeUpdate(); // 1 = success
        } catch (SQLException e) {
            System.out.println("Register error: " + e.getMessage());
        }
        return 0;
    }

    // ================= LOGIN =================
    @Override
    public CustomerModel login(String username, String password) {
        String sql = """
            SELECT * FROM customers
            WHERE username = ? AND password = ?
        """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                CustomerModel customer = new CustomerModel();
                customer.setId(rs.getInt("id"));
                customer.setUsername(rs.getString("username"));
                customer.setPhone(rs.getString("phone"));
                customer.setPassword(rs.getString("password"));
                return customer;
            }
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }
}
