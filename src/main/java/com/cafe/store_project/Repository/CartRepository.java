package com.cafe.store_project.Repository;

import com.cafe.store_project.Entity.Cart;
import com.cafe.store_project.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUser(User user);
}
