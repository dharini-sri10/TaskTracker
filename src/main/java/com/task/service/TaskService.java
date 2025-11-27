package com.task.service;

import com.task.dto.TaskDTO;
import com.task.entity.TaskEntity;
import com.task.repository.TaskRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@Service
@AllArgsConstructor

public class TaskService {
    private TaskRepository taskRepository;
    public TaskDTO createTask(TaskDTO taskDTO) {
        TaskEntity taskEntity = TaskEntity.builder()
                .id(taskDTO.getId())
                .taskName(taskDTO.getTaskName())
                .taskDescription(taskDTO.getTaskDescription())
                .taskStatus(taskDTO.getTaskStatus())
                .build();
        TaskEntity savedEntity =taskRepository.save(taskEntity);
        return TaskDTO.builder()
                .id(savedEntity.getId())
                .taskName(savedEntity.getTaskName())
                .taskDescription(savedEntity.getTaskDescription())
                .taskStatus(savedEntity.getTaskStatus())
                .build();
    }

    public TaskDTO getTask(String id){
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow();
        return TaskDTO.builder()
                .id(taskEntity.getId())
                .taskName(taskEntity.getTaskName())
                .taskDescription(taskEntity.getTaskDescription())
                .taskStatus(taskEntity.getTaskStatus())
                .build();

    }

    public TaskDTO updateTask(String id, TaskDTO taskDTO){
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow();
        taskEntity.setTaskName(taskDTO.getTaskName());
        taskEntity.setTaskDescription(taskDTO.getTaskDescription());
        taskEntity.setTaskStatus(taskDTO.getTaskStatus());
        TaskEntity updatedEntity = taskRepository.save(taskEntity);
        return TaskDTO.builder()
                .id(updatedEntity.getId())
                .taskName(updatedEntity.getTaskName())
                .taskDescription(updatedEntity.getTaskDescription())
                .taskStatus(updatedEntity.getTaskStatus())
                .build();

    }

    public String deleteTask(String id){
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow();
//        taskRepository.delete(taskEntity);
        return "Deleted Successfully";
    }

    public List<TaskDTO> taskDone(String taskStatus) {
        List<TaskEntity> taskEntities = taskRepository.findByTaskStatus(taskStatus);

        return taskEntities.stream()
                .map(taskEntity -> TaskDTO.builder()
                        .id(taskEntity.getId())
                        .taskName(taskEntity.getTaskName())
                        .taskDescription(taskEntity.getTaskDescription())
                        .taskStatus(taskEntity.getTaskStatus())
                        .build())
                .toList();
    }
    public List<TaskDTO> taskNotDone(String taskStatus) {
        List<TaskEntity> taskEntities = taskRepository.findByTaskStatus(taskStatus);

        return taskEntities.stream()
                .map(taskEntity -> TaskDTO.builder()
                        .id(taskEntity.getId())
                        .taskName(taskEntity.getTaskName())
                        .taskDescription(taskEntity.getTaskDescription())
                        .taskStatus(taskEntity.getTaskStatus())
                        .build())
                .toList();
    }
    public List<TaskDTO> taskInProgress(String taskStatus) {
        List<TaskEntity> taskEntities = taskRepository.findByTaskStatus(taskStatus);

        return taskEntities.stream()
                .map(taskEntity -> TaskDTO.builder()
                        .id(taskEntity.getId())
                        .taskName(taskEntity.getTaskName())
                        .taskDescription(taskEntity.getTaskDescription())
                        .taskStatus(taskEntity.getTaskStatus())
                        .build())
                .toList();
    }
    public TaskDTO updateTaskStatus(String id, String taskStatus) {
        TaskEntity taskEntity = taskRepository.findById(id).orElseThrow();

        taskEntity.setTaskStatus(taskStatus);
        TaskEntity updatedEntity = taskRepository.save(taskEntity);
        return TaskDTO.builder()
                .taskStatus(updatedEntity.getTaskStatus())
                .taskName(updatedEntity.getTaskName())
                .taskDescription(updatedEntity.getTaskDescription())
                .id(updatedEntity.getId())
                .build();
    }

}
