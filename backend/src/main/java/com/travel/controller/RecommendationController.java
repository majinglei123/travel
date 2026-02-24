package com.travel.controller;

import com.travel.dto.ApiResponse;
import com.travel.entity.Attraction;
import com.travel.service.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{userId}")
    public ApiResponse<List<Attraction>> recommend(@PathVariable Long userId, @RequestParam(defaultValue = "6") int size) {
        return ApiResponse.ok(recommendationService.recommend(userId, size));
    }
}
