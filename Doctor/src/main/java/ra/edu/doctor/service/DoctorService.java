package ra.edu.doctor.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.edu.doctor.model.entity.Doctor;
import ra.edu.doctor.repository.DoctorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public Doctor addDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    @Transactional
    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bác sĩ với id: " + id));

        existingDoctor.setDoctorCode(doctorDetails.getDoctorCode());
        existingDoctor.setFullName(doctorDetails.getFullName());
        existingDoctor.setSpecialization(doctorDetails.getSpecialization());
        existingDoctor.setExperienceYears(doctorDetails.getExperienceYears());

        return existingDoctor;
    }
}