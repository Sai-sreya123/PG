package com.example.pgaccomodation.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.repository.OwnerRepository;
import com.example.pgaccomodation.service.PGService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
//import io.swagger.v3.oas.annotations.tags.Tag;
 @RestController
@RequestMapping("/owner")
 
public class OwnerController {
 @Autowired
    private OwnerRepository ownerRepository;
 @Autowired
    private PGService pgService;
 @Operation(summary="Add a new owner",
		 description="Creates s new PG owner with personal details like name,email,mobile,age")
 @PostMapping
    public Owner addOwner(@RequestBody Owner owner) {
        return ownerRepository.save(owner);
    }
 
 @Operation(
		    summary = "Add a new PG place",
		    description = "Allows an owner to add a new PG place with city and owner details"
		)
 @PostMapping("/places/add")
    public PGPlace addPG(@RequestBody PGPlace pgPlace) {
        return pgService.addPG(pgPlace);
    }

 @Operation(
		    summary = "Get PGs by owner",
		    description = "Fetches all PG places added by a specific owner"
		)
  @GetMapping("/places/{ownerId}")
    public List<PGPlace> getOwnerPGs(@PathVariable("ownerId") Long ownerId) {
        return pgService.getOwnerPGs(ownerId);
    }
                                                                                         
  @Operation(
		    summary = "Change PG availability status",
		    description = "Toggles PG status between AVAILABLE and OCCUPIED"
		)
  @PutMapping("/places/{id}")
  public PGPlace
  changePGStatus(@PathVariable("id") Long pgId) {
	  return pgService.changeStatus(pgId);
  }
   
  @Operation(
		  summary = "Edit PG place details",
		  description = "Updates rent, built-up area, and availability of a PG"
		  )
  @PutMapping("/places/edit")
  public PGPlace editPG(@RequestBody PGPlace pgPlace) {
	  return pgService.editPG(pgPlace);
  }
  
  
  @Operation(
		  summary = "Delete PG place",
		  description = "Deletes a PG place permanently using PG ID"
		  )
  @DeleteMapping("/places/delete/{pgId}")
  public String deletePG(@PathVariable Long pgId) {
      pgService.deletePG(pgId);
      return "PG deleted successfully";
  }
//  @PostMapping("/add")
//  public Owner addOwner(@RequestBody Owner owner) {
//	  return ownerRepository.save(owner);
//  }
 }
 
 