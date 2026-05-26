package com.cafe.store_project.Controller;

import com.cafe.store_project.Entity.StoreOrder;
import com.cafe.store_project.Repository.StoreOrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
public class OrderController {

    private final StoreOrderRepository orderRepository;

    public OrderController(StoreOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping("/api/checkout")
    public ResponseEntity<?> checkout(@RequestBody StoreOrder order) {
        order.setOrderDate(new Date());
        
        // Ensure total is calculated server-side or validate, but we trust for now
        double total = 0;
        if(order.getItems() != null){
            for(var item : order.getItems()){
                total += item.getPrice() * item.getQuantity();
            }
        }
        order.setTotalAmount(total);
        
        orderRepository.save(order);
        return ResponseEntity.ok().body("{\"status\": \"success\", \"orderId\": " + order.getId() + "}");
    }
}
