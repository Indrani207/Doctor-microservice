package com.abc.demo.DoctorApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public void createDoctor(DoctorEntity doctorDetails) {
        doctorRepository.save(doctorDetails);
    }

    public List<DoctorEntity> readAllDoctors() {
        return doctorRepository.findAll();
    }

    public DoctorDTO readParticularDoctor(Integer id) {
    	DoctorEntity doctor = doctorRepository.findById(id).orElse(null);

        if (doctor == null) {
            return null;
        }

        DoctorDTO dto = new DoctorDTO();

        dto.setDoctorId(doctor.getDoctorId());
        dto.setDoctorName(doctor.getDoctorName());
        dto.setDoctorAge(doctor.getDoctorAge());
        dto.setDoctorSpeciality(doctor.getDoctorSpeciality());

        return dto;
    }

    public void deleteParticularDoctor(int id) {
        doctorRepository.deleteById(id);
    }
}