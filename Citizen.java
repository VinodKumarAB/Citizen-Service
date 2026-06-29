package com.example.CitizenService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.CitizenService.entity.CitizenT;
import com.example.CitizenService.repo.CitizenRepo;

@RestController
@RequestMapping("/citizen")
public class Citizen {
	
	@Autowired
	private CitizenRepo crepo;
	@RequestMapping("/test")
	public ResponseEntity<String> test(){
		return new ResponseEntity<>("hello",HttpStatus.OK);
	}

	@RequestMapping("/id/{id}")
	public ResponseEntity<List<CitizenT>> getByid(@PathVariable Integer id){
		List<CitizenT> l=crepo.findByVaccinationCenterId(id);
		return new ResponseEntity<>(l,HttpStatus.OK);
	}
	@PostMapping("/add")
	public ResponseEntity<CitizenT> addCitizen(@RequestBody CitizenT c){
		CitizenT res=crepo.save(c);
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	
}
