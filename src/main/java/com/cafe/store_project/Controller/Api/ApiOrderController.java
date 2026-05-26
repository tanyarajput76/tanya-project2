package com.cafe.store_project.Controller.Api;

import com.cafe.store_project.Entity.Cart;
import com.cafe.store_project.Entity.OrderItem;
import com.cafe.store_project.Entity.StoreOrder;
import com.cafe.store_project.Entity.User;
import com.cafe.store_project.Repository.CartRepository;
import com.cafe.store_project.Repository.StoreOrderRepository;
import com.cafe.store_project.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class ApiOrderController {

    @Autowired
    private StoreOrderRepository orderRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    private User getAuthenticatedUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            String username = ((UserDetails) principal).getUsername();
            return userRepository.findByUsername(username);
        }
        return null;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout() {
        User user = getAuthenticatedUser();
        if (user == null) return ResponseEntity.status(401).build();

        Cart cart = cartRepository.findByUser(user);
        if (cart == null || cart.getItems().isEmpty()) {
            return ResponseEntity.badRequest().body("Cart is empty");
        }

        StoreOrder order = new StoreOrder();
        order.setCustomerName(user.getUsername());
        order.setOrderDate(new Date());

        List<OrderItem> orderItems = cart.getItems().stream().map(cartItem -> {
            OrderItem item = new OrderItem();
            item.setItemName(cartItem.getMenu().getMenuName());
            item.setPrice(cartItem.getMenu().getMenuPrice());
            item.setQuantity(cartItem.getQuantity());
            return item;
        }).collect(Collectors.toList());

        order.setItems(orderItems);

        double total = orderItems.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
        order.setTotalAmount(total);

        orderRepository.save(order);

        // Clear the cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<StoreOrder>> getUserOrders() {
        User user = getAuthenticatedUser();
        if (user == null) return ResponseEntity.status(401).build();

        // Right now StoreOrder only has customerName, not a User mapping. Let's fetch by name.
        List<StoreOrder> allOrders = orderRepository.findAll();
        List<StoreOrder> userOrders = allOrders.stream()
                .filter(o -> user.getUsername().equals(o.getCustomerName()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(userOrders);
    }
}
