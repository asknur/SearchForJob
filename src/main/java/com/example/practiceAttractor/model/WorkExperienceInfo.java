package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WorkExperienceInfo {
    private int id;
    private Resume resumeId;
    private int years;
    private String companyInfo;
    private String position;
    private String responsibilities;
}
