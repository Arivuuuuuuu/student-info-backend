package com.dev.iqtds.repositories;

import com.dev.iqtds.models.GingeeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GingeeRepository extends JpaRepository<GingeeModel, Long> {
  
}
