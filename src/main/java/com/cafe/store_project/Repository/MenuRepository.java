package com.cafe.store_project.Repository;


import com.cafe.store_project.Entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MenuRepository extends JpaRepository<Menu, Long> {
}