package com.library.drona_library.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "drona_library",
uniqueConstraints = {
@UniqueConstraint(columnNames = "mobileNumber"),
@UniqueConstraint(columnNames = "seatNumber")})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DronaLibrary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Mobile number cannot be blank")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Mobile number must be 10 digits and start with 6-9")
    private String mobileNumber;

    @NotNull(message = "Seat number is required")
    @Min(value = 1, message = "Seat number must be at least 1")
    @Max(value = 100, message = "Seat number cannot be more than 100")
    private Integer seatNumber;

    @NotNull(message = "Time of payment is required")
    private LocalDateTime timeOfPayment;

    @NotBlank(message = "Mode of payment cannot be blank")
    @Pattern(regexp = "Cash|UPI|Card|NetBanking",
            message = "Mode of payment must be Cash, UPI, Card, or NetBanking")
    private String modeOfPayment;

    @NotBlank(message = "Join date with month is required")
    @Pattern(regexp = "^(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) [0-9]{4}$",
            message = "Join date must be in format 'MMM YYYY' (e.g., Aug 2025)")
    private String joinDateWithMonth;


}
