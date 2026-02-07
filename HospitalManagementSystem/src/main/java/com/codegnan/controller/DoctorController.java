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

import com.codegnan.model.Doctor;
import com.codegnan.service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping
	public ResponseEntity<Doctor> saveDoctor(@RequestBody Doctor doctor){
		Doctor doc=doctorService.saveDoctor(doctor);
		return new ResponseEntity<Doctor>(doc,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Doctor> getDoctor(@PathVariable Integer id){
		Doctor doc=doctorService.findById(id);
		return new ResponseEntity<Doctor>(doc,HttpStatus.FOUND);
	}
	
	@GetMapping("/name/{name}")
	public ResponseEntity<Doctor> getDoctorByName(@PathVariable String name){
		Doctor doc=doctorService.findByName(name);
		return new ResponseEntity<Doctor>(doc,HttpStatus.FOUND);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Doctor> updateDoctor(@RequestBody Doctor doctor,@PathVariable Integer id){
		Doctor doc=doctorService.updateById(doctor,id);
		return new ResponseEntity<Doctor>(doc,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<Doctor>> getAllDoctors(){
		List<Doctor> docs=doctorService.findAll();
		return new ResponseEntity<List<Doctor>>(docs,HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity deleteDoctor(@PathVariable Integer id) {
		doctorService.deleteById(id);
		return new ResponseEntity("Deleted Successfully..!",HttpStatus.OK);
	}
}
