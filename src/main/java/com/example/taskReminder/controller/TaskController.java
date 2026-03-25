package com.example.taskReminder.controller;

import com.example.taskReminder.model.Taskmodel;
import com.example.taskReminder.service.TaskManager;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController{

//    private TaskManager service = new TaskManager();
private final TaskManager service;

//Constructor injection

    public TaskController(TaskManager service){
        this.service = service;
    }
    //add task

    @PostMapping("/add")
    public String addTask(@RequestBody Taskmodel task){
        service.addTask(task);
        return "Task added successfully";
    }

    //get all task

    @GetMapping("/show")
    public List<Taskmodel> getAllTasks(){
        return service.getTasks();
    }

    //update task

    @PutMapping ("/{id}")
    public String updateTask(@PathVariable int id,@RequestBody Taskmodel task) {
        service.updateTask(id, task);
        return "Task updated successfully";
    }

    //delte task

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id){
        service.deleteTask(id);
        return "Task deleted successfully";
    }
}



