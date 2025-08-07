package com.dev.iqtds.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="claim_search")
public class ClaimSearchModel {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(name="claimId")
	//@JsonProperty("claimid")
	private String claimId;
	
	private String filePath;
	private String status;
	private Long count;
		

	public ClaimSearchModel() {
		super();
	}

	public ClaimSearchModel(long id, String claimId, String filePath,String status,Long count) {
		super();
		this.id = id;
		this.claimId = claimId;
		this.filePath = filePath;
		this.status=status;
		this.count=count;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getClaimId() {
		return claimId;
	}

	public void setClaimId(String claimId) {
		this.claimId = claimId;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}	

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	@Override
	public String toString() {
		return "ClaimSearchModel [id=" + id + ", claimId=" + claimId + ", filePath=" + filePath + ", status=" + status
				+ ", count=" + count + "]";
	}

	

}
