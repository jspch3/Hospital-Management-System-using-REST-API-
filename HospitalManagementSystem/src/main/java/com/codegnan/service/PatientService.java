package com.codegnan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.exception.InvalidPatientException;
import com.codegnan.model.Patient;
import com.codegnan.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	private PatientRepository patientRepo;

	public Patient savePatient(Patient patient) {
		
		return patientRepo.save(patient);
	}

	public Patient findById(Integer id) {
		return patientRepo.findById(id).orElseThrow(()->new InvalidPatientException("Patient Not Found...!"));
	}

	public Patient findByName(String name) {
		return patientRepo.findByName(name).orElseThrow(()->new InvalidPatientException(name+" Patient Snot found..!"));
	}

	public Patient updateById(Patient patient, Integer id) {
		Patient pat=patientRepo.findById(id).orElseThrow(()->new InvalidPatientException("Patient not found..!"));
		pat.setName(patient.getName());
		pat.setAge((patient.getAge()));
		pat.setGender(patient.getGender());
		pat.setDisease(patient.getDisease());
		pat.setMobile(patient.getMobile());
		pat.setFee(patient.getFee());
		pat.setDoctor(patient.getDoctor());
		return patientRepo.save(pat);
	}

	public List<Patient> findAll() {
		return patientRepo.findAll();
	}

	public void deleteById(Integer id) {
		Patient pat=patientRepo.findById(id).orElseThrow(()->new InvalidPatientException("Patient Not Found..!"));
		patientRepo.deleteById(pat.getId());
		
	}
}
