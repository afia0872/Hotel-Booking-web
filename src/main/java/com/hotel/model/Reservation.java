package com.hotel.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomType; // e.g., Single Deluxe, Family Room
    private Integer stayPeriod; // Number of days
    private Integer numberOfRooms;
    private Integer numberOfPersons;

    // 💡 FIX: Added @Column annotation to map the Java field
    // to the database column 'num_children'
    @Column(name = "num_children")
    private Integer numberOfChildren;

    private String openBuffet; // Yes/No
    private LocalDate arrivalDate;
    private Double totalPrice;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // Link to the User who made the reservation
}