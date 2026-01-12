package com.resort.repository;

import com.resort.model.FarmingService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FarmingRepository extends JpaRepository<FarmingService, Integer> {
}
