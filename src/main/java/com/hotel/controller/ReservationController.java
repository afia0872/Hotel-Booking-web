package com.hotel.controller;

import com.hotel.model.Reservation;
import com.hotel.model.User;
import com.hotel.repository.ReservationRepository;
import com.hotel.repository.UserRepository;
import com.hotel.service.BookingService; // 1. Import the service
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class ReservationController {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BookingService bookingService; // 2. Inject the service

    public ReservationController(ReservationRepository reservationRepository, UserRepository userRepository, BookingService bookingService) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.bookingService = bookingService; // 3. Assign the service
    }

    // Displays the booking form with an empty reservation object
    @GetMapping("/book")
    public String showBookingForm(Model model) {
        model.addAttribute("reservation", new Reservation());
        return "booking";
    }

    // START OF NEW CODE: Use the injected service to calculate the price
    @PostMapping("/book/calculate")
    public String calculatePrice(@ModelAttribute("reservation") Reservation reservation, Model model) {
        // Use the business logic from the service
        Double totalPrice = bookingService.calculateTotalPrice(reservation);
        model.addAttribute("reservation", reservation);
        model.addAttribute("totalPrice", totalPrice);
        return "booking";
    }
    // END OF NEW CODE

    // Handles submission of the booking form, calculates price, and saves
    @PostMapping("/book")
    public String submitBooking(@ModelAttribute Reservation reservation) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        Optional<User> userOptional = userRepository.findByUsername(currentUsername);

        if (userOptional.isPresent()) {
            reservation.setUser(userOptional.get());
            // Use the business logic from the service
            reservation.setTotalPrice(bookingService.calculateTotalPrice(reservation));
            reservationRepository.save(reservation);
            return "redirect:/reservations?booked";
        }
        return "redirect:/book?error";
    }

    // Displays user's reservations
    @GetMapping("/reservations")
    public String showUserReservations(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        Optional<User> userOptional = userRepository.findByUsername(currentUsername);

        if (userOptional.isPresent()) {
            List<Reservation> userReservations = reservationRepository.findByUser(userOptional.get());
            model.addAttribute("reservations", userReservations);
        } else {
            model.addAttribute("reservations", List.of());
        }
        return "reservations";
    }

    // Displays the edit form for a specific reservation
    @GetMapping("/reservations/edit/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Optional<Reservation> reservationOptional = reservationRepository.findById(id);
        if (reservationOptional.isPresent()) {
            model.addAttribute("reservation", reservationOptional.get());
            return "edit-reservation";
        }
        return "redirect:/reservations?notfound";
    }

    // Handles updating an existing reservation
    @PostMapping("/reservations/update/{id}")
    public String updateReservation(@PathVariable Long id, @ModelAttribute Reservation updatedReservation) {
        Optional<Reservation> existingReservationOptional = reservationRepository.findById(id);
        if (existingReservationOptional.isPresent()) {
            Reservation existingReservation = existingReservationOptional.get();

            existingReservation.setRoomType(updatedReservation.getRoomType());
            existingReservation.setStayPeriod(updatedReservation.getStayPeriod());
            existingReservation.setNumberOfRooms(updatedReservation.getNumberOfRooms());
            existingReservation.setNumberOfPersons(updatedReservation.getNumberOfPersons());
            existingReservation.setNumberOfChildren(updatedReservation.getNumberOfChildren());
            existingReservation.setOpenBuffet(updatedReservation.getOpenBuffet());
            existingReservation.setArrivalDate(updatedReservation.getArrivalDate());

            // Use the business logic from the service
            existingReservation.setTotalPrice(bookingService.calculateTotalPrice(existingReservation));

            reservationRepository.save(existingReservation);
        }
        return "redirect:/reservations?updated";
    }

    // Handles deleting a reservation
    @GetMapping("/reservations/delete/{id}")
    public String deleteReservation(@PathVariable Long id) {
        reservationRepository.deleteById(id);
        return "redirect:/reservations?deleted";
    }

    // ❌ REMOVED: The private calculatePrice method is removed to use the BookingService instead.
}