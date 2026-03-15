package dao;

import model.Order;
import model.OrderItem;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // -----------------------------
    // SAVE ORDER + ORDER ITEMS
    // -----------------------------
    public static int saveOrder(Order order) {

        String orderSQL = "INSERT INTO orders(total, gst, final_amount) VALUES(?, ?, ?)";
        String itemSQL = "INSERT INTO order_items(order_id, item_name, price, qty) VALUES(?, ?, ?, ?)";

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // TRANSACTION BEGIN

            // INSERT MAIN ORDER
            PreparedStatement psOrder = con.prepareStatement(orderSQL, Statement.RETURN_GENERATED_KEYS);
            psOrder.setDouble(1, order.getTotalAmount());
            psOrder.setDouble(2, order.getGst());
            psOrder.setDouble(3, order.getFinalAmount());
            psOrder.executeUpdate();

            ResultSet rs = psOrder.getGeneratedKeys();
            int orderId = -1;

            if (rs.next()) {
                orderId = rs.getInt(1);
            } else {
                con.rollback();
                return -1;
            }

            // INSERT ORDER ITEMS
            PreparedStatement psItem = con.prepareStatement(itemSQL);

            for (OrderItem item : order.getItems()) {
                psItem.setInt(1, orderId);
                psItem.setString(2, item.getName());
                psItem.setDouble(3, item.getPrice());
                psItem.setInt(4, item.getQuantity());
                psItem.addBatch();
            }

            psItem.executeBatch();
            con.commit(); // TRANSACTION COMMIT

            return orderId;

        } catch (Exception e) {
            e.printStackTrace();
            try { if (con != null) con.rollback(); } catch (Exception ignored) {}
            return -1;
        } finally {
            try { if (con != null) con.setAutoCommit(true); con.close(); } catch (Exception ignored) {}
        }
    }



    // -----------------------------
    // GET ALL ORDERS WITH ITEMS
    // -----------------------------
    public static List<Order> getAllOrders() {

        List<Order> orders = new ArrayList<>();

        String orderSql = "SELECT * FROM orders ORDER BY order_time DESC";
        String itemsSql = "SELECT item_name, price, qty FROM order_items WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psOrder = con.prepareStatement(orderSql);
             ResultSet rsOrder = psOrder.executeQuery()) {

            while (rsOrder.next()) {

                Order order = new Order();
                int orderId = rsOrder.getInt("id");

                order.setOrderId(orderId);
                order.setTotalAmount(rsOrder.getDouble("total"));
                order.setGst(rsOrder.getDouble("gst"));
                order.setFinalAmount(rsOrder.getDouble("final_amount"));

                // Get items of this order
                PreparedStatement psItem = con.prepareStatement(itemsSql);
                psItem.setInt(1, orderId);

                ResultSet rsItems = psItem.executeQuery();
                List<OrderItem> items = new ArrayList<>();

                while (rsItems.next()) {
                    OrderItem it = new OrderItem(
                            rsItems.getString("item_name"),
                            rsItems.getDouble("price"),
                            rsItems.getInt("qty")
                    );
                    items.add(it);
                }

                order.setItems(items);
                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }



    // -----------------------------
    // SUM OF SALES BETWEEN DATES
    // -----------------------------
    public static double getTotalSalesBetween(LocalDate start, LocalDate end) {

        String sql = "SELECT COALESCE(SUM(final_amount), 0) AS total FROM orders WHERE DATE(order_time) BETWEEN ? AND ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}
