package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.*;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public StudentResponseDTO add(StudentRequestDTO dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setEmail(dto.getEmail());
        s.setAge(dto.getAge());

        Student saved = repo.save(s);
        return mapToResponse(saved);
    }

    public Page<StudentResponseDTO> getAll(int page, int size) {
        return repo.findAll(PageRequest.of(page, size))
                .map(this::mapToResponse);
    }

    public StudentResponseDTO getById(Long id) {
        Student s = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return mapToResponse(s);
    }

    private StudentResponseDTO mapToResponse(Student s) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setEmail(s.getEmail());
        dto.setAge(s.getAge());
        return dto;
    }
}
