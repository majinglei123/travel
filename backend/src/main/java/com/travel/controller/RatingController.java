package com.travel.controller;

import com.travel.dto.ApiResponse;
import com.travel.dto.RatingRequest;
import com.travel.entity.Rating;
import com.travel.repository.RatingRepository;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {
    private final RatingRepository repository;

    public RatingController(RatingRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ApiResponse<Rating> submit(@Validated @RequestBody RatingRequest request) {
        Rating rating = new Rating();
        rating.setUserId(request.getUserId());
        rating.setAttractionId(request.getAttractionId());
        rating.setScore(request.getScore());
        return ApiResponse.ok(repository.save(rating));
    }
}
