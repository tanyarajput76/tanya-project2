package com.cafe.store_project.Controller.Api;

import com.cafe.store_project.Entity.Menu;
import com.cafe.store_project.Entity.StoreOrder;
import com.cafe.store_project.Repository.MenuRepository;
import com.cafe.store_project.Repository.StoreOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class ApiAdminController {

    @Autowired
    private StoreOrderRepository orderRepository;

    @Autowired
    private MenuRepository menuRepository;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        List<StoreOrder> orders = orderRepository.findAll();
        long totalOrders = orders.size();
        double totalRevenue = orders.stream().mapToDouble(StoreOrder::getTotalAmount).sum();
        long totalProducts = menuRepository.count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalOrders", totalOrders);
        stats.put("totalRevenue", totalRevenue);
        stats.put("totalProducts", totalProducts);

        return ResponseEntity.ok(stats);
    }

    @PostMapping("/products")
    public ResponseEntity<Menu> addProduct(@RequestBody Menu product) {
        Menu saved = menuRepository.save(product);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        menuRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
