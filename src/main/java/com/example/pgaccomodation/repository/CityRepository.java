package com.example.pgaccomodation.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.example.pgaccomodation.entity.City;
 
public interface CityRepository extends JpaRepository<City, Long> {
}