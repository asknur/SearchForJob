package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Builder
public class Messages {
    private int id;
    private RespondedApplicant respondedApplicant;
    private String content;
    private Timestamp timestamp;
}
