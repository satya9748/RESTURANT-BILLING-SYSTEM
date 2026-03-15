package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.MenuItem;

public class MenuDAO {

    // Fetch all menu items from database
    public static List<MenuItem> getMenu() {
        List<MenuItem> menuList = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM menu_items");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");

                // Create MenuItem object
                MenuItem item = new MenuItem(id, name, price);

                // Add to list
                menuList.add(item);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menuList;
    }
}
