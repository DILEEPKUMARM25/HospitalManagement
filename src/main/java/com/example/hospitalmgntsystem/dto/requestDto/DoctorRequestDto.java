package com.example.hospitalmgntsystem.dto.requestDto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DoctorRequestDto {
    private String name;
    private String specialization;
    private String phoneNumber;
}
