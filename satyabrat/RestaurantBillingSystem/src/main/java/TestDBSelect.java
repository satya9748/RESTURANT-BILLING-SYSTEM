import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDBSelect {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/restaurantdb";
        String user = "root";
        String pass = "Satya@12345";

        try {
            // Load MySQL driver (works with MySQL 8.4)
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ SUCCESS: Connected to MySQL!");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM menu_items");

            System.out.println("\n--- Menu Items ---");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");

                System.out.println(id + "  |  " + name + "  |  ₹" + price);
            }

            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("❌ ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
