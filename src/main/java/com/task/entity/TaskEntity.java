package com.task.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Builder
//@Document(values="task")
@Data
@AllArgsConstructor

public class TaskEntity {
    @Id
    private String id;
    private String taskName;
    private String taskDescription;
    private String taskStatus;
}
