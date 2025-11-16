package com.example.Business_Management_Project.moduls;

import jakarta.persistence.*;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity(name = "Product")
@Table(name = "Product")
public class Product {
    @SequenceGenerator(
            name = "product_sequence",
            sequenceName = "product_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "product_sequence"
    )
    @Column(name = "ProductId", updatable = false)
    @Id
    private Integer ProductId;
    @Column(name = "ProductName", nullable = false, columnDefinition = "TEXT")
    private String ProductName;
    @Column(name = "ProductPrice", nullable = false)
    private Integer ProductPrice;
    @Column(name = "ProductQuantity", nullable = false)
    private Integer ProductQuantity;
    @Column(name = "ProductDescription")
    private String ProductDescription;

    public Product(String productName, Integer productPrice, Integer productQuantity, String productDescription) {
        ProductName = productName;
        ProductPrice = productPrice;
        ProductQuantity = productQuantity;
        ProductDescription = productDescription;
    }

    // Inside the Product class:
    public Product() {
        // Required by JPA
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public Integer getProductPrice() {
        return ProductPrice;
    }

    public void setProductPrice(Integer productPrice) {
        ProductPrice = productPrice;
    }

    public Integer getProductQuantity() {
        return ProductQuantity;
    }

    public void setProductQuantity(Integer productQuantity) {
        ProductQuantity = productQuantity;
    }

    public String getProductDescription() {
        return ProductDescription;
    }

    public void setProductDescription(String productDescription) {
        ProductDescription = productDescription;
    }

    @Override
    public String toString() {
        return "Product{" +
                "ProductId=" + ProductId +
                ", ProductName='" + ProductName + '\'' +
                ", ProductPrice=" + ProductPrice +
                ", ProductQuantity=" + ProductQuantity +
                ", ProductDescription='" + ProductDescription + '\'' +
                '}';
    }
}
