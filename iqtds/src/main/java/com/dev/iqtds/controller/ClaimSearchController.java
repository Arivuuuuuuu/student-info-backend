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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.dev.iqtds.models.ClaimSearchModel;
import com.dev.iqtds.repositories.ClaimSearchRepository;
import com.dev.iqtds.services.ClaimSearchAsync;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ClaimSearchController {

	@Autowired
	ClaimSearchRepository claimSearchRepository;
	
	@Autowired
	ClaimSearchAsync async;

	@GetMapping("/message")
	public String getMessage() {
		return "Hello Arivv";
	}

	@GetMapping("/allsearches")
	public List<ClaimSearchModel> getAllSearch() {
		return claimSearchRepository.findAll();
	}

	@GetMapping("/search")
	public List<ClaimSearchModel> searchByClaimId(@RequestParam String keyword) {
		return claimSearchRepository.findByClaimId(keyword);
	}

	@GetMapping("/exact-match")
	public List<ClaimSearchModel> searchByExactClaimId(@RequestParam String claimId) {
		return claimSearchRepository.findExactMatch(claimId);
	}
	
	@PostMapping("/search")
	public ResponseEntity<?> searchClaimInFile(@RequestBody ClaimSearchModel input) {
		System.out.println(input);
		input.setStatus("Started");
		claimSearchRepository.saveAndFlush(input);
		ClaimSearchModel result = async.processClaimSearch(input);
		return ResponseEntity.status(HttpStatus.CREATED).body("claim search process " + result.getId() + " started");
	}
	
	@DeleteMapping("/search/{id}")
	public ResponseEntity<?> deleteMapping(@PathVariable("id") Long Id){
		
		Optional<ClaimSearchModel> existingIdd = claimSearchRepository.findById(Id);
		
		if(existingIdd.isPresent()) {
			claimSearchRepository.deleteById(Id);
			return ResponseEntity.ok("claim id " + Id + "is deleted");
		}else {
			return ResponseEntity.status(HttpStatus.CREATED).body("claim id" + Id + " is not deleted");
		}
	}
	
	@PutMapping("/search/{id}")
	public ResponseEntity<?> updateMapping(@PathVariable("id") Long Id, @RequestBody ClaimSearchModel model){
		Optional<ClaimSearchModel> existingId=claimSearchRepository.findById(Id);
		
		if(existingId.isPresent()) {
			ClaimSearchModel existing = existingId.get();
			
			existing.setClaimId(model.getClaimId());
			existing.setFilePath(model.getFilePath());
			claimSearchRepository.save(existing);
			return ResponseEntity.ok("updated");

		}else {
			return ResponseEntity.status(HttpStatus.CREATED).body("Not able to update for the " + Id);
		}
	}

}
