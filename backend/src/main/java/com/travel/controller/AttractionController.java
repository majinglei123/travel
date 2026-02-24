package com.travel.controller;

import com.travel.dto.ApiResponse;
import com.travel.entity.Attraction;
import com.travel.repository.AttractionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attractions")
public class AttractionController {
    private final AttractionRepository repository;

    public AttractionController(AttractionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ApiResponse<List<Attraction>> list(@RequestParam(required = false) String city) {
        List<Attraction> data = city == null ? repository.findAll() : repository.findByCityIgnoreCase(city);
        return ApiResponse.ok(data);
    }

    @GetMapping("/{id}")
    public ApiResponse<Attraction> detail(@PathVariable Long id) {
        Attraction attraction = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("景点不存在"));
        return ApiResponse.ok(attraction);
    }

    @PostMapping
    public ApiResponse<Attraction> create(@RequestBody Attraction attraction) {
        return ApiResponse.ok(repository.save(attraction));
    }

    @PutMapping("/{id}")
    public ApiResponse<Attraction> update(@PathVariable Long id, @RequestBody Attraction request) {
        Attraction entity = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("景点不存在"));
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setCategory(request.getCategory());
        entity.setCity(request.getCity());
        entity.setScore(request.getScore());
        entity.setKidFriendly(request.getKidFriendly());
        entity.setSeniorFriendly(request.getSeniorFriendly());
        return ApiResponse.ok(repository.save(entity));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ApiResponse.ok(null);
    }
}
