package com.firstproj.simplewebapp.Service;

import com.firstproj.simplewebapp.Model.Product;
import com.firstproj.simplewebapp.Repo.ProductRepo;

// import java.util.ArrayList;
// import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class ProductService {

    @Autowired

    ProductRepo repo;

    public List<Product> getproducts(){
    
        return repo.findAll();

    }

    public Product getProductById(int prodId) {
    
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product product) {
        repo.save(product);
    }
    
}
