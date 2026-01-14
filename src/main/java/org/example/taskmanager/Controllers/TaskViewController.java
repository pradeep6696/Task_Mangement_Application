package org.example.taskmanager.Controllers;

import org.example.taskmanager.DTOs.TaskDto;
import org.example.taskmanager.Entity.Users;
import org.example.taskmanager.Repository.UserRepo;
import org.example.taskmanager.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskViewController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserRepo userRepo;

    // Show all tasks
    @GetMapping
    public String viewTasks(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Users user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<TaskDto> tasks = taskService.getAllTasks(user.getId());
        model.addAttribute("tasks", tasks);

        return "tasks";
    }

    // Show Add Task page
    @GetMapping("/add")
    public String addTaskPage() {
        return "add-task";
    }

    //  Save new task
    @PostMapping("/add")
    public String saveTask(@RequestParam String taskName) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Users user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        TaskDto dto = new TaskDto();
        dto.setTaskName(taskName);

        taskService.saveTask(user.getId(), dto);

        return "redirect:/tasks";
    }

    // Delete task
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable long id) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Users user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        taskService.deleteTask(user.getId(), id);

        return "redirect:/tasks";
    }
}
