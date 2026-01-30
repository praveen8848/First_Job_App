package com.project.firstjobapp.reviews;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);

    boolean addReview(Long companyId, Review review);
    Review getReview(Long companyId, Long reviewId);

    boolean deleteReview(Long companyId, Long reviewId);
}
