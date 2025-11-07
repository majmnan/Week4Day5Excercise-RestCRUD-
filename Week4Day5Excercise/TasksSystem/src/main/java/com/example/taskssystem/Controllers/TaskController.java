package com.example.taskssystem.Controllers;

import Api.ApiResponse;
import com.example.taskssystem.Models.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks(){
        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task){
        tasks.set(index,task);
        return new ApiResponse("Task updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index){
        tasks.remove(index);
        return new ApiResponse("Task deleted successfully");
    }

    @PutMapping("/complete/{index}")
    public ApiResponse updateStatusToComplete(@PathVariable int index){
        tasks.get(index).setCompleted(true);
        return new ApiResponse("Task completed successfully");
    }

    @GetMapping("/get-title/{title}")
    public Task get(@PathVariable String title) {
        for(Task t : tasks){
            if(t.getTitle().equals(title))
                return t;
        }
        return null;
    }
}
