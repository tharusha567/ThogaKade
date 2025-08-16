
package thogakade.dao;

import thogakade.model.Item;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {
    public boolean add(Item i) throws SQLException {
        String sql = "INSERT INTO items (item_code, description, pack_size, unit_price, qty_on_hand) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, i.getItemCode());
            ps.setString(2, i.getDescription());
            ps.setString(3, i.getPackSize());
            ps.setDouble(4, i.getUnitPrice());
            ps.setInt(5, i.getQtyOnHand());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Item i) throws SQLException {
        String sql = "UPDATE items SET description=?, pack_size=?, unit_price=?, qty_on_hand=? WHERE item_code=?";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, i.getDescription());
            ps.setString(2, i.getPackSize());
            ps.setDouble(3, i.getUnitPrice());
            ps.setInt(4, i.getQtyOnHand());
            ps.setString(5, i.getItemCode());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String code) throws SQLException {
        String sql = "DELETE FROM items WHERE item_code=?";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Item> getAll() throws SQLException {
        List<Item> list = new ArrayList<>();
        String sql = "SELECT * FROM items";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Item i = new Item(
                    rs.getString("item_code"),
                    rs.getString("description"),
                    rs.getString("pack_size"),
                    rs.getDouble("unit_price"),
                    rs.getInt("qty_on_hand")
                );
                list.add(i);
            }
        }
        return list;
    }

    public Item findByCode(String code) throws SQLException {
        String sql = "SELECT * FROM items WHERE item_code=?";
        try (Connection con = DBConnection.getInstance();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Item(
                        rs.getString("item_code"),
                        rs.getString("description"),
                        rs.getString("pack_size"),
                        rs.getDouble("unit_price"),
                        rs.getInt("qty_on_hand")
                    );
                }
            }
        }
        return null;
    }
}
