
package thogakade.dao;

import thogakade.model.Customer;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    public boolean add(Customer c) throws SQLException {
        String sql = "INSERT INTO customers (customer_id, title, name, dob, salary, address, city, province, postal_code) VALUES (?,?,?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getId());
            ps.setString(2, c.getTitle());
            ps.setString(3, c.getName());
            ps.setDate(4, Date.valueOf(c.getDob()));
            ps.setDouble(5, c.getSalary());
            ps.setString(6, c.getAddress());
            ps.setString(7, c.getCity());
            ps.setString(8, c.getProvince());
            ps.setString(9, c.getPostalCode());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Customer c) throws SQLException {
        String sql = "UPDATE customers SET title=?, name=?, dob=?, salary=?, address=?, city=?, province=?, postal_code=? WHERE customer_id=?";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getTitle());
            ps.setString(2, c.getName());
            ps.setDate(3, Date.valueOf(c.getDob()));
            ps.setDouble(4, c.getSalary());
            ps.setString(5, c.getAddress());
            ps.setString(6, c.getCity());
            ps.setString(7, c.getProvince());
            ps.setString(8, c.getPostalCode());
            ps.setString(9, c.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String id) throws SQLException {
        String sql = "DELETE FROM customers WHERE customer_id=?";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Customer> getAll() throws SQLException {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Customer c = new Customer(
                    rs.getString("customer_id"),
                    rs.getString("title"),
                    rs.getString("name"),
                    rs.getDate("dob").toLocalDate(),
                    rs.getDouble("salary"),
                    rs.getString("address"),
                    rs.getString("city"),
                    rs.getString("province"),
                    rs.getString("postal_code")
                );
                list.add(c);
            }
        }
        return list;
    }

    public Customer findById(String id) throws SQLException {
        String sql = "SELECT * FROM customers WHERE customer_id=?";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Customer(
                        rs.getString("customer_id"),
                        rs.getString("title"),
                        rs.getString("name"),
                        rs.getDate("dob").toLocalDate(),
                        rs.getDouble("salary"),
                        rs.getString("address"),
                        rs.getString("city"),
                        rs.getString("province"),
                        rs.getString("postal_code")
                    );
                }
            }
        }
        return null;
    }
}
