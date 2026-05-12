package com.example.hospitalmgntsystem.dto.responseDto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class AppointmentResponseDto {
    private Integer id;
    private String status;
    private String appointmentDate;
    private Integer doctorId;
    private Integer patientId;
}
