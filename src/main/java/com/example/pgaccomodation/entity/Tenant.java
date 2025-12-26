package com.example.pgaccomodation.entity;

import jakarta.persistence.*;

@Entity
public class Tenant {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private  Long tenantid;
	private String name;
	private String email;
	private String mobile;
	private int age;
	public Long getTenantid() {
		return tenantid;
	}
	public void setTenantid(Long tenantid) {
		this.tenantid = tenantid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}

