package com.example.pgaccomodation.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
@Entity
public class PGPlace {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private  Long pgid;
	private String registrationNumber;
	@Column(name="built_up_area")
	private double builtUpArea;
	@Positive
	private double rent;
	@NotBlank
	private String locality;
	@Enumerated(EnumType.STRING)
	private Status status;
	private int visitorCount;
	@ManyToOne
	private City city;
	@ManyToOne
	@JoinColumn(name="owner_ownerid")
	private Owner owner;
	public Long getPgid() {
		return pgid;
	}
	public void setPgid(Long pgid) {
		this.pgid = pgid;
	}
	public String getRegistrationNumber() {
		return registrationNumber;
	}
	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}
	public double getBuiltUpArea() {
		return builtUpArea;
	}
	public void setBuiltUpArea(double builtUpArea) {
		this.builtUpArea = builtUpArea;
	}
	public double getRent() {
		return rent;
	}
	public void setRent(double rent) {
		this.rent = rent;
	}
	public String getLocality() {
		return locality;
	}
	public void setLocality(String locality) {
		this.locality = locality;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public int getVisitorCount() {
		return visitorCount;
	}
	public void setVisitorCount(int visitorCount) {
		this.visitorCount = visitorCount;
	}
	public City getCity() {
		return city;
	}
	public void setCity(City city) {
		this.city = city;
	}
	public Owner getOwner() {
		return owner;
	}
	public void setOwner(Owner owner) {
		this.owner = owner;
	}
	
}
