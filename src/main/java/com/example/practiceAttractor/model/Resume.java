package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Builder
public class Resume {
    private int id;
    private User applicantId;
    private String name;
    private Category categoryId;
    private float salary;
    private boolean isActive;
    private Timestamp createdDate;
    private Timestamp updateTime;
}
