package com.example.taskReminder.Schedular;

import com.example.taskReminder.service.EmailService;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Component;
import com.example.taskReminder.model.Taskmodel;
import com.example.taskReminder.service.TaskManager;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class TaskSchedular {

    private final  TaskManager service;
    private final EmailService emailService;

    public TaskSchedular(TaskManager service,EmailService emailService){
        this.service = service;
        this.emailService = emailService;
    }

    //contructor injection
//
//    public TaskSchedular(TaskManager service){
//        this.service = service;
//    }

    @Scheduled(fixedRate = 60000)
    public void checkTask(){
        System.out.println("Scheduling Running..........check task for reminders...");

        List<Taskmodel> tasks = service.getTasks();

        LocalDateTime now = LocalDateTime.now();

        for(Taskmodel task:tasks){


            if(task.getDueDate() != null){

                //check if task is within one hour

                if(task.getDueDate().isBefore(now.plusHours(1)) && task.getDueDate().isAfter(now))

                    System.out.println("Reminder for task:" + task.getTitle());

                //send Email
                emailService.sendEmail(
                        "user@gmail.com" ,"Task Reminder",
                "Reminder" + task.getTitle() + "is due soon!");
            }
//            System.out.println("Task: " + task.getTitle());
//            System.out.println("Due Date: " + task.getDueDate());
        }
    }
}
