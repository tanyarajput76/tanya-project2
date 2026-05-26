package com.cafe.store_project.Controller;

import com.cafe.store_project.Service.MenuService;
import com.cafe.store_project.Service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AdminController {

    private final ReviewService reviewService;
    private final MenuService menuService;

    public AdminController(MenuService menuService, ReviewService reviewService){
        this.menuService=menuService;
        this.reviewService=reviewService;
    }


    @GetMapping("/admin")
    public String adminDashboard(Model model){
        model.addAttribute("menus",menuService.getAllMenu());
        model.addAttribute("reviews",reviewService.getAllReview());
        return "Admin";
    }

    @GetMapping("/admin/menu/delete/{id}")
    public String deleteMenu(@PathVariable Long id){
        menuService.delete(id);
        return "redirect:/admin";
    }

    @GetMapping("/admin/review/delete/{id}")
    public String deleteReview(@PathVariable Long id){
        reviewService.delete(id);
        return "redirect:/admin";
    }

    @GetMapping("/add")
    public String menuItem(){
        return "Menu";
    }

    @GetMapping("/admin/menu/edit/{id}")
    public String editMenu(@PathVariable Long id, Model model){
        model.addAttribute("menu", menuService.getMenuById(id));
        return "EditMenu";
    }

    @org.springframework.web.bind.annotation.PostMapping("/formData")
    public String addMenu(@org.springframework.web.bind.annotation.ModelAttribute com.cafe.store_project.Entity.Menu menu){
        menuService.save(menu);
        return "redirect:/admin";
    }


}