package com.example.pgaccomodation.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.entity.Status;
 
public interface PGRepository extends JpaRepository<PGPlace, Long> {
 
    List<PGPlace> findByCityCityIdAndStatus(Long cityId, Status status);
 
    List<PGPlace> findByLocalityIgnoreCaseAndStatus(String locality, Status status);
 
    List<PGPlace> findByOwnerOwnerid(Long ownerId);

	List<PGPlace> findByLocalityAndStatus(String locality, Status status);
}