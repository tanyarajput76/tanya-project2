package com.cafe.store_project.Service;


import com.cafe.store_project.Entity.Review;
import com.cafe.store_project.Repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository){
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getAllReview(){
        return reviewRepository.findAll();
    }

    public Review save(Review review){
        return reviewRepository.save(review);
    }
    public void delete(Long id){
        reviewRepository.deleteById(id);
    }

}