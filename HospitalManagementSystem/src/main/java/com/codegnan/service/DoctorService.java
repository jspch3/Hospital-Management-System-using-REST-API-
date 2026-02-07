package com.codegnan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.exception.InvalidDoctorException;
import com.codegnan.model.Doctor;
import com.codegnan.repository.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorRepository doctorRepo;

	public Doctor saveDoctor(Doctor doctor) {
		return doctorRepo.save(doctor);
	}

	public Doctor findById(Integer id) {
		return doctorRepo.findById(id).orElseThrow(()->new InvalidDoctorException("Doctor not found..!"));
	}

	public Doctor findByName(String name) {
		return doctorRepo.findByName(name).orElseThrow(()->new InvalidDoctorException(name+" Doctor not found...!"));
	}

	public Doctor updateById(Doctor doctor, Integer id) {
		Doctor doc=doctorRepo.findById(id).orElseThrow(()->new InvalidDoctorException("Doctor not found"));
		doc.setName(doctor.getName());
		doc.setAge(doctor.getAge());
		doc.setGender(doctor.getGender());
		doc.setMobile(doctor.getMobile());
		doc.setSpecialization(doctor.getSpecialization());
		return doctorRepo.save(doc);
	}

	public List<Doctor> findAll() {
		return doctorRepo.findAll();
	}

	public void deleteById(Integer id) {
		Doctor doc=doctorRepo.findById(id).orElseThrow(()->new InvalidDoctorException("Doctor not found..!"));
		doctorRepo.deleteById(doc.getId());
	}
}
