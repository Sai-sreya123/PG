package com.example.pgaccomodation.service;

import java.util.List;

import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;

public interface PGService {
	 List<PGPlace> getAvailablePGsByCity(Long cityId);
	 
	    List<PGPlace> getAvailablePGsByLocality(String locality);
	 
	    PGPlace getPGDetails(Long pgId);
	 
	    Owner getOwnerDetails(Long pgId);
	 
	    PGPlace addPG(PGPlace pgPlace);
	 
	    List<PGPlace> getOwnerPGs(Long ownerId);     
	 
	    PGPlace changeStatus(Long pgId);
	    PGPlace editPG(PGPlace pgPlace);
	    void deletePG(Long pgId);
	    Owner addOwner(Owner owner);
	   //Owner getOwnerByPG(Long pgId);
}
