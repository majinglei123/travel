package com.travel.service;

import com.travel.entity.Attraction;
import com.travel.entity.Rating;
import com.travel.repository.AttractionRepository;
import com.travel.repository.RatingRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {
    private final RatingRepository ratingRepository;
    private final AttractionRepository attractionRepository;

    public RecommendationService(RatingRepository ratingRepository, AttractionRepository attractionRepository) {
        this.ratingRepository = ratingRepository;
        this.attractionRepository = attractionRepository;
    }

    public List<Attraction> recommend(Long userId, int size) {
        List<Rating> targetRatings = ratingRepository.findByUserId(userId);
        if (targetRatings.isEmpty()) {
            return attractionRepository.findAll().stream().limit(size).collect(Collectors.toList());
        }

        Set<Long> ratedAttractionIds = targetRatings.stream().map(Rating::getAttractionId).collect(Collectors.toSet());
        Map<Long, Double> targetVector = targetRatings.stream()
                .collect(Collectors.toMap(Rating::getAttractionId, Rating::getScore));

        List<Rating> allRatings = ratingRepository.findAll();
        Set<Long> otherUserIds = allRatings.stream().map(Rating::getUserId)
                .filter(id -> !id.equals(userId)).collect(Collectors.toSet());

        Map<Long, Double> simScore = new HashMap<>();
        for (Long otherId : otherUserIds) {
            Map<Long, Double> otherVector = ratingRepository.findByUserId(otherId).stream()
                    .collect(Collectors.toMap(Rating::getAttractionId, Rating::getScore));
            double sim = cosine(targetVector, otherVector);
            if (sim > 0) {
                simScore.put(otherId, sim);
            }
        }

        Map<Long, Double> candidateScore = new HashMap<>();
        for (Map.Entry<Long, Double> entry : simScore.entrySet()) {
            for (Rating rating : ratingRepository.findByUserId(entry.getKey())) {
                if (ratedAttractionIds.contains(rating.getAttractionId())) continue;
                candidateScore.merge(rating.getAttractionId(), entry.getValue() * rating.getScore(), Double::sum);
            }
        }

        List<Long> sortedIds = candidateScore.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .map(Map.Entry::getKey)
                .limit(size)
                .collect(Collectors.toList());

        if (sortedIds.isEmpty()) {
            return attractionRepository.findAll().stream().limit(size).collect(Collectors.toList());
        }
        return attractionRepository.findAllById(sortedIds);
    }

    private double cosine(Map<Long, Double> a, Map<Long, Double> b) {
        Set<Long> common = new HashSet<>(a.keySet());
        common.retainAll(b.keySet());
        if (common.isEmpty()) return 0;

        double dot = 0, na = 0, nb = 0;
        for (Long key : common) dot += a.get(key) * b.get(key);
        for (double v : a.values()) na += v * v;
        for (double v : b.values()) nb += v * v;
        return dot / (Math.sqrt(na) * Math.sqrt(nb) + 1e-9);
    }
}
