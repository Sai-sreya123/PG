package com.example.pgaccomodation.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.service.PGService;
 @RestController
@RequestMapping("/pg")
public class PGController {
    @Autowired
    private PGService pgService;
    @Operation(
            summary = "Get available PGs by city",
            description = "Fetches all AVAILABLE PG places for a given city ID"
        )
    @GetMapping("/{cityId}")
    public List<PGPlace> getAvailablePGsByCity(@PathVariable Long cityId) {
        return pgService.getAvailablePGsByCity(cityId);
    }
    @Operation(summary="Get available PG s by city",
    		description="uses city ID to fetch available PGs")
    @GetMapping("/city/{cityId}")
    public List<PGPlace> getByCity(@PathVariable Long cityId){
    	return pgService.getAvailablePGsByCity(cityId);
    }
    @Operation(
    		summary="Get available PGs by locality",
    		description="Fetches all AVAILABLE PG places for a given locality")
    @GetMapping("/locality/{locality}")
    public List<PGPlace> getAvailablePGsByLocality(@PathVariable String locality) {
        return pgService.getAvailablePGsByLocality(locality);
    }
    @Operation(
    		summary="Get PG details",
    		description="Fetch detailed information of a PG")
    @GetMapping("/details/{id}")
    public PGPlace getPGDetails(@PathVariable Long id) {
        return pgService.getPGDetails(id);
    }
    @Operation(summary="Get owner details by PG",
    		description="Fetches owner details for a specific PG ID")
             
    @GetMapping("/owner/{id}")
    public Owner getOwnerDetails(@PathVariable Long id) {
        return pgService.getOwnerDetails(id);
    }
//    @GetMapping("/owner/{pgId}")
//    public Owner getOwnerByPG(@PathVariable Long pgId) {
//    	return pgService.getOwnerByPG(pgId);
//    }
}