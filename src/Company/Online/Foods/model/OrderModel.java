package Company.Online.Foods.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderModel {
    private Integer orderId;
    private Integer itemId;
    private String customerName;
    private String customerPhone;
    private BigDecimal totalAmount;
    private String orderStatus;    // e.g., "Pending", "Completed"
    private String paymentStatus;  // e.g., "Paid", "Unpaid"
    private Boolean isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Default constructor
    public OrderModel() {}
    // Constructor with ID (for update / retrieve)

    public OrderModel(Integer orderId, Integer itemId, String customerName, String customerPhone, BigDecimal totalAmount, String orderStatus, String paymentStatus, Boolean isDeleted, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.paymentStatus = paymentStatus;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public OrderModel(int itemId, String customerName, String phone, BigDecimal totalAmount, String pending, String unpaid, boolean b, LocalDateTime now, LocalDateTime now1) {
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    public String getOrderStatus() {
        return orderStatus;
    }
    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
    public String getPaymentStatus() {
        return paymentStatus;
    }
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    public Boolean getDeleted() {
        return isDeleted;
    }
    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    public void setCreateAt(LocalDateTime createdAt) {
    }
    public void setUpdateAt(LocalDateTime updatedAt) {
    }
}

