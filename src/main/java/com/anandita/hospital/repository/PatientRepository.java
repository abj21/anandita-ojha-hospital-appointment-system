package com.anandita.hospital.repository;
import com.anandita.hospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PatientRepository extends JpaRepository<Patient,Long> { Optional<Patient> findByEmailIgnoreCase(String email); }