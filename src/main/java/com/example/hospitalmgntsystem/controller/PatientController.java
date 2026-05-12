package com.example.hospitalmgntsystem.controller;

import com.example.hospitalmgntsystem.dto.CommonResponse;
import com.example.hospitalmgntsystem.dto.requestDto.PatientRequestDto;
import com.example.hospitalmgntsystem.dto.responseDto.PatientResponseDto;
import com.example.hospitalmgntsystem.service.PatientService;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import org.springframework.data.repository.Repository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/patient")
public class PatientController{
    private final PatientService patientService;
    //Create Patient
    @PostMapping("/createPatient")
    public ResponseEntity<CommonResponse> createPatient (@RequestBody PatientRequestDto patientRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"Patient Created Successfully",patientService.createPatient(patientRequestDto)));
    }
    //Update Patient
    @PutMapping("/updatePatientById/{id}")
    public ResponseEntity<CommonResponse> updatePatientById(@PathVariable Integer id, @RequestBody PatientRequestDto patientRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"Patient Updated Successfully",patientService.updatePatientById(id,patientRequestDto)));
    }
    //Delete Patient
    @DeleteMapping("/deletePatientById/{id}")
    public ResponseEntity<CommonResponse> deletePatientById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"Patient deleted Successfully",patientService.deletePatientById(id)));
    }
    //Fetch All Patient
    @GetMapping("/getPatients")
    public ResponseEntity<CommonResponse> getPatient(){
        return ResponseEntity.ok(new CommonResponse(false,"Patients fetched Successfully",patientService.getPatient()));
    }
    //Fetch Patient by Id
    @GetMapping("/getPatientById/{id}")
    public ResponseEntity<CommonResponse> getPatientById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"Patient Fetched Successfully",patientService.getPatientById(id)));
    }
}
