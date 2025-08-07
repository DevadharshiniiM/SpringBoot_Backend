package com.example.devadb.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity


public class Entitydb {
  
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE)

  private int s_no;
  
  private String s_name;
  
  private String dept;
  
  private String email;

  public int getS_no() {
	return s_no;
  }

  public void setS_no(int s_no) {
	this.s_no = s_no;
  }

  public String getS_name() {
	return s_name;
  }

  public void setS_name(String s_name) {
	this.s_name = s_name;
  }

  public String getDept() {
	return dept;
  }

  public void setDept(String dept) {
	this.dept = dept;
  }

  public String getEmail() {
	return email;
  }

  public void setEmail(String email) {
	this.email = email;
  }

	

}
