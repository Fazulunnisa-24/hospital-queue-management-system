package com.example.demo.controller;

import com.example.demo.entity.Doctor;
import com.example.demo.repository.DoctorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@CrossOrigin("*")
public class DoctorController {

    private final DoctorRepository doctorRepository;

    public DoctorController(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return doctorRepository.findById(id).orElseThrow();
    }

    @GetMapping("/search")
    public List<Doctor> searchDoctor(@RequestParam String name) {

        return doctorRepository
                .findByDoctorNameContainingIgnoreCase(name);
    }

    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor updatedDoctor) {

        Doctor doctor =
                doctorRepository.findById(id).orElseThrow();

        doctor.setDoctorName(updatedDoctor.getDoctorName());
        doctor.setSpecialization(updatedDoctor.getSpecialization());
        doctor.setConsultationFee(updatedDoctor.getConsultationFee());

        return doctorRepository.save(doctor);
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {

        doctorRepository.deleteById(id);

        return "Doctor Deleted Successfully";
    }
}