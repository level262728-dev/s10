package ra.edu.doctor.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.doctor.model.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Page<Patient> findByFullNameContainingIgnoreCase(String patientName, Pageable pageable);
}