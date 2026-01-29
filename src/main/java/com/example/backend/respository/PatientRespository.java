package com.example.backend.respository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.model.Patient;

@Repository
public interface PatientRespository extends CrudRepository<Patient,Long>{

}
