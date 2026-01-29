package com.example.backend.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.model.Patient;
import com.example.backend.service.PatientService;

@RestController
public class ClientController {

	@Autowired
	private PatientService patientService;
	
	@RequestMapping("/")
	public String hello_world() {
		return "HelloWorld";
	}
	
	//add patient
	@PostMapping("/add")
	public  String addPatient(@RequestBody Patient patient) {
		patientService.addPatient(patient);
		return "Patient Added Successfully";
	}
	
	//getPatientById
	@RequestMapping("/patient/{id}")
	public Optional<Patient> getPatientById(@PathVariable("id")Long id ) {
		return patientService.getPatientById(id);
	}
	
	//getPatients
	@RequestMapping("/patients")
	public List<Patient> getPatients(){
		return patientService.getPatient();
	}
	
	//update patient
	@PutMapping("/patient")
	public Patient updatePatient(@RequestBody Patient patient) {
		return patientService .updatePatient(patient);
	}
	
	//deletePatientById
	@DeleteMapping("/patient/{id}")
	public String deletePatient(@PathVariable("id")Long id) {
		 patientService.deletePatient(id);
		 return "Patient Deleted";
	}
	
	
}
