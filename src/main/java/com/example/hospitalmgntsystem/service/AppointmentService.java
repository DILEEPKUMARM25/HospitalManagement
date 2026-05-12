package com.example.hospitalmgntsystem.service;

import com.example.hospitalmgntsystem.dto.requestDto.AppointmentRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.AppointmentResponseDto;

import java.util.List;

public interface AppointmentService {
    AppointmentResponseDto bookAppointment(AppointmentRequestDto appointmentRequestDto);
    AppointmentResponseDto cancelAppointment(Integer id);
    List<AppointmentResponseDto> getAllAppointment();
    List<AppointmentResponseDto> getAppointmentsByDoctor(Integer doctorId);
    List<AppointmentResponseDto> getAppointmentByPatients(Integer patientId);
}
