package Company.Online.Foods.dao;

import Company.Online.Foods.model.OrderModel;

import java.util.List;

public interface Order {
    int createOrder(OrderModel order);
    List<OrderModel> getAllOrders();
    List<OrderModel> searchOrders(String customerPhone, String paymentStatus);
    int updateOrderStatus(int orderId, String orderStatus);
    int updatePaymentStatus(int orderId, String paymentStatus);
    int deleteOrder(int id);
    int updateOrder(OrderModel order);
    OrderModel searchOrderById(int id);
}
