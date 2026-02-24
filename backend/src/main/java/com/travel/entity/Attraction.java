package com.travel.entity;

import javax.persistence.*;

@Entity
@Table(name = "attractions")
public class Attraction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    private String category;
    private String city;
    private Double score;
    private Boolean kidFriendly;
    private Boolean seniorFriendly;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public Boolean getKidFriendly() { return kidFriendly; }
    public void setKidFriendly(Boolean kidFriendly) { this.kidFriendly = kidFriendly; }
    public Boolean getSeniorFriendly() { return seniorFriendly; }
    public void setSeniorFriendly(Boolean seniorFriendly) { this.seniorFriendly = seniorFriendly; }
}
