package com.example.demo_product.service;

import com.example.demo_product.entity.Product;
import com.example.demo_product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAll() {
        return repo.findAll();
    }

    public void save(Product p) {
        repo.save(p);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public Product getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
}
