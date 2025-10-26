package com.uber.review.sevice.Uber_Review_Service.services;

import com.uber.review.sevice.Uber_Review_Service.models.Review;
import com.uber.review.sevice.Uber_Review_Service.repositories.ReviewRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class ReviewService implements CommandLineRunner {
    private ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository){
        this.reviewRepository = reviewRepository;
    }
    public void run(String... args) throws Exception{
        System.out.println("*********");
        Review r = Review.
                builder().
                content("Amazing Ride Quality").
                rating(5.0).
                build();
        System.out.println(r);
        reviewRepository.save(r);
    }
}
