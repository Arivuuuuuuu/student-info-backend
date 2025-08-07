package com.dev.iqtds.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.iqtds.models.StudentModel;

public interface StudentRepository extends JpaRepository<StudentModel, Long>{

}
