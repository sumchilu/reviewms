package com.rnd.sb.reviewms.review.service.impl;


import com.rnd.sb.reviewms.review.model.Review;
import com.rnd.sb.reviewms.review.repository.ReviewRepository;
import com.rnd.sb.reviewms.review.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    @Override
    public boolean addReview(Long companyId, Review review) {

        if(companyId != null) {
            review.setCompanyId(companyId);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);

        return reviews.stream()
                .filter(review -> review.getId().equals(reviewId))
                .findFirst()
                .orElse(null) ;
    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review review) {
        if(companyId != null ) {
            review.setCompanyId(companyId);
            review.setId(reviewId);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }
}
