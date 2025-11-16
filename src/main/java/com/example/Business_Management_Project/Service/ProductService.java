package com.example.Business_Management_Project.Service;

import com.example.Business_Management_Project.Repositors.ProductRepository;
import com.example.Business_Management_Project.moduls.Orders;
import com.example.Business_Management_Project.moduls.Product;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public Product addProduct(String P_name,Integer P_Price,Integer P_Quantity,String P_Description) {
        return productRepository.save(new Product(P_name,P_Price,P_Quantity,P_Description));
    }

    public Product getProduct(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id : " + id));
    }

    public void updateOrder(Integer id, Orders order) {

    }

    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }

    public Product getProductByName(String name) {
        return productRepository.findByProductName(name);
    }

    public List<Product> all_Product(){
        return productRepository.findAll();
    }

}
