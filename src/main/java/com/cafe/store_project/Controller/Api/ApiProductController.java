package com.cafe.store_project.Controller.Api;

import com.cafe.store_project.Entity.Menu;
import com.cafe.store_project.Service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ApiProductController {

    @Autowired
    private MenuService menuService;

    @GetMapping
    public ResponseEntity<List<Menu>> getAllProducts() {
        return ResponseEntity.ok(menuService.getAllMenu());
    }

    @GetMapping("/categories")
    public ResponseEntity<Map<String, List<Menu>>> getProductsByCategory() {
        List<Menu> allMenus = menuService.getAllMenu();
        Map<String, List<Menu>> menusByCategory = allMenus.stream()
                .collect(Collectors.groupingBy(menu -> menu.getCategory() != null && !menu.getCategory().isEmpty() ? menu.getCategory() : "Other"));
        return ResponseEntity.ok(menusByCategory);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        // Implement get by ID. Wait, does MenuService have getById? Let's check MenuService.
        // Assuming there is a findById or getById in the service. We'll use a placeholder or add it if missing.
        // For now, let's fetch all and filter since we don't know the service methods yet.
        return menuService.getAllMenu().stream()
                .filter(menu -> menu.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
