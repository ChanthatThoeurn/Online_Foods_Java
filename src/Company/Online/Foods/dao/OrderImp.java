package Company.Online.Foods.dao;

import Company.Online.Foods.config.DbConfig;
import Company.Online.Foods.model.OrderModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderImp implements Order {

    private final Connection conn;

    public OrderImp() {
        this.conn = DbConfig.getInstance();
    }

    // Create Order
    @Override
    public int createOrder(OrderModel order) {
        final String SQL = """
            INSERT INTO orders (
                item_id, customer_name, customer_phone, total_amount, order_status, payment_status
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setInt(1, order.getItemId()); // primitive int, safe
            pstm.setString(2, order.getCustomerName());
            pstm.setString(3, order.getCustomerPhone());
            pstm.setBigDecimal(4, order.getTotalAmount());
            pstm.setString(5, order.getOrderStatus());
            pstm.setString(6, order.getPaymentStatus());
            return pstm.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Create order error: " + e.getMessage());
            return 0;
        }
    }

    // Get All Orders
    @Override
    public List<OrderModel> getAllOrders() {
        final String SQL = """
            SELECT *
            FROM orders
            WHERE is_deleted = false
            ORDER BY order_id DESC
            """;

        List<OrderModel> orders = new ArrayList<>();
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(SQL)) {
            while (rs.next()) {
                OrderModel order = mapResultSetToOrder(rs);
                orders.add(order);
            }
        } catch (SQLException e) {
            System.out.println("Get all orders error: " + e.getMessage());
        }
        return orders;
    }

    // Search Orders by phone and/or payment status
    @Override
    public List<OrderModel> searchOrders(String customerPhone, String paymentStatus) {
        final String SQL = """
            SELECT *
            FROM orders
            WHERE is_deleted = false
              AND (? IS NULL OR customer_phone LIKE ?)
              AND (? IS NULL OR payment_status LIKE ?)
            ORDER BY order_id DESC
            """;

        List<OrderModel> orders = new ArrayList<>();
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setString(1, customerPhone);
            pstm.setString(2, customerPhone != null ? "%" + customerPhone + "%" : null);
            pstm.setString(3, paymentStatus);
            pstm.setString(4, paymentStatus != null ? "%" + paymentStatus + "%" : null);

            ResultSet rs = pstm.executeQuery();
            while (rs.next()) {
                orders.add(mapResultSetToOrder(rs));
            }
        } catch (SQLException e) {
            System.out.println("Search orders error: " + e.getMessage());
        }
        return orders;
    }

    // Search Order by ID
    @Override
    public OrderModel searchOrderById(int id) {
        final String SQL = "SELECT * FROM orders WHERE order_id = ? AND is_deleted = false";
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setInt(1, id);
            ResultSet rs = pstm.executeQuery();
            if (rs.next()) {
                return mapResultSetToOrder(rs);
            }
        } catch (SQLException e) {
            System.out.println("Search order by ID error: " + e.getMessage());
        }
        return null;
    }

    // 5️⃣ Update Order (status + payment)
    @Override
    public int updateOrder(OrderModel order) {
        final String SQL = """
            UPDATE orders
            SET order_status = ?, payment_status = ?, updated_at = CURRENT_TIMESTAMP
            WHERE order_id = ? AND is_deleted = false
            """;
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setString(1, order.getOrderStatus());
            pstm.setString(2, order.getPaymentStatus());
            pstm.setInt(3, order.getOrderId());
            return pstm.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Update order error: " + e.getMessage());
            return 0;
        }
    }
    //  Update Order Status only
    @Override
    public int updateOrderStatus(int orderId, String orderStatus) {
        final String SQL = """
            UPDATE orders
            SET order_status = ?, updated_at = CURRENT_TIMESTAMP
            WHERE order_id = ? AND is_deleted = false
            """;
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setString(1, orderStatus);
            pstm.setInt(2, orderId);
            return pstm.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Update order status error: " + e.getMessage());
            return 0;
        }
    }

    // Update Payment Status only
    @Override
    public int updatePaymentStatus(int orderId, String paymentStatus) {
        final String SQL = """
            UPDATE orders
            SET payment_status = ?, updated_at = CURRENT_TIMESTAMP
            WHERE order_id = ? AND is_deleted = false
            """;
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setString(1, paymentStatus);
            pstm.setInt(2, orderId);
            return pstm.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Update payment status error: " + e.getMessage());
            return 0;
        }
    }

    // Soft Delete Order
    @Override
    public int deleteOrder(int id) {
        final String SQL = """
            UPDATE orders
            SET is_deleted = true, updated_at = CURRENT_TIMESTAMP
            WHERE order_id = ?
            """;
        try (PreparedStatement pstm = conn.prepareStatement(SQL)) {
            pstm.setInt(1, id);
            return pstm.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Delete order error: " + e.getMessage());
            return 0;
        }
    }

    private OrderModel mapResultSetToOrder(ResultSet rs) throws SQLException {

        OrderModel order = new OrderModel();

        order.setOrderId(rs.getInt("order_id"));
        order.setItemId(rs.getInt("item_id"));
        order.setCustomerName(rs.getString("customer_name"));
        order.setCustomerPhone(rs.getString("customer_phone"));
        order.setTotalAmount(rs.getBigDecimal("total_amount"));
        order.setOrderStatus(rs.getString("order_status"));
        order.setPaymentStatus(rs.getString("payment_status"));
        order.setDeleted(rs.getBoolean("is_deleted"));

        Timestamp created = rs.getTimestamp("created_at");
        Timestamp updated = rs.getTimestamp("updated_at");

        order.setCreatedAt(created != null ? created.toLocalDateTime() : null);
        order.setUpdatedAt(updated != null ? updated.toLocalDateTime() : null);

        return order;
    }

}
