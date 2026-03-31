
package com.project.disease.repository;

import com.project.disease.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // Custom method
    List<Doctor> findBySpecialization(String specialization);

    List<Doctor> findByLocation(String location);

    List<Doctor> findBySpecializationAndLocation(String specialization, String location);
}