package com.Institute.Services;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Institute.Dao.InstituteDao;
import com.Institute.Entity.InstituteEntity;

@Service

public class InstituteService {
	
	@Autowired
	InstituteDao ida;
	
	public String postObje( @RequestBody List<InstituteEntity> i ) {
		return ida.postObje(i);
	}

	public List<InstituteEntity> goname() {
		// TODO Auto-generated method stub
		return ida.goname();
	}

	public int getMax() {
		
		List<InstituteEntity> x = ida.goname();
		return x.stream().map( y -> y.getFees() ).max(Comparable::compareTo).get();
	}
	
	public InstituteEntity getFeeMax() {
		List<InstituteEntity> x = ida.goname();
		return x.stream()
		        .max(Comparator.comparingInt(InstituteEntity::getFees))
		        .orElse(null);
	}
	
	public List<InstituteEntity> getAscendingByName() {
		
	    List<InstituteEntity> x = ida.goname();
	    return x.stream()
	            .sorted(Comparator.comparing(InstituteEntity::getName))
	            .toList();
	}
	
	public long getCount() {
		List<InstituteEntity> x = ida.goname();
		return x.stream()
				.map( z -> z.getLocation())
				.count();
	}

	public Integer getMaxi() {
		// TODO Auto-generated method stub
		return ida.getMaxi();
	}

	public List<InstituteEntity> getFee(Integer a) {
		// TODO Auto-generated method stub
		return ida.getFree(a);
	}

	public Integer getMinFees() {
		// TODO Auto-generated method stub
		return ida.getMinFees();
	}

	public double getAverageFees() {
		// TODO Auto-generated method stub
		return ida.getAverageFees();
	}

	public List<InstituteEntity> getRange() {
		// TODO Auto-generated method stub
		return ida.getRange();
	}

	public List<InstituteEntity> getLikes() {
		// TODO Auto-generated method stub
		return ida.getLikes();
	}
	
	public List<InstituteEntity> getLike() {
		// TODO Auto-generated method stub
		return ida.getLike();
	}

	public Double getSumFee() {
		// TODO Auto-generated method stub
		return ida.getSumFee();
	}
	/*
	public List<InstituteEntity> getAmount() {
		// TODO Auto-generated method stub
		return ida.getAmount();
	}
	*/
	public List<InstituteEntity> getAmo() {
		return ida.getAmo();
	}

}