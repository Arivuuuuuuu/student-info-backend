//package com.dev.iqtds.models;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//
//@Entity
//public class GingeeModel {
//	
//	@Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//	
//	private String places;
//	private String rating;
//	private String result;
//	
//	public GingeeModel() {
//		
//	}
//	
//	public GingeeModel(Long id, String places, String rating,String result) {
//		super();
//		this.id = id;
//		this.places = places;
//		this.rating = rating;
//		this.result=result;
//	}
//	
//	public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public String getPlaces() {
//		return places;
//	}
//	public void setPlaces(String places) {
//		this.places = places;
//	}
//	public String getRating() {
//		return rating;
//	}
//	public void setRating(String rating) {
//		this.rating = rating;
//	}
//
//	public String getResult() {
//		return result;
//	}
//
//	public void setResult(String result) {
//		this.result = result;
//	}
//	
//	
//		
//
//}

package com.dev.iqtds.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class GingeeModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String places;
    private String rating;
    private String result;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getPlaces() {
		return places;
	}
	public void setPlaces(String places) {
		this.places = places;
	}
	public String getRating() {
		return rating;
	}
	public void setRating(String rating) {
		this.rating = rating;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
   
    
}

