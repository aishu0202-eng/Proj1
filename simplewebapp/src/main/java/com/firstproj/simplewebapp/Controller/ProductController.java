package com.firstproj.simplewebapp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.firstproj.simplewebapp.Service.ProductService;
import com.firstproj.simplewebapp.Model.Product;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @RequestMapping("/products")

    public List<Product> getproducts()
    {
        return service.getproducts();
    }

    @GetMapping("/products/{ProdId}")
    public Product getProductbyId(@PathVariable int ProdId){
        return service.getProductById(ProdId);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product) {
    service.addProduct(product);
}
    
}


