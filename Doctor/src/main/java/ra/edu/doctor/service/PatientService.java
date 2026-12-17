package ra.edu.doctor.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ra.edu.doctor.dto.PaginationResponse;
import ra.edu.doctor.model.entity.Patient;
import ra.edu.doctor.repository.PatientRepository;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }

    public Page<Patient> findAllAndSearch(Pageable pageable, String patientName) {
        if (patientName == null || patientName.isBlank()) {
            return patientRepository.findAll(pageable);
        }
        return patientRepository.findByFullNameContainingIgnoreCase(patientName.trim(), pageable);
    }

    public PaginationResponse<Patient> searchPatients(String patientName, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "fullName"));
        Page<Patient> patientPage = findAllAndSearch(pageable, patientName);

        return new PaginationResponse<>(
                patientPage.getContent(),
                patientPage.getTotalPages(),
                patientPage.getTotalElements(),
                patientPage.getNumber()
        );
    }
    public Patient updatePatient(Long id, Patient patientDetails) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bệnh nhân với id: " + id));

        existingPatient.setPatientCode(patientDetails.getPatientCode());
        existingPatient.setFullName(patientDetails.getFullName());
        existingPatient.setPhone(patientDetails.getPhone());
        existingPatient.setAddress(patientDetails.getAddress());

        return patientRepository.save(existingPatient);
    }
}