package com.example.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.model.Patient;
import com.example.backend.respository.PatientRespository;

@Service
public class PatientServiceImpl implements PatientService{

	@Autowired
	private PatientRespository patientRespository;
	
	
	@Override
	public Patient addPatient(Patient patient) {
		// TODO Auto-generated method stub
		return patientRespository.save(patient);
	}

	@Override
	public Optional<Patient> getPatientById(Long id) {
		// TODO Auto-generated method stub
		return Optional.ofNullable(patientRespository.findById(id).get());
	}

	@Override
	public List<Patient> getPatient() {
		// TODO Auto-generated method stub
		return (List<Patient>) patientRespository.findAll();
	}

	@Override
	public void deletePatient(Long id) {
		// TODO Auto-generated method stub
		patientRespository.deleteById(id);
	}

	@Override
	public Patient updatePatient(Patient patient) {
		// TODO Auto-generated method stub
		return patientRespository.save(patient);
	}

}
