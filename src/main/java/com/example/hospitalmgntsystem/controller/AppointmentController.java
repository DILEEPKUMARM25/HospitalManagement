package com.example.hospitalmgntsystem.controller;

import com.example.hospitalmgntsystem.dto.CommonResponse;
import com.example.hospitalmgntsystem.dto.requestDto.AppointmentRequestDto;
import com.example.hospitalmgntsystem.service.AppointmentService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/appointments")
@AllArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    //Book Appointment
    @PostMapping("/bookAppointment")
    public ResponseEntity<CommonResponse> bookApointment(
            @RequestBody AppointmentRequestDto appointmentRequestDto){
        return ResponseEntity.ok(new CommonResponse(false,"Appointment Booked Successfully",appointmentService.bookAppointment(appointmentRequestDto)));
    }
    //Cancel Appointment
    @PutMapping("/cancel/{id}")
    public ResponseEntity<CommonResponse> cancelAppointment(@PathVariable Integer id){
        return ResponseEntity.ok(new CommonResponse(false,"Appointment Cancelled Successfully",appointmentService.cancelAppointment(id)));
    }
    //Get All Appointment
    @GetMapping("/getAppointments")
    public ResponseEntity<CommonResponse> getAllAppointment(){
        return ResponseEntity.ok(new CommonResponse(false,"All Appointments Fetched Successfully",appointmentService.getAllAppointment()));
    }
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<CommonResponse> getAppointmentsByDoctor(
            @PathVariable Integer doctorId) {
        return ResponseEntity.ok(new CommonResponse(
                        false,
                        "Appointments fetched for doctor",
                        appointmentService.getAppointmentsByDoctor(doctorId)
                )
        );
    }
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<CommonResponse> getAppointmentsByPatient(@PathVariable Integer patientId){
        return ResponseEntity.ok(new CommonResponse(false,"Appointments fetched for Patients",appointmentService.getAppointmentByPatients(patientId)));
    }

}
