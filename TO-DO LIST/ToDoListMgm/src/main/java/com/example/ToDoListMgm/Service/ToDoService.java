package com.example.ToDoListMgm.Service;


import com.example.ToDoListMgm.DTO.ToDoRequest;
import com.example.ToDoListMgm.Repositary.ToDoRepository;
import com.example.ToDoListMgm.entity.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ToDoService {

    @Autowired
    private ToDoRepository toDoRepository;

    public ResponseEntity<?> createTask(ToDoRequest request) {
        ToDo toDo = new ToDo();
        toDo.setTask(request.getTask());
        toDo.setDescription(request.getDescription());
        toDo.setDueDate(request.getDueDate());
        toDo.setStatus(request.getStatus());
        toDo.setCreatedAt(LocalDateTime.now());

        toDoRepository.save(toDo);

        return new ResponseEntity<>("Task created successfully!",HttpStatus.CREATED);

    }

    public ResponseEntity<?> updateTaskStatus(Long id, ToDo.Status status) {
          ToDo toDo = toDoRepository.findById(id)
                  .orElseThrow(()-> new RuntimeException("Task Not Found!"));
          toDo.setStatus(status);
          toDo.setUpdatedAt(LocalDateTime.now());
          toDoRepository.save(toDo);
          return new ResponseEntity<>("Successfully change status!",HttpStatus.ACCEPTED);
    }

    public List<ToDo> getAllTasks() {
        List<ToDo> list = toDoRepository.findAll();
        return list;
    }

    public ResponseEntity<?> getTaskById(Long id) {
        Optional<ToDo> todo = toDoRepository.findById(id);
        if(todo.isPresent()){
            return ResponseEntity.ok(todo.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Task with id " + id + " not found");
        }
    }

    public ResponseEntity<?> deleteTask(Long id) {
        if (toDoRepository.existsById(id)) {
            toDoRepository.deleteById(id);
            return ResponseEntity.ok("Task with id " + id + " deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Task with id " + id + " not found");
        }
    }

    public ResponseEntity<?> deleteAll() {
         toDoRepository.deleteAll();
         return new ResponseEntity<>("Success", HttpStatus.ACCEPTED);
    }
}

