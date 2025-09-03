package com.Institute.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import com.Institute.Repository.InstituteRepository;
import com.Institute.Entity.InstituteEntity;

@Repository

public class InstituteDao {
	@Autowired
	InstituteRepository ir;
	
	public String postObje( @RequestBody List<InstituteEntity> ie ) {
		ir.saveAll(ie);
		return "Saved Successfully . . . ";
	}
	
	public List<InstituteEntity> goname( ) {
		return ir.findAll();
	}

	public Integer getMaxi() {
		// TODO Auto-generated method stub
		return ir.getMaxi();
	}

	public List<InstituteEntity> getFree(Integer a) {
		// TODO Auto-generated method stub
		return ir.getFree(a);
	}
	
	public Integer getMinFees() {
		return ir.getMinFees();
	}
	
	public Double getAverageFees() {
		return ir.getAverageFees();
	}

	public List<InstituteEntity> getRange() {
		// TODO Auto-generated method stub
		return ir.getRange();
	}

	public List<InstituteEntity> getLikes() {
		// TODO Auto-generated method stub
		return ir.getLikes();
	}
	
	public List<InstituteEntity> getLike() {
		// TODO Auto-generated method stub
		return ir.getLike();
	}

	public Double getSumFee() {
		// TODO Auto-generated method stub
		return ir.getSumFee();
	}
	/*
	public List<InstituteEntity> getAmount() {
		// TODO Auto-generated method stub
		return ir.getAmount();
	}
	*/
	public List<InstituteEntity> getAmo() {
		return ir.getAmo();
	}
}
