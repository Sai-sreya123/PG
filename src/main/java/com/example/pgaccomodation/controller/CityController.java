package com.example.pgaccomodation.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.example.pgaccomodation.entity.City;
//import com.example.pgaccomodation.repository.CityRepository;
import com.example.pgaccomodation.repository.CityRepository;

import io.swagger.v3.oas.annotations.Operation;
 
@RestController
@RequestMapping("/city")
public class CityController {
 
    @Autowired
    private CityRepository cityRepository;
 @Operation(summary="Add a new city",
		    description="City added successfully")
    @PostMapping
    public City addCity(@RequestBody City city) {
        return cityRepository.save(city);
    }
 @Operation(summary="Get all cities",
		    description="Fetches list of all available cities")
    @GetMapping
    public List<City> getAllCities(){
    	return cityRepository.findAll();
    }
 @Operation(summary="Get city by ID",
		 description="Fetches city details by using city ID")
    @GetMapping("/{id}")
    public City getCityById(@PathVariable Long id) {
    	return cityRepository.findById(id).orElse(null);
    }
}