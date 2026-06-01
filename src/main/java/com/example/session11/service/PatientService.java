package com.example.session11.service;

import com.example.session11.entity.dto.request.PatientDTO;
import com.example.session11.entity.model.Patient;
import com.example.session11.repository.IPatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final IPatientRepository patientRepository;
    public Patient createPatient(PatientDTO dto){
        Patient patient = Patient.builder().fullName(dto.getFullName()).age(dto.getAge()).phoneNumber(dto.getPhoneNumber()).joinDate(LocalDateTime.now()).build();
        return patientRepository.save(patient);
    }
}
