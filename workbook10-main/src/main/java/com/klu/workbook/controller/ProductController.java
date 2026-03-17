package com.klu.workbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.workbook.model.Product;
import com.klu.workbook.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p)
    {
        return service.addProduct(p);
    }

    @GetMapping("/view")
    public List<Product> getProducts()
    {
        return service.getProducts();
    }

    @PutMapping("/update")
    public Product updateProduct(@RequestBody Product p)
    {
        return service.updateProduct(p);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id)
    {
        service.deleteProduct(id);
        return "Product Deleted Successfully";
    }
}