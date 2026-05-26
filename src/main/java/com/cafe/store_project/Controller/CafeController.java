package com.cafe.store_project.Controller;


import com.cafe.store_project.Entity.Menu;
import com.cafe.store_project.Entity.Review;
import com.cafe.store_project.Service.MenuService;
import com.cafe.store_project.Service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class CafeController {

    private final ReviewService reviewService;
    private final MenuService menuService;

    public CafeController(ReviewService reviewService,MenuService menuService){
        this.reviewService = reviewService;
        this.menuService = menuService;
    }

    @GetMapping("/")
    public String homePage(Model model) {
        List<Menu> allMenus = menuService.getAllMenu();
        Map<String, List<Menu>> menusByCategory = allMenus.stream()
                .collect(Collectors.groupingBy(menu -> menu.getCategory() != null && !menu.getCategory().isEmpty() ? menu.getCategory() : "Other"));
        
        model.addAttribute("menusByCategory", menusByCategory);
        return "Home"; // Home.html
    }
    @GetMapping("/about")

    public String aboutPage() {

        return "AboutCafe"; // about.html

    }
    @GetMapping("/reviews")
    public String reviewsPage(Model model) {
        model.addAttribute("reviews", reviewService.getAllReview());
        return "CustomerReviews"; // reviews.html
    }

    @GetMapping("/checkout-success")
    public String checkoutSuccess() {
        return "CheckoutSuccess";
    }

    @PostMapping("/review/save")
    public String saveReview(@ModelAttribute Review review){
        reviewService.save(review);
        return "redirect:/reviews";
    }
}
