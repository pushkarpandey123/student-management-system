package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.*;
import com.example.studentmanagement.response.ApiResponse;
import com.example.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/students", produces = MediaType.APPLICATION_JSON_VALUE)
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // ADD STUDENT
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiResponse<StudentResponseDTO> addStudent(
            @Valid @RequestBody StudentRequestDTO dto) {

        return new ApiResponse<>("success", service.add(dto));
    }

    // GET ALL STUDENTS (PAGINATION)
    @GetMapping
    public ApiResponse<Page<StudentResponseDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return new ApiResponse<>("success", service.getAll(page, size));
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<StudentResponseDTO> getById(@PathVariable Long id) {

        return new ApiResponse<>("success", service.getById(id));
    }
}
