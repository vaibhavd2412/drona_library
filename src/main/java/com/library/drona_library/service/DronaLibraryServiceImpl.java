package com.library.drona_library.service;


import com.library.drona_library.entity.DronaLibrary;
import com.library.drona_library.exception.DuplicateResourceException;
import com.library.drona_library.exception.ResourceNotFoundException;
import com.library.drona_library.repository.DronaLibraryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DronaLibraryServiceImpl implements DronaLibraryService {

    private final DronaLibraryRepository repo;

    public DronaLibraryServiceImpl(DronaLibraryRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public DronaLibrary enrollStudent(DronaLibrary student) {
        // Unique seat check
        if (repo.existsBySeatNumber(student.getSeatNumber())) {
            throw new DuplicateResourceException("Seat number already taken");
        }

        // Unique mobile check
        if (repo.existsByMobileNumber(student.getMobileNumber())) {
            throw new DuplicateResourceException("Mobile number already registered");
        }

        return repo.save(student);
    }

    @Override
    @Transactional(readOnly = true)
    public DronaLibrary getStudentById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DronaLibrary> getAllStudents() {
        return repo.findAll();
    }

    @Override
    @Transactional
    public DronaLibrary updateStudent(Long id, DronaLibrary updatedStudent) {
        DronaLibrary existing = getStudentById(id);

        // If seat changed, check uniqueness
        if (!existing.getSeatNumber().equals(updatedStudent.getSeatNumber())
                && repo.existsBySeatNumber(updatedStudent.getSeatNumber())) {
            throw new DuplicateResourceException("Seat number already taken");
        }

        // If mobile changed, check uniqueness
        if (!existing.getMobileNumber().equals(updatedStudent.getMobileNumber())
                && repo.existsByMobileNumber(updatedStudent.getMobileNumber())) {
            throw new DuplicateResourceException("Mobile number already registered");
        }

        existing.setName(updatedStudent.getName());
        existing.setMobileNumber(updatedStudent.getMobileNumber());
        existing.setSeatNumber(updatedStudent.getSeatNumber());
        existing.setTimeOfPayment(updatedStudent.getTimeOfPayment());
        existing.setModeOfPayment(updatedStudent.getModeOfPayment());
        existing.setJoinDateWithMonth(updatedStudent.getJoinDateWithMonth());

        return repo.save(existing);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id " + id);
        }
        repo.deleteById(id);
    }



}
