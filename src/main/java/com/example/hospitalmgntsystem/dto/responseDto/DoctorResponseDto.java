package com.example.hospitalmgntsystem.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.web.bind.annotation.PostMapping;

@Getter
@Setter
@ToString
public class DoctorResponseDto {
    private Integer id;
    private String name;
    private String specialization;
    private String phoneNumber;
}
