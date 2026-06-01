package com.example.session11.controller;

import com.example.session11.entity.dto.request.PatientDTO;
import com.example.session11.entity.dto.response.ApiResponse;
import com.example.session11.entity.model.Patient;
import com.example.session11.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {
    private final PatientService patientService;
    @PostMapping
    public ResponseEntity<ApiResponse<Patient>> addPatient(@Valid @RequestBody PatientDTO dto){
        log.info("Patient name: {}", dto.getFullName());
        if (dto.getAge() != null && dto.getAge() > 120) {
            log.warn("Patient age is too high: {}", dto.getAge());
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<Patient>builder().success(true).message("success").data(patientService.createPatient(dto)).httpStatus(HttpStatus.CREATED).build());
    }
}
