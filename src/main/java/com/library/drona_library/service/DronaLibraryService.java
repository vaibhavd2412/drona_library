package com.library.drona_library.service;

import com.library.drona_library.entity.DronaLibrary;

import java.util.List;
import java.util.Optional;

public interface DronaLibraryService{
    DronaLibrary enrollStudent(DronaLibrary student);
    DronaLibrary getStudentById(Long id);
    List<DronaLibrary> getAllStudents();
    DronaLibrary updateStudent(Long id, DronaLibrary updatedStudent);
    void deleteStudent(Long id);



}

