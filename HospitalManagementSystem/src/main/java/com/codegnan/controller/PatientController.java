package com.codegnan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.Patient;
import com.codegnan.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PatientController {
	@Autowired
	private PatientService patientService;
	
	@PostMapping
	public ResponseEntity<Patient> savePatient(@RequestBody Patient patient){
		Patient pat=patientService.savePatient(patient);
		return new ResponseEntity<Patient>(pat,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Patient> getPatient(@PathVariable Integer id){
		Patient pat=patientService.findById(id);
		return new ResponseEntity<Patient>(pat,HttpStatus.FOUND);
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<Patient> getPatientByName(@PathVariable String name){
		Patient pat=patientService.findByName(name);
		return new ResponseEntity<Patient>(pat,HttpStatus.FOUND);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Patient> updatePatient(@RequestBody Patient patient,@PathVariable Integer id){
		Patient pat=patientService.updateById(patient,id);
		return new ResponseEntity<Patient>(pat,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<Patient>> findAllPatients(){
		List<Patient> pats=patientService.findAll();
		return new ResponseEntity<List<Patient>>(pats,HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity deletePatient(@PathVariable Integer id) {
		patientService.deleteById(id);
		return new ResponseEntity("Patient Deleted Successfullyy...!",HttpStatus.OK);
	}
}
