package com.dev.iqtds.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.iqtds.models.StudentModel;
import com.dev.iqtds.repositories.StudentRepository;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
public class StudentController {

	@Autowired
	StudentRepository studentrepo;
	
	@GetMapping("/message")
	public String getMessage() {
		return "Hellow";
	}
	
	@GetMapping("/allInfo")
	public List<StudentModel> getStudentInfo (){
		return studentrepo.findAll();
	}
	
	@PostMapping("/allInfo")
	public ResponseEntity<?> createStudentInfo(@RequestBody StudentModel stu) {
		System.out.println(stu);
		studentrepo.saveAndFlush(stu);
		return ResponseEntity.ok("Added");
	}
	
	@DeleteMapping("/allInfo/{id}")
	public ResponseEntity<?> deleteStudentInfo(@PathVariable("id") Long Id){
		
		Optional <StudentModel> existingId=studentrepo.findById(Id);
		
		if(existingId.isPresent()) {
			studentrepo.deleteById(Id);
			return ResponseEntity.ok("deleted");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Id + " is not deleted");
	}
	
	@PutMapping("/allInfo/{id}")
	public ResponseEntity<?> updateStudentInfo(@PathVariable("id") Long Id, @RequestBody StudentModel mode){
		
		Optional <StudentModel> getId=studentrepo.findById(Id);
		
		if(getId.isPresent()) {
			StudentModel idd=getId.get();
			idd.setFirstName(mode.getFirstName());
			idd.setLastName(mode.getLastName());
			idd.setAge(mode.getAge());
			idd.setDateOfBirth(mode.getDateOfBirth());
			idd.setMailId(mode.getMailId());
			studentrepo.save(idd);
			return ResponseEntity.status(HttpStatus.CREATED).body(Id + " Is Updated");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Id + " Is not updated");
		
	}
	
}
