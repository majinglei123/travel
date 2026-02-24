package com.travel.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

public class OrderRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Long attractionId;
    @NotNull
    @Min(1)
    private Integer people;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getAttractionId() { return attractionId; }
    public void setAttractionId(Long attractionId) { this.attractionId = attractionId; }
    public Integer getPeople() { return people; }
    public void setPeople(Integer people) { this.people = people; }
}
