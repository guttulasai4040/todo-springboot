package com.example.ToDoListMgm.DTO;

import com.example.ToDoListMgm.entity.ToDo;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ToDoRequest {

    private String task;

    private String description;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dueDate;

    private ToDo.Status status;
}
