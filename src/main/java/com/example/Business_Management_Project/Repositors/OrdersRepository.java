package com.example.Business_Management_Project.Repositors;

import com.example.Business_Management_Project.moduls.Orders;
import com.example.Business_Management_Project.moduls.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Integer> {
    List<Orders> findOrdersByUser(User user);
}