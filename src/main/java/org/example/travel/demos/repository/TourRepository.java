package org.example.travel.demos.repository;


import org.example.travel.demos.entity.Tour;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * @Date 1/8/2026  4:50 PM
 * @Version 1.0
 */
public interface TourRepository extends JpaRepository<Tour, Long> {
}
