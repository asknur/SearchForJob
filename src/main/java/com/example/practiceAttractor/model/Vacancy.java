package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Builder
public class Vacancy {
    private int id;
    private String name;
    private String description;
    private Category categoryId;
    private float salary;
    private int expFrom;
    private int expTo;
    private boolean isActive;
    private User authorId;
    private Timestamp createdDate;
    private Timestamp updateTime;

}
