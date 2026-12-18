/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FlowerRepository {
public List<Flower> getAll() throws SQLException {
        List<Flower> list = new ArrayList<>();
        String sql = """
                     SELECT Id, Name, Category, Price, Quantity 
                     FROM Flowers
                     """;

        try (Connect db = new Connect();
             PreparedStatement stmt = db.getConnection().prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Flower(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Category"),
                        rs.getDouble("Price"),
                        rs.getInt("Quantity")
                ));
            }
        }
        return list;
    }

    public List<Flower> searchByName(String keyword) throws SQLException {
        List<Flower> list = new ArrayList<>();
        String sql = """
                     SELECT Id, Name, Category, Price, Quantity 
                     FROM Flowers 
                     WHERE Name LIKE ?
                     """;

        try (Connect db = new Connect();
             PreparedStatement stmt = db.getConnection().prepareStatement(sql)) {

            stmt.setString(1, "%" + keyword + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new Flower(
                            rs.getInt("Id"),
                            rs.getString("Name"),
                            rs.getString("Category"),
                            rs.getDouble("Price"),
                            rs.getInt("Quantity")
                    ));
                }
            }
        }
        return list;
    }

    public void insert(Flower flower) throws SQLException {
        String sql = """
                     INSERT INTO Flowers (Name, Category, Price, Quantity) 
                     VALUES (?, ?, ?, ?)
                     """;

        try (Connect db = new Connect();
             PreparedStatement stmt = db.getConnection().prepareStatement(sql)) {

            stmt.setString(1, flower.getName());
            stmt.setString(2, flower.getCategory());
            stmt.setDouble(3, flower.getPrice());
            stmt.setInt(4, flower.getQuantity());
            stmt.executeUpdate();
        }
    }

    public void update(Flower flower) throws SQLException {
        String sql = """
                     UPDATE Flowers 
                     SET Name = ?, Category = ?, 
                     Price = ?, Quantity = ? WHERE Id = ?
                     """;

        try (Connect db = new Connect();
             PreparedStatement stmt = db.getConnection().prepareStatement(sql)) {

            stmt.setString(1, flower.getName());
            stmt.setString(2, flower.getCategory());
            stmt.setDouble(3, flower.getPrice());
            stmt.setInt(4, flower.getQuantity());
            stmt.setInt(5, flower.getId());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = """
                     DELETE FROM Flowers 
                     WHERE Id = ?
                     """;

        try (Connect db = new Connect();
             PreparedStatement stmt = db.getConnection().prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

}