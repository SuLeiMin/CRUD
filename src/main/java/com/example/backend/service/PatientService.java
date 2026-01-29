package com.example.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.backend.model.Patient;

@Service
public interface PatientService {
	
	public Patient addPatient(Patient patient);
	
	public Optional<Patient> getPatientById(Long id);
	
	public List<Patient> getPatient();
	
	public Patient updatePatient(Patient patient);
	
	public void deletePatient(Long id);
	
	

}
