package com.example.ToDoListMgm.controller;

import com.example.ToDoListMgm.DTO.ToDoRequest;
import com.example.ToDoListMgm.Service.ToDoService;
import com.example.ToDoListMgm.entity.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class ToDoController {

    @Autowired
    private ToDoService toDoService;

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody ToDoRequest request){
        return toDoService.createTask(request);
    }

   @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                               @RequestParam ToDo.Status status ) {
        {
            return toDoService.updateTaskStatus(id, status);

        }
    }

    @GetMapping
    public ResponseEntity<List<?>> getAllTask() {
        List<ToDo> tasks = toDoService.getAllTasks();
        return ResponseEntity.ok(tasks);
      }

      @GetMapping("/{id}")
      public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        return toDoService.getTaskById(id);
      }

    @DeleteMapping("/{id}")
     public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        return toDoService.deleteTask(id);
    }

    @DeleteMapping("/delete/All")
    public ResponseEntity<?> deleteAll() {
        return toDoService.deleteAll();
    }
}

