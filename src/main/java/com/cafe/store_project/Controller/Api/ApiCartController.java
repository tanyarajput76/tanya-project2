package com.cafe.store_project.Controller.Api;

import com.cafe.store_project.Entity.Cart;
import com.cafe.store_project.Entity.CartItem;
import com.cafe.store_project.Entity.Menu;
import com.cafe.store_project.Entity.User;
import com.cafe.store_project.Repository.CartRepository;
import com.cafe.store_project.Repository.MenuRepository;
import com.cafe.store_project.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class ApiCartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MenuRepository menuRepository;

    private User getAuthenticatedUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            return userRepository.findByUsername(username);
        }
        return null;
    }

    @GetMapping
    public ResponseEntity<Cart> getCart() {
        User user = getAuthenticatedUser();
        if (user == null) return ResponseEntity.status(401).build();

        Cart cart = cartRepository.findByUser(user);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);
        }
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/add")
    public ResponseEntity<Cart> addToCart(@RequestBody CartItemRequest request) {
        User user = getAuthenticatedUser();
        if (user == null) return ResponseEntity.status(401).build();

        Cart cart = cartRepository.findByUser(user);
        if (cart == null) {
            cart = new Cart();
            cart.setUser(user);
        }

        Optional<Menu> menuOpt = menuRepository.findById(request.getMenuId());
        if (menuOpt.isEmpty()) return ResponseEntity.badRequest().build();

        Menu menu = menuOpt.get();
        
        // Check if item already exists
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getMenu().getId().equals(menu.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + request.getQuantity());
        } else {
            CartItem newItem = new CartItem();
            newItem.setMenu(menu);
            newItem.setQuantity(request.getQuantity());
            cart.addItem(newItem);
        }

        cartRepository.save(cart);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/remove/{itemId}")
    public ResponseEntity<Cart> removeFromCart(@PathVariable Long itemId) {
        User user = getAuthenticatedUser();
        if (user == null) return ResponseEntity.status(401).build();

        Cart cart = cartRepository.findByUser(user);
        if (cart == null) return ResponseEntity.notFound().build();

        cart.getItems().removeIf(item -> item.getId().equals(itemId));
        cartRepository.save(cart);

        return ResponseEntity.ok(cart);
    }
}

class CartItemRequest {
    private Long menuId;
    private int quantity;

    public Long getMenuId() { return menuId; }
    public void setMenuId(Long menuId) { this.menuId = menuId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
