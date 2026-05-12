package com.example.hospitalmgntsystem.dto.requestDto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRequestDto {
    private String name;
    private Integer age;
    private String gender;
    private String phoneNumber;
}
