package com.library.drona_library.controller;

import com.library.drona_library.entity.DronaLibrary;
import com.library.drona_library.exception.ResourceNotFoundException;
import com.library.drona_library.service.DronaLibraryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class  DronaLibraryController{

    private final DronaLibraryService service;

    public DronaLibraryController(DronaLibraryService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<DronaLibrary> enrollStudent(@RequestBody DronaLibrary student) {
        DronaLibrary saved = service.enrollStudent(student);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }


    // ✅ Get all students
    @GetMapping
    public ResponseEntity<List<DronaLibrary>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    // ✅ Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<DronaLibrary> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    // ✅ Update student
    @PutMapping("/{id}")
    public ResponseEntity<DronaLibrary> updateStudent(
            @PathVariable Long id,
            @RequestBody DronaLibrary student
    ) {
        return ResponseEntity.ok(service.updateStudent(id, student));
    }

    // ✅ Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

}
