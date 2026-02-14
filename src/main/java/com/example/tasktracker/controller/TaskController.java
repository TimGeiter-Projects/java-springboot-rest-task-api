package com.example.tasktracker.controller;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.tasktracker.service.TaskService;
import com.example.tasktracker.model.entity.Task;

import java.util.List;
@RequestMapping("/api/tasks")
@RestController
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service){
        this.service = service;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return service.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTask(@PathVariable long id){
        return service.getTask(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task saveTask(@RequestBody Task t){
        return service.saveTask(t);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable long id){
        service.deleteTask(id);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable long id, @RequestBody Task t){
        return service.updateTask(id, t);
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleRuntimeException(RuntimeException e) {
        return e.getMessage();
    }
}
