package dao;

import database.DBConnection;
import model.FoodItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodDAO {

    public boolean addFoodItem(FoodItem foodItem) {

        String query =
                "INSERT INTO food_items(name,category,price) VALUES(?,?,?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, foodItem.getName());
            ps.setString(2, foodItem.getCategory());
            ps.setDouble(3, foodItem.getPrice());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean updateFoodItem(FoodItem foodItem) {

        String query =
                "UPDATE food_items SET name=?, category=?, price=? WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, foodItem.getName());
            ps.setString(2, foodItem.getCategory());
            ps.setDouble(3, foodItem.getPrice());
            ps.setInt(4, foodItem.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteFoodItem(int id) {

        String query =
                "DELETE FROM food_items WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public FoodItem getFoodItemById(int id) {

        String query =
                "SELECT * FROM food_items WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new FoodItem(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<FoodItem> getAllFoodItems() {

        List<FoodItem> foodList =
                new ArrayList<>();

        String query =
                "SELECT * FROM food_items ORDER BY name";

        try (
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query)
        ) {

            while (rs.next()) {

                foodList.add(
                        new FoodItem(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("category"),
                                rs.getDouble("price")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return foodList;
    }

    public List<FoodItem> searchFoodItems(String keyword) {

        List<FoodItem> foodList =
                new ArrayList<>();

        String query =
                "SELECT * FROM food_items WHERE name LIKE ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                foodList.add(
                        new FoodItem(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("category"),
                                rs.getDouble("price")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return foodList;
    }
}