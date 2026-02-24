package com.travel.controller;

import com.travel.dto.ApiResponse;
import com.travel.dto.OrderRequest;
import com.travel.entity.TravelOrder;
import com.travel.repository.TravelOrderRepository;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final TravelOrderRepository repository;

    public OrderController(TravelOrderRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ApiResponse<TravelOrder> create(@Validated @RequestBody OrderRequest request) {
        TravelOrder order = new TravelOrder();
        order.setUserId(request.getUserId());
        order.setAttractionId(request.getAttractionId());
        order.setPeople(request.getPeople());
        order.setStatus("CREATED");
        order.setAmount(request.getPeople() * 199.0);
        return ApiResponse.ok(repository.save(order));
    }

    @GetMapping
    public ApiResponse<List<TravelOrder>> list(@RequestParam Long userId) {
        return ApiResponse.ok(repository.findByUserId(userId));
    }
}
