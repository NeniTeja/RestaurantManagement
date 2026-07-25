package com.project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class RestaurantMethods {
    Connection connection = null;
    public void addMenuItem(String itemName, String category, double price) {
        connection = ConnectionManager.getConnection();
        String query = "insert into menu(item_name,category,price) values(?,?,?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, itemName);
            statement.setString(2, category);
            statement.setDouble(3, price);
            int count = statement.executeUpdate();
            if (count != 0) {
                connection.commit();
                System.out.println("Menu Item Added Successfully");
            } else {
                connection.rollback();
                System.out.println("Failed to Add Item");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void viewAllItems() {
        connection = ConnectionManager.getConnection();
        try {
            connection.setAutoCommit(true);
            String query = "select * from menu";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet set = statement.executeQuery();
            if (!set.next()) {
                System.out.println("Menu Item Not Found");
            }
            while (set.next()) {
                System.out.print(set.getInt(1) + " ");
                System.out.print(set.getString(2) + " ");
                System.out.print(set.getString(3) + " ");
                System.out.print(set.getDouble(4) + "\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updatePrice(int id, double price) {
        connection = ConnectionManager.getConnection();
        String query = "update menu set price=? where id=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setDouble(1, price);
            statement.setInt(2, id);
            int count = statement.executeUpdate();
            if (count != 0) {
                connection.commit();
                System.out.println("Price Updated Successfully");

            } else {
                connection.rollback();
                System.out.println("Record Not Found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void searchItem(int id) {
        connection = ConnectionManager.getConnection();
        try {
            connection.setAutoCommit(true);
            String query = "select * from menu where id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet set = statement.executeQuery();
            if (set.next()) {
                System.out.println("ID : " + set.getInt(1));
                System.out.println("Item Name : " + set.getString(2));
                System.out.println("Category : " + set.getString(3));
                System.out.println("Price : " + set.getDouble(4));
            } else {
                System.out.println("Item Not Found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteItem(int id) {
        connection = ConnectionManager.getConnection();
        try {
            connection.setAutoCommit(true);
            String query = "delete from menu where id=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            int count = statement.executeUpdate();
            if (count > 0) {
                System.out.println("Item Deleted Successfully");
            } else {
                System.out.println("Item Not Found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void searchItemByName(String itemname) {
        connection = ConnectionManager.getConnection();
        try {
            connection.setAutoCommit(true);
            String query = "select * from menu where item_name=?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, itemname);
            ResultSet set = statement.executeQuery();
            if (set.next()) {
                System.out.println("ID : " + set.getInt(1));
                System.out.println("Item Name : " + set.getString(2));
                System.out.println("Category : " + set.getString(3));
                System.out.println("Price : " + set.getDouble(4));
            } else {
                System.out.println("Item Not Found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}