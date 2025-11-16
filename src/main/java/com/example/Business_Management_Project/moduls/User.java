package com.example.Business_Management_Project.moduls;

import jakarta.persistence.*;
import org.aspectj.weaver.ast.Or;

import java.util.List;

@Entity(name = "Users")
@Table(name = "Users")
public class User {
    @SequenceGenerator(
            name = "User_sequence",
            sequenceName = "User_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "User_sequence"
    )
    @Column(name = "UserId", nullable = false, unique = true)
    @Id
    private Integer UserId;
    @Column(name = "UserName", nullable = false, unique = true)
    private String UserName;
    @Column(name = "UserEmail", nullable = false, unique = true)
    private String UserEmail;
    @Column(name = "UserPassword", nullable = false, unique = true)
    private String UserPassword;
    @Column(name = "UserNumber", nullable = false, unique = true)
    private Long UserNumber;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL) // one user can have many orders
    private List<Orders> Orders;

    public User(String userName, String userEmail, String userPassword, Long userNumber) {
        UserName = userName;
        UserEmail = userEmail;
        UserPassword = userPassword;
        UserNumber = userNumber;
    }

    public Integer getUserId() {
        return UserId;
    }

    public void setUserId(Integer userId) {
        UserId = userId;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getUserEmail() {
        return UserEmail;
    }

    public void setUserEmail(String userEmail) {
        UserEmail = userEmail;
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String userPassword) {
        UserPassword = userPassword;
    }

    public Long getUserNumber() {
        return UserNumber;
    }

    public void setUserNumber(Long userNumber) {
        UserNumber = userNumber;
    }

    public List<Orders> getOrders() {
        return Orders;
    }

    public void setOrders(List<Orders> orders) {
        Orders = orders;
    }

    @Override
    public String toString() {
        return "User{" +
                "UserName='" + UserName + '\'' +
                ", UserEmail='" + UserEmail + '\'' +
                ", UserPassword='" + UserPassword + '\'' +
                ", UserNumber=" + UserNumber +
                '}';
    }
}
