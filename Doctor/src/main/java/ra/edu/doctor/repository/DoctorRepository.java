package ra.edu.doctor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.doctor.model.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}