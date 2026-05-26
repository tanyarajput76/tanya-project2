package com.cafe.store_project.Repository;


import com.cafe.store_project.Entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review,Long> {
}