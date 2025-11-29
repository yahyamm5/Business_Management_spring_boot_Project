package com.example.Business_Management_Project.controller;

import com.example.Business_Management_Project.Service.OrderService;
import com.example.Business_Management_Project.moduls.Orders;
import com.example.Business_Management_Project.moduls.User;
import org.aspectj.apache.bcel.classfile.Module;
import org.aspectj.weaver.ast.Or;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/Orders")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/All")
    public ResponseEntity<List<Orders>> GetAllOrders() {
        return new ResponseEntity<List<Orders>>(orderService.allOrders(), HttpStatus.FOUND);
    }

    @PostMapping("/add_order")
    public ResponseEntity<?> AddOrder(@RequestBody Orders newOrder) {
        return new ResponseEntity<Orders>(orderService.CreateOrder(
                newOrder.getOrderName(),
                newOrder.getOrderPrice(),
                newOrder.getOrderQuantity(),
                newOrder.getOrderTotalAmmout()
        ), HttpStatus.CREATED);
    }

    @GetMapping("/id:/{o_id}")
    public ResponseEntity<Orders> getOneOrder(@RequestParam Integer o_id) {
        return new ResponseEntity<Orders>(orderService.getOrder(o_id), HttpStatus.FOUND);
    }

    @PostMapping("/update/id:{o_id}")
    public ResponseEntity<Orders> updateOrder(@RequestParam Integer o_id,@RequestBody Orders NewOrder){
        return new ResponseEntity<Orders>(orderService.updateOrder(o_id,NewOrder), HttpStatus.OK);
    }

    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/delete/id:{o_id}")
    public void deleteOneOrder(@RequestParam Integer o_id) {
        orderService.deleteOrder(o_id);
    }

    @PostMapping("/by/{user_id}")
    public ResponseEntity<List<Orders>> findOrderByUser(@RequestParam User user) {
        return new ResponseEntity<List<Orders>>(orderService.findAllOrdersByUser(user), HttpStatus.FOUND);
    }

}
