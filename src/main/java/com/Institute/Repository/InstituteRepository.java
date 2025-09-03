package com.Institute.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Institute.Entity.InstituteEntity;

public interface InstituteRepository extends JpaRepository < InstituteEntity, Integer > {
	
	
	@Query ( value = " SELECT max( fees ) FROM institute_table ", nativeQuery = true )
	Integer getMaxi();

	@Query ( value=" SELECT * FROM institute_table WHERE fees=? ", nativeQuery = true )
	List<InstituteEntity> getFree(Integer a);
	
	@Query(value = "SELECT MIN(fees) FROM institute_table", nativeQuery = true)
	Integer getMinFees();
	
	@Query(value = "SELECT AVG(fees) FROM institute_table", nativeQuery = true)
	Double getAverageFees();
	
	@Query(value = "SELECT * FROM institute_table WHERE fees BETWEEN 25000 AND 30000", nativeQuery = true)
	List<InstituteEntity> getRange();
	
	@Query( value = "SELECT * FROM institute_table WHERE name like 'b%'", nativeQuery = true )
	List<InstituteEntity> getLikes();     
	
	@Query( value = "SELECT * FROM institute_table WHERE name like '%b%'", nativeQuery = true )
	List<InstituteEntity> getLike(); 
	
	@Query(value = "SELECT SUM(fees) FROM institute_table", nativeQuery = true)
	Double getSumFee();
	
	/*
	@Query ( value = "SELECT e FROM InstituteEntity e WHERE e.fees = 18000" )
	public List<InstituteEntity> getAmount();
	*/
	
	@Query ( value = "SELECT e.name FROM InstituteEntity e WHERE e.fees BETWEEN 25000 AND 30000" )
	 List<InstituteEntity> getAmo();
	
}