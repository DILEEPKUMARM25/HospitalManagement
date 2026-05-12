package com.example.hospitalmgntsystem.service;

import com.example.hospitalmgntsystem.dto.requestDto.PatientRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.PatientResponseDto;

import java.util.List;

public interface PatientService {
    PatientResponseDto createPatient(PatientRequestDto patientRequestDto);
    PatientResponseDto updatePatientById(Integer id, PatientRequestDto patientRequestDto);
    PatientResponseDto deletePatientById(Integer id);
    List<PatientResponseDto> getPatient();
    PatientResponseDto getPatientById(Integer id);
}
