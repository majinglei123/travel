package com.travel.repository;

import com.travel.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByUserId(Long userId);
    List<Rating> findByAttractionId(Long attractionId);
    List<Rating> findByUserIdIn(List<Long> userIds);
}
