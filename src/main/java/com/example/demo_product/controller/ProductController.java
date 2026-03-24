package com.example.demo_product.controller;

import com.example.demo_product.entity.Product;
import com.example.demo_product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String viewHome(Model model) {
        model.addAttribute("list", service.getAll());
        model.addAttribute("product", new Product());
        return "index";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Product product) {
        service.save(product);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("product", service.getById(id));
        model.addAttribute("list", service.getAll());
        return "index";
    }
}
