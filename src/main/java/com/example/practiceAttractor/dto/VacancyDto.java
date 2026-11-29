package com.example.practiceAttractor.dto;

import com.example.practiceAttractor.model.Category;
import com.example.practiceAttractor.model.User;
import lombok.Data;

import java.sql.Timestamp;

@Data
public class VacancyDto {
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
