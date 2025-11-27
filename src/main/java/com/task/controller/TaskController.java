package com.task.controller;

import com.task.dto.TaskDTO;
import com.task.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@AllArgsConstructor

public class TaskController {

    private final TaskService taskService;
    @PostMapping("/task")
    public TaskDTO createTask(@RequestBody TaskDTO taskDTO) {
        return taskService.createTask(taskDTO);
    }
    @GetMapping("/taskget/{id}")
    public TaskDTO getTask(@PathVariable String id) {
        return taskService.getTask(id);
    }
    @PutMapping("/taskupdate/{id}")
    public TaskDTO updateTask(@PathVariable String id, @RequestBody TaskDTO taskDTO) {
        return taskService.updateTask(id, taskDTO);
    }
    @DeleteMapping("/taskdelete/{id}")
    public String deleteTask(@PathVariable String id) {
        return taskService.deleteTask(id);
    }
    @GetMapping("/task/done")
    public List<TaskDTO> taskDone(@RequestParam String taskStatus) {
        return taskService.taskDone("done");
    }
    @GetMapping("/task/notdone")
    public List<TaskDTO> taskNotDone(@RequestParam String taskStatus) {
        return taskService.taskNotDone("not done");
    }
    @GetMapping("/task/inprogress")
    public List<TaskDTO> taskInProgress(@RequestParam String taskStatus) {
        return taskService.taskInProgress("Inprogress");
    }
    @PutMapping("/task/status/{id}")
    public TaskDTO updateTaskStatus(@PathVariable String id, @RequestParam String taskStatus) {
        return taskService.updateTaskStatus(id, taskStatus);
    }
}
