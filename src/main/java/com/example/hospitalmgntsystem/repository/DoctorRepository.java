package com.example.hospitalmgntsystem.repository;

import com.example.hospitalmgntsystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository <Doctor, Integer> {
}
