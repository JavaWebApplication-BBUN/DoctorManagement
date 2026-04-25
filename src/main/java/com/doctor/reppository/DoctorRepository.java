package com.doctor.reppository;

import com.doctor.model.Doctor;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository {

    private static List<Doctor> doctorList = new ArrayList<>();

    public DoctorRepository() {
        if (doctorList.isEmpty()) {
            doctorList.add(new Doctor(1, "Trần Văn Sáng", "Tim mạch", 15, "0901234567", "Hồ Chí Minh", "avatar1.webp"));
            doctorList.add(new Doctor(2, "Lê Thị Lan", "Nhi khoa", 8, "0912345678", "Hà Nội", "avatar2.webp"));
            doctorList.add(new Doctor(3, "Phạm Minh Tuấn", "Chấn thương chỉnh hình", 12, "0923456789", "Đà Nẵng", "avatar3.webp"));
            doctorList.add(new Doctor(4, "Nguyễn Hoàng Mai", "Da liễu", 5, "0934567890", "Hồ Chí Minh", "avatar4.webp"));
            doctorList.add(new Doctor(5, "Vũ Đức Trí", "Thần kinh", 20, "0945678901", "Cần Thơ", "avatar5.webp"));
        }
    }

    public List<Doctor> getAllDoctors() {
        return doctorList;
    }

    public Doctor getDoctorById(int id) {
        for (Doctor doctor : doctorList) {
            if (doctor.getId() == id) {
                return doctor;
            }
        }
        return null;
    }
}