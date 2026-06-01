package com.example.session11.repository;

import com.example.session11.entity.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPatientRepository extends JpaRepository <Patient, Long> {
}
