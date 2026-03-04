package com.klu.skill5;

import org.springframework.stereotype.Component;

@Component
public class Certification {
	  int id;
	  String name;
	  String dateOfCompletion;
	  public int getId() {
		  return id;
	  }
	  public void setId(int id) {
		  this.id = id;
	  }
	  public String getName() {
		  return name;
	  }
	  public void setName(String name) {
		  this.name = name;
	  }
	  public String getDateOfCompletion() {
		  return dateOfCompletion;
	  }
	  public void setDateOfCompletion(String dateOfCompletion) {
		  this.dateOfCompletion = dateOfCompletion;
	  }
	  @Override
	  public String toString() {
		return "Certification [id=" + id + ", name=" + name + ", dateOfCompletion=" + dateOfCompletion + "]";
	  }
	  
	  
}
