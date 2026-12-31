package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Optional;

@Controller
public class TaskController {
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("task", new Task());
        model.addAttribute("total", taskRepository.count());
        model.addAttribute("completed", taskRepository.findAll().stream().filter(Task::isCompleted).count());
        return "index";
    }

    @PostMapping("/tasks")
    public String addTask(@Valid @ModelAttribute("task") Task task, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tasks", taskRepository.findAll());
            model.addAttribute("total", taskRepository.count());
            model.addAttribute("completed", taskRepository.findAll().stream().filter(Task::isCompleted).count());
            return "index";
        }
        taskRepository.save(task);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/toggle")
    public String toggleTask(@PathVariable Long id) {
        Optional<Task> found = taskRepository.findById(id);
        if (found.isPresent()) {
            Task task = found.get();
            task.setCompleted(!task.isCompleted());
            taskRepository.save(task);
        }
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return "redirect:/";
    }
}
