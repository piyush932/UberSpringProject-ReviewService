package com.uber.review.sevice.Uber_Review_Service.repositories;

import com.uber.review.sevice.Uber_Review_Service.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review,Long> {
}
