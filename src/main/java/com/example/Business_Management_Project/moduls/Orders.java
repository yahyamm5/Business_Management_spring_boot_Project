package com.example.Business_Management_Project.moduls;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity(name = "Orders")
@Table(name = "Orders")
public class Orders {
    @SequenceGenerator(
            name = "orders_sequence",
            sequenceName = "orders_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "orders_sequence"
    )
    @Column(name = "OrderId", updatable = false)
    @Id
    private Integer OrderId;
    @Column(name = "OrderName", nullable = false, columnDefinition = "TEXT")
    private String OrderName;
    @Column(name = "OrderPrice", nullable = false)
    private Double OrderPrice;
    @Column(name = "OrderQuantity", nullable = false)
    private Integer OrderQuantity;
    @Column(name = "OrderDate", nullable = false)
    private LocalDateTime OrderDate;
    @Column(name = "OrderTotalAmmout", nullable = false)
    private Double OrderTotalAmmout;
    @ManyToOne // Many orders to one user
    @JoinColumn(name = "UserId") // user can be inded by UserId in User class(user = userId)
    private User user;

    public Orders(String orderName, Double orderPrice, Integer orderQuantity, LocalDateTime orderDate, Double orderTotalAmmout) {
        OrderName = orderName;
        OrderPrice = orderPrice;
        OrderQuantity = orderQuantity;
        OrderDate = orderDate;
        OrderTotalAmmout = orderTotalAmmout;
    }

    public Orders() {
        // Required by JPA
    }

    public Integer getOrderId() {
        return OrderId;
    }

    public void setOrderId(Integer orderId) {
        OrderId = orderId;
    }

    public String getOrderName() {
        return OrderName;
    }

    public void setOrderName(String orderName) {
        OrderName = orderName;
    }

    public Double getOrderPrice() {
        return OrderPrice;
    }

    public void setOrderPrice(Double orderPrice) {
        OrderPrice = orderPrice;
    }

    public Integer getOrderQuantity() {
        return OrderQuantity;
    }

    public void setOrderQuantity(Integer orderQuantity) {
        OrderQuantity = orderQuantity;
    }

    public LocalDateTime getOrderDate() {
        return OrderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        OrderDate = orderDate;
    }

    public Double getOrderTotalAmmout() {
        return OrderTotalAmmout;
    }

    public void setOrderTotalAmmout(Double orderTotalAmmout) {
        OrderTotalAmmout = orderTotalAmmout;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Orders{" +
                "OrderName='" + OrderName + '\'' +
                ", OrderPrice=" + OrderPrice +
                ", OrderQuantity=" + OrderQuantity +
                ", OrderDate=" + OrderDate +
                ", OrderTotalAmmout=" + OrderTotalAmmout +
                '}';
    }
}