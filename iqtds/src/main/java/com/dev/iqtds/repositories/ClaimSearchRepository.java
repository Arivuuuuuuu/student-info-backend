package com.dev.iqtds.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dev.iqtds.models.ClaimSearchModel;

public interface ClaimSearchRepository extends JpaRepository<ClaimSearchModel,Long>{
	
	List<ClaimSearchModel> findByClaimId(String keyword);
	// select * from ClaimSearchModel where claim_id like '%keyword%'
	
	@Query("Select c from ClaimSearchModel c where c.claimId=:claimId")
	List<ClaimSearchModel> findExactMatch(@Param("claimId") String claimId);
	

}
