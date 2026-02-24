package com.travel.repository;

import com.travel.entity.TravelOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TravelOrderRepository extends JpaRepository<TravelOrder, Long> {
    List<TravelOrder> findByUserId(Long userId);
}
