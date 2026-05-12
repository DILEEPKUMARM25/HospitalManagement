package com.example.hospitalmgntsystem.service.serviceimpl;

import com.example.hospitalmgntsystem.dto.requestDto.DoctorRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.DoctorResponseDto;
import com.example.hospitalmgntsystem.entity.Doctor;
import com.example.hospitalmgntsystem.repository.DoctorRepository;
import com.example.hospitalmgntsystem.service.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class DoctorServiceImpl implements DoctorService {
private final DoctorRepository doctorRepository;

    @Override
    public DoctorResponseDto createDoctor(DoctorRequestDto doctorRequestDto) {
        //Create empty doctor entity
        Doctor doctor = new Doctor();
        // Copy properties from request DTO to entity
        BeanUtils.copyProperties(doctorRequestDto, doctor);
        //save the doctor entity to the database using a repository.
        Doctor savedDoctor = doctorRepository.save(doctor);
        // Prepare response DTO
        DoctorResponseDto responseDto = new DoctorResponseDto();
        // Copy properties from saved entity to response DTO
        BeanUtils.copyProperties(savedDoctor, responseDto);
        // Return the response DTO
        return responseDto;
    }

    @Override
    public DoctorResponseDto updateDoctorById(Integer id, DoctorRequestDto doctorRequestDto) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
        // Update entity properties from request DTO
        BeanUtils.copyProperties(doctorRequestDto, doctor);
        // Save updated entity
        Doctor updatedDoctor = doctorRepository.save(doctor);
        // Prepare response DTO
        DoctorResponseDto responseDto = new DoctorResponseDto();
        // Copy properties from updated entity to response DTO
        BeanUtils.copyProperties(updatedDoctor, responseDto);
        // Return the response DTO
        return responseDto;
    }

    @Override
    public DoctorResponseDto deleteDoctorById(Integer id) {
       Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new RuntimeException("Doctor not found with id: " + id));
       DoctorResponseDto responseDto = new DoctorResponseDto();
       BeanUtils.copyProperties(doctor, responseDto);
       doctorRepository.delete(doctor);
         return responseDto;
    }

    @Override
    public List<DoctorResponseDto> getDoctors() {
     List<Doctor> doctorList = doctorRepository.findAll();
     List<DoctorResponseDto> doctorResponseDtoList = new ArrayList<>();
        doctorList.forEach(doctor -> {
            DoctorResponseDto dto = new DoctorResponseDto();
            BeanUtils.copyProperties(doctor, dto);
            doctorResponseDtoList.add(dto);
        });
        return doctorResponseDtoList;
    }

    @Override
    public DoctorResponseDto getDoctorById(Integer id) {
       Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new RuntimeException("Doctor not found with id: " + id));
         DoctorResponseDto responseDto = new DoctorResponseDto();
            BeanUtils.copyProperties(doctor, responseDto);
            return responseDto;
    }
}
