package com.pluralsight.dealership.repositories;

import com.pluralsight.dealership.models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealershipRepository extends JpaRepository<Dealership, Long> {
}