package com.travel.dto;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

public class RatingRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Long attractionId;
    @NotNull
    @Min(1)
    @Max(5)
    private Double score;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getAttractionId() { return attractionId; }
    public void setAttractionId(Long attractionId) { this.attractionId = attractionId; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
}
