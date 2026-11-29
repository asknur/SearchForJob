package com.example.practiceAttractor.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContactsInfo {
    private int id;
    private int typeId;
    private int resumeId;
    private String value;
}
