package com.Institute.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Institute.Entity.InstituteEntity;
import com.Institute.Services.InstituteService;

@RestController

@RequestMapping ( value = "/Ins/api" )

public class InstituteController {
	
	@Autowired
	InstituteService ie;
	
	@PostMapping ( value = "/postValue" )
	
	public String postObje( @RequestBody List<InstituteEntity> i ) {
		return ie.postObje(i);
	}
	
	@GetMapping ( value = "/get" )
	
	public List<InstituteEntity> goname ( ) {
		return ie.goname();
	}
	
	@GetMapping ( value = "/getMax" )
	
	public int getMax() {
		return ie.getMax();
	}
	
	@GetMapping(value = "/getFeeMax")
	public InstituteEntity getFeeMax() {
		return ie.getFeeMax();
	}
	
	@GetMapping(value = "/getAscend")
	public List<InstituteEntity> getAscendingByName() {
	    return ie.getAscendingByName();
	}
	
	@GetMapping ( value = "/getCount" )
	
	public long getCount () {
		return ie.getCount();
	}
	
	@GetMapping ( value = "/getMaxFee" )
	
	public Integer getMaxi() {
		return ie.getMaxi();
	}
	
	@GetMapping ( value = "/getFee/{a}" )
	
	public List<InstituteEntity> getFee( @PathVariable Integer a ) {
		return ie.getFee(a);
	}
	
	@GetMapping ( value = "/getMinFees" )
	
	public Integer getMinFees( ) {
		return ie.getMinFees();
	}
	
	@GetMapping ( value = "/getAverageFees" )
	
	public double getAverageFees() {
		return ie.getAverageFees();
	}
	
	@GetMapping ( value = "/getRange" )
	public List<InstituteEntity> getRange() {
		return ie.getRange();
	}
	
	@GetMapping ( value = "/getLikes" )
	public List<InstituteEntity> getLikes() {
		return ie.getLikes();
	}
	
	@GetMapping ( value = "/getLike" )
	public List<InstituteEntity> getLike() {
		return ie.getLike();
	}
	
	@GetMapping ( value  = "/getSumFee" )
	
	public Double getSumFee() {
		return ie.getSumFee();
	}
	/*
	@GetMapping ( value = "/getAmount" )
	public List<InstituteEntity> getAmount() {
		return ie.getAmount();
	}
	*/
	@GetMapping ( value = "/getAmo" )
	public List<InstituteEntity> getAmo(){
		return ie.getAmo();
	}
}
