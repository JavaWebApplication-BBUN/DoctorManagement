package com.doctor.service;

import com.doctor.model.Doctor;
import com.doctor.reppository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = doctorRepository.getAllDoctors();
        String uploadDir = "D:/uploads/";

        for (Doctor doc : doctors) {
            java.io.File file = new java.io.File(uploadDir + doc.getAvatar());
            if (!file.exists() || doc.getAvatar() == null || doc.getAvatar().isEmpty()) {
                doc.setAvatar("avatarDefault.webp");
            }
        }
        return doctors;
    }

    public Doctor getDoctorById(int id) {
        Doctor doctor = doctorRepository.getDoctorById(id);
        String uploadDir = "D:/uploads/";

        java.io.File file = new java.io.File(uploadDir + doctor.getAvatar());
        if (!file.exists() || doctor.getAvatar() == null || doctor.getAvatar().isEmpty()) {
            doctor.setAvatar("avatarDefault.webp");
        }

        return doctor;
    }
}
