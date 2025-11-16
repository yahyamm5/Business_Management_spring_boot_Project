package com.example.Business_Management_Project.controller;

import com.example.Business_Management_Project.Service.ProductService;
import com.example.Business_Management_Project.moduls.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/v3/Product")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class ProductControler {

    @Autowired
    private final ProductService productService;

    public ProductControler(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/allProducts")
    public ResponseEntity<List<Product>> getAllProducuts() {
        return new ResponseEntity<List<Product>>(productService.all_Product(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        return new ResponseEntity<Product>(productService.addProduct(
                product.getProductName(),
                product.getProductPrice(),
                product.getProductQuantity(),
                product.getProductDescription()
        ), HttpStatus.CREATED);
    }


    @GetMapping("/name:/{ProductName}")
    public ResponseEntity<Product> getProductByName(@PathVariable("ProductName") String name) {
        return new ResponseEntity<Product>(productService.getProductByName(name),HttpStatus.NO_CONTENT);
    }
}
