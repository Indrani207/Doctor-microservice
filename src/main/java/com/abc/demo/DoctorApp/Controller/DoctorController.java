package com.abc.demo.DoctorApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.Entity.DoctorEntity;
import com.abc.demo.DoctorApp.Service.DoctorService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // Create a Doctor
    @PostMapping("/create")
    public String createDoctor(@RequestBody DoctorEntity doctorDetails) {
        doctorService.createDoctor(doctorDetails);
        return "Doctor details inserted successfully!";
    }

    // Read all Doctors
    @GetMapping("/all")
    public List<DoctorEntity> readAllDoctors() {
        return doctorService.readAllDoctors();
    }

    // Read particular Doctor by ID
    @GetMapping("/{id}")
    public DoctorDTO readParticularDoctor(@PathVariable Integer id) {
        return doctorService.readParticularDoctor(id);
    }
    // Delete Doctor by ID
    @DeleteMapping("/delete/{id}")
    public String deleteParticularDoctor(@PathVariable int id) {
        doctorService.deleteParticularDoctor(id);
        return "Doctor deleted successfully!";
    }
}