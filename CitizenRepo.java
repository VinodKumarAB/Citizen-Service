package com.example.CitizenService.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CitizenService.entity.CitizenT;

public interface CitizenRepo extends JpaRepository<CitizenT, Integer>{

	public List<CitizenT> findByVaccinationCenterId(Integer id);
}
