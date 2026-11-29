package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RespondedApplicant {
    private int id;
    private Resume resumeId;
    private Vacancy vacancyId;
    private boolean confirmation;
}
