package com.example.hospitalmgntsystem.service.serviceimpl;

import com.example.hospitalmgntsystem.dto.requestDto.AppointmentRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.AppointmentResponseDto;
import com.example.hospitalmgntsystem.entity.Appointment;
import com.example.hospitalmgntsystem.entity.Doctor;
import com.example.hospitalmgntsystem.entity.Patient;
import com.example.hospitalmgntsystem.repository.AppointmentRepository;
import com.example.hospitalmgntsystem.repository.DoctorRepository;
import com.example.hospitalmgntsystem.repository.PatientRepository;
import com.example.hospitalmgntsystem.service.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    @Override
    public AppointmentResponseDto bookAppointment(AppointmentRequestDto appointmentRequestDto) {
        Doctor doctor = doctorRepository.findById(appointmentRequestDto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        Patient patient = patientRepository.findById(appointmentRequestDto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(appointmentRequestDto.getAppointmentDate());
        appointment.setStatus("Booked");
        Appointment saved = appointmentRepository.save(appointment);
        AppointmentResponseDto responseDto = new AppointmentResponseDto();
        BeanUtils.copyProperties(saved, responseDto);
        responseDto.setDoctorId(saved.getDoctor().getId());
        responseDto.setPatientId(saved.getPatient().getId());
        return responseDto;
    }

    @Override
    public AppointmentResponseDto cancelAppointment(Integer id) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Appointment Not Found"));
        appointment.setStatus("CANCELLED");
        Appointment updated = appointmentRepository.save(appointment);
        AppointmentResponseDto responseDto = new AppointmentResponseDto();
        BeanUtils.copyProperties(updated,responseDto);
        responseDto.setDoctorId(updated.getDoctor().getId());
        responseDto.setPatientId(updated.getPatient().getId());
        return responseDto;
    }

    @Override
    public List<AppointmentResponseDto> getAllAppointment() {
        List<Appointment> appointmentList = appointmentRepository.findAll();
        List<AppointmentResponseDto> responseDtoList = new ArrayList<>();
        for (Appointment appointment : appointmentList) {
            AppointmentResponseDto responseDto = new AppointmentResponseDto();
            BeanUtils.copyProperties(appointment, responseDto);
            responseDto.setDoctorId(appointment.getDoctor().getId());
            responseDto.setPatientId(appointment.getPatient().getId());
            responseDtoList.add(responseDto);
        }
        return responseDtoList;
    }

    @Override
    public List<AppointmentResponseDto> getAppointmentsByDoctor(Integer doctorId) {

        List<Appointment> appointmentList =
                appointmentRepository.findByDoctorId(doctorId);

        List<AppointmentResponseDto> responseDtoList = new ArrayList<>();

        for (Appointment appointment : appointmentList) {
            AppointmentResponseDto responseDto = new AppointmentResponseDto();
            BeanUtils.copyProperties(appointment, responseDto);
            responseDto.setDoctorId(appointment.getDoctor().getId());
            responseDto.setPatientId(appointment.getPatient().getId());
            responseDtoList.add(responseDto);
        }

        return responseDtoList;
    }

    @Override
    public List<AppointmentResponseDto> getAppointmentByPatients(Integer patientId) {
        List<Appointment> appointmentList =
                appointmentRepository.findByPatientId(patientId);

        List<AppointmentResponseDto> responseDtoList = new ArrayList<>();

        for (Appointment appointment : appointmentList) {
            AppointmentResponseDto responseDto = new AppointmentResponseDto();
            BeanUtils.copyProperties(appointment, responseDto);
            responseDto.setDoctorId(appointment.getDoctor().getId());
            responseDto.setPatientId(appointment.getPatient().getId());
            responseDtoList.add(responseDto);
        }
        return responseDtoList;
    }



}
