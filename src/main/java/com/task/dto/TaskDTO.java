package com.task.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor

public class TaskDTO {
    private String id;
    private String taskName;
    private String taskDescription;
    private String taskStatus;

}
