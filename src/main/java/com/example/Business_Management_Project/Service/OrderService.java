package com.example.Business_Management_Project.Service;

import com.example.Business_Management_Project.Repositors.OrdersRepository;
import com.example.Business_Management_Project.moduls.Orders;
import com.example.Business_Management_Project.moduls.User;
import jakarta.transaction.Transactional;
import org.antlr.v4.runtime.atn.SemanticContext;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private final OrdersRepository ordersRepository;

    public OrderService(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
    }

    @Transactional
    public Orders CreateOrder(String name, Double price, Integer Quantity, double TotalAmmout) {
        LocalDateTime currentDate = LocalDateTime.now();
        return ordersRepository.save(new Orders(name,price,Quantity,currentDate,TotalAmmout));
    }

    public List<Orders> allOrders() {
        return ordersRepository.findAll();
    }

    public Orders getOrder(Integer id) {
        return ordersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User with " + id + " was not found"));
    }

    public Orders updateOrder(Integer id,Orders order) {
        order.setOrderId(id);
        return ordersRepository.save(order);
    }


    public void deleteOrder(Integer id) {
        ordersRepository.deleteById(id);
    }

    public List<Orders> findAllOrdersByUser(User user) {
        return ordersRepository.findOrdersByUser(user);
    }

}
