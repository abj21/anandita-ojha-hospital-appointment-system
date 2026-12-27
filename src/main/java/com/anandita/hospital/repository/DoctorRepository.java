package com.anandita.hospital.repository;
import com.anandita.hospital.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DoctorRepository extends JpaRepository<Doctor,Long> { List<Doctor> findByDepartmentIgnoreCase(String department); }