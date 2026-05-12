package com.example.hospitalmgntsystem.service;

import com.example.hospitalmgntsystem.dto.requestDto.DoctorRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.DoctorResponseDto;

import java.util.List;

public interface DoctorService {
 //we return DoctorResponseDto because after creating doctor we want to return some response
    DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto);
    DoctorResponseDto updateDoctorById(Integer id,DoctorRequestDto doctorRequestDto);
    DoctorResponseDto deleteDoctorById(Integer id);
    List<DoctorResponseDto> getDoctors();
    DoctorResponseDto getDoctorById(Integer id);
}
