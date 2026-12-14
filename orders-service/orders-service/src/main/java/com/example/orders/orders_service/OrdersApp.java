package com.example.orders.orders_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@SpringBootApplication
public class OrdersApp {
    public static void main(String[] args) {
        SpringApplication.run(OrdersApp.class, args);
    }
}

@RestController
class OrdersController {
    // Owned only by the Orders team
    private final List<String> orders = new ArrayList<>();
    private final RestTemplate http = new RestTemplate();
    private final String menuUrl =
            System.getenv().getOrDefault("MENU_URL", "http://localhost:8081");

    @PostMapping("/orders")
    public String order(@RequestParam String customer, @RequestParam String item) {
        Double price;
        try {
            price = http.getForObject(menuUrl + "/menu/price?item={i}", Double.class, item);
        } catch (RestClientException e) {
            return "Error: menu service unavailable";
        }
        if (price == null) return "Error: not on the menu";
        orders.add(customer + ":" + item);
        return "Order for " + item + " costs " + price + " EGP";
    }
}