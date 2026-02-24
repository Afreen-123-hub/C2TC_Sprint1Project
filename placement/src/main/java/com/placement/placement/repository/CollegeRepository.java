package com.placement.placement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.placement.entity.College;

public interface CollegeRepository extends JpaRepository<College, Long> {
}

