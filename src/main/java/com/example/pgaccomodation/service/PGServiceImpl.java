package com.example.pgaccomodation.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.pgaccomodation.entity.Owner;
import com.example.pgaccomodation.entity.PGPlace;
import com.example.pgaccomodation.entity.Status;
import com.example.pgaccomodation.repository.OwnerRepository;
import com.example.pgaccomodation.repository.PGRepository;
 @Service
public class PGServiceImpl implements PGService {
    @Autowired
    private PGRepository pgRepository;
    @Autowired
    private OwnerRepository ownerRepository;
    @Override
    public List<PGPlace> getAvailablePGsByCity(Long cityId) {
        return pgRepository.findByCityCityIdAndStatus(cityId, Status.AVAILABLE);
    }
    @Override
    public PGPlace getPGDetails(Long pgId) {
        PGPlace pg = pgRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG not found"));
        pg.setVisitorCount(pg.getVisitorCount() + 1);
        return pgRepository.save(pg);
    }
    @Override
    public Owner getOwnerDetails(Long pgId) {
        PGPlace pg = pgRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG not found"));
     if (pg.getStatus() == Status.OCCUPIED) {
            throw new RuntimeException("Owner details not accessible");
        }
        return pg.getOwner();
    }
   @Override
    public PGPlace addPG(PGPlace pgPlace) {
	   Long ownerId=pgPlace.getOwner().getOwnerid();
       Owner owner = ownerRepository.findById(pgPlace.getOwner().getOwnerid())
                .orElseThrow(() -> new RuntimeException("Owner not found"));
       pgPlace.setOwner(owner);
 
        if (owner.getAge() < 18) {
            throw new RuntimeException("Owner must be 18+");
        }
         
        pgPlace.setStatus(Status.AVAILABLE);
        pgPlace.setVisitorCount(0);
        PGPlace saved=pgRepository.save(pgPlace);
        return pgRepository.findById(saved.getPgid()).orElse(saved);
    }
 
    @Override
    public PGPlace changeStatus(Long pgId) {
        PGPlace pg = pgRepository.findById(pgId)
                .orElseThrow(() -> new RuntimeException("PG not found"));
 
        pg.setStatus(
                pg.getStatus() == Status.AVAILABLE ? Status.OCCUPIED : Status.AVAILABLE
        );
        return pgRepository.save(pg);
    }
   @Override
	public List<PGPlace> getAvailablePGsByLocality(String locality) {
		return pgRepository.findByLocalityAndStatus(locality,Status.AVAILABLE);
	}
  @Override
	public List<PGPlace> getOwnerPGs(Long ownerId) {
		return pgRepository.findByOwnerOwnerid(ownerId);
	}
  @Override
  public PGPlace editPG(PGPlace pgPlace) {
      PGPlace existingPG = pgRepository.findById(pgPlace.getPgid())
              .orElseThrow(() -> new RuntimeException("PG not found"));
      existingPG.setRent(pgPlace.getRent());
      existingPG.setLocality(pgPlace.getLocality());
      existingPG.setBuiltUpArea(pgPlace.getBuiltUpArea());
     return pgRepository.save(existingPG);
  }
  @Override
  public void deletePG(Long pgId) {
   
      PGPlace pg = pgRepository.findById(pgId)
              .orElseThrow(() -> new RuntimeException("PG not found"));
   
      pgRepository.delete(pg);
  }
  @Override
  public Owner addOwner(Owner owner) {
	  return ownerRepository.save(owner);
  }
//  @Override
//  public Owner getOwnerByPG(Long pgId) {
//      PGPlace pg = pgRepository.findById(pgId)
//              .orElseThrow(() -> new RuntimeException("PG not found"));
//   
//      return pg.getOwner();
//  }
}