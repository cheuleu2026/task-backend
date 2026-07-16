package com.taskManager.task_backend.controller;

import com.taskManager.task_backend.entities.Task;
import com.taskManager.task_backend.repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Indique que c'est une API REST (elle renverra du JSON, pas des pages HTML)
@RequestMapping("/api/tasks")
@CrossOrigin("http://localhost:5173")//pour autoriser le frontend a envoyer des requetes
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    //lire toutes les taches
    @GetMapping
    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    //ajouter une nouvelle tache
    @PostMapping
    public Task createTask(@RequestBody Task task){
        return taskRepository.save(task);
    }

    //supprimer une tache
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        taskRepository.deleteById(id);
    }

    //mettre a jour une tache(ex:marquer comme terminee)
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,@RequestBody Task taskDetails){

        Task task = taskRepository.findById(id).orElseThrow();

        task.setTitre(taskDetails.getTitre());
        task.setDatePrevue(taskDetails.getDatePrevue());
        task.setHeurePrevue(taskDetails.getHeurePrevue());
        task.setStatus(taskDetails.getStatus());

        return taskRepository.save(task);
    }
}
