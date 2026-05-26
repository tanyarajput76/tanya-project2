package com.cafe.store_project.Service;


import com.cafe.store_project.Entity.Menu;
import com.cafe.store_project.Repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository){
        this.menuRepository = menuRepository;

    }
    public List<Menu> getAllMenu(){
        return menuRepository.findAll();
    }

    public Menu getMenuById(Long id){
        return menuRepository.findById(id).orElse(null);
    }

    public Menu save(Menu menu){
        return menuRepository.save(menu);
    }
    public void delete(Long id){
        menuRepository.deleteById(id);
    }




}