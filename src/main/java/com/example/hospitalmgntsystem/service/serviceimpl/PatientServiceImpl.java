package com.example.hospitalmgntsystem.service.serviceimpl;

import com.example.hospitalmgntsystem.dto.requestDto.PatientRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.PatientResponseDto;
import com.example.hospitalmgntsystem.entity.Patient;
import com.example.hospitalmgntsystem.repository.PatientRepository;
import com.example.hospitalmgntsystem.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    @Override
    public PatientResponseDto createPatient(PatientRequestDto patientRequestDto) {
        Patient patient = new Patient();
        BeanUtils.copyProperties(patientRequestDto,patient);
        Patient saved = patientRepository.save(patient);
        PatientResponseDto patientResponseDto = new PatientResponseDto();
        BeanUtils.copyProperties(saved,patientResponseDto);
        return patientResponseDto;

    }

    @Override
    public PatientResponseDto updatePatientById(Integer id, PatientRequestDto patientRequestDto) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient Not Found "+id));
        BeanUtils.copyProperties(patientRequestDto,patient);
        Patient updated = patientRepository.save(patient);
        PatientResponseDto patientResponseDto = new PatientResponseDto();
        BeanUtils.copyProperties(updated,patientResponseDto);
        return patientResponseDto;
    }

    @Override
    public PatientResponseDto deletePatientById(Integer id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient Not Found "+id));
        PatientResponseDto patientResponseDto = new PatientResponseDto();
        BeanUtils.copyProperties(patient,patientResponseDto);
        patientRepository.delete(patient);
        return patientResponseDto;
    }

    @Override
    public List<PatientResponseDto> getPatient() {
        List<Patient> patients = patientRepository.findAll();
        List<PatientResponseDto> patientResponseDtos = new ArrayList<>();
        patients.forEach( patient -> {
            PatientResponseDto dto = new PatientResponseDto();
            BeanUtils.copyProperties(patient,dto);
            patientResponseDtos.add(dto);
                });
        return patientResponseDtos;
    }

    @Override
    public PatientResponseDto getPatientById(Integer id) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient Not Found" + id));
        PatientResponseDto patientResponseDto = new PatientResponseDto();
        BeanUtils.copyProperties(patient,patientResponseDto);
        return patientResponseDto;
    }
}
