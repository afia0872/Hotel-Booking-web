package com.hotel.service;

import com.hotel.model.Reservation;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    // Define the price list for rooms and buffet using constants
    private static final double SINGLE_DELUXE_PRICE = 100.00;
    private static final double DOUBLE_DELUXE_PRICE = 150.00;
    private static final double FAMILY_SUITE_PRICE = 250.00;
    private static final double HONEYMOON_SUITE_PRICE = 300.00;
    private static final double ADULT_BUFFET_PRICE_PER_PERSON = 20.00; // Renamed for clarity
    private static final double CHILD_BUFFET_PRICE_PER_PERSON = 10.00; // Added for complete logic

    /**
     * Calculates the total price for a reservation based on its details.
     * * The total price includes: (Room Rate * Number of Rooms * Nights) + Buffet Cost.
     * * @param reservation The reservation object with user selections.
     * @return The calculated total price.
     */
    public double calculateTotalPrice(Reservation reservation) {
        double roomBaseRate = 0.0;

        // 1. Determine the base room price per night
        switch (reservation.getRoomType()) {
            case "Single Deluxe":
                roomBaseRate = SINGLE_DELUXE_PRICE;
                break;
            case "Double Deluxe":
                roomBaseRate = DOUBLE_DELUXE_PRICE;
                break;
            case "Family Suite":
                roomBaseRate = FAMILY_SUITE_PRICE;
                break;
            case "Honeymoon Suite":
                roomBaseRate = HONEYMOON_SUITE_PRICE;
                break;
            default:
                // Fallback for an unhandled room type
                roomBaseRate = 0.0;
        }

        // 2. Calculate total room cost: Base Rate * Number of Rooms * Stay Period
        // This is a crucial multiplication that was missing in your draft.
        double totalRoomPrice = roomBaseRate
                * reservation.getNumberOfRooms()
                * reservation.getStayPeriod();

        // 3. Calculate total buffet price if selected
        double totalBuffetCost = 0.0;
        if ("Yes".equalsIgnoreCase(reservation.getOpenBuffet())) {

            // Adult buffet cost: Rate * Adults * Nights
            double adultBuffetCost = ADULT_BUFFET_PRICE_PER_PERSON
                    * reservation.getNumberOfPersons()
                    * reservation.getStayPeriod();

            // Child buffet cost: Rate * Children * Nights
            double childBuffetCost = CHILD_BUFFET_PRICE_PER_PERSON
                    * reservation.getNumberOfChildren()
                    * reservation.getStayPeriod();

            totalBuffetCost = adultBuffetCost + childBuffetCost;
        }

        // 4. Return the final sum of prices
        return totalRoomPrice + totalBuffetCost;
    }
}