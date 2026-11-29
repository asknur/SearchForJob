package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EducationInfo {
    private int id;
    private Resume resumeId;
    private String institution;
    private int program;
    private LocalDate startDate;
    private LocalDate endDate;
    private String degree;
}
