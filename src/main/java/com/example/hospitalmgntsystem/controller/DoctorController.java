package com.example.hospitalmgntsystem.controller;

import com.example.hospitalmgntsystem.dto.CommonResponse;
import com.example.hospitalmgntsystem.dto.requestDto.DoctorRequestDto;
import com.example.hospitalmgntsystem.service.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/doctor")
public class DoctorController {
    private final DoctorService doctorService;
    //Create Doctor
    @PostMapping("/createDoctor")
    public ResponseEntity<CommonResponse> createDoctor( @RequestBody DoctorRequestDto doctorRequestDto){
            return ResponseEntity.ok(new CommonResponse(false, "Doctor created successfully", doctorService.createDoctor(doctorRequestDto)));
        }
    //Update Doctor
    @PutMapping("/updateDoctorById/{id}")
    public ResponseEntity<CommonResponse> updateDoctorById(@PathVariable Integer id, @RequestBody DoctorRequestDto doctorRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"Doctor updated successfully",doctorService.updateDoctorById(id,doctorRequestDto)));
    }
   //Delete Doctor
    @DeleteMapping("/deleteDoctorById/{id}")
    public ResponseEntity<CommonResponse> deleteDoctorById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"Doctor deleted successfully",doctorService.deleteDoctorById(id)));
    }
    //Fetch All Doctors
    @GetMapping("/getDoctors")
    public ResponseEntity<CommonResponse> getDoctors(){
        return ResponseEntity.ok(new CommonResponse(false,"Doctors fetched successfully",doctorService.getDoctors()));
    }
    //Fetch Doctor By Id
    @GetMapping("/getDoctorById/{id}")
    public ResponseEntity<CommonResponse> getDoctorById(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"Doctor fetched successfully",doctorService.getDoctorById(id)));
    }

}
