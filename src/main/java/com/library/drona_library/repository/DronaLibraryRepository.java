package com.library.drona_library.repository;

import com.library.drona_library.entity.DronaLibrary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DronaLibraryRepository extends JpaRepository<DronaLibrary, Long> {

    // Custom finder: check if seat number already taken
    boolean existsBySeatNumber(Integer seatNumber);

    // Custom finder: check if mobile number already registered
    boolean existsByMobileNumber(String mobileNumber);

    // Optional: find by mobile number
    DronaLibrary findByMobileNumber(String mobileNumber);


}
