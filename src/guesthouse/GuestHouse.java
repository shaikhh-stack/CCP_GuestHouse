package guesthouse;

import java.util.HashMap;

public class GuestHouse {

    // Map of all reservations in the GuestHouse
    private HashMap<Integer, Reservation> reservations = new HashMap<>();

    // Constructor
    public GuestHouse() {
    }

    // Add a reservation to GuestHouse
    public void addReservation(Reservation reservation) {
        if (reservation != null) { // Defensive check
            this.reservations.put(reservation.getReservationNumber(), reservation);
        }
    }

    /**
     * Cancels the specified reservation.
     * Steps:
     * 1. Check if reservation exists
     * 2. Remove it from GuestHouse reservations
     * 3. Remove it from ReserverPayer's reservations
     * 4. Deallocate the room allocated to the reservation
     *
     * @param reservationNumber unique id of reservation to cancel
     * @return feedback text
     */
    public String cancelReservation(int reservationNumber) {
        // Step 1: Get reservation
        Reservation reservation = this.reservations.get(reservationNumber);
        if (reservation == null) {
            return "Reservation not found: " + reservationNumber;
        }

        // Step 2: Remove reservation from GuestHouse map
        this.reservations.remove(reservationNumber);

        // Step 3: Remove reservation from ReserverPayer
        ReserverPayer rp = reservation.getReserverPayer();
        if (rp != null) {
            rp.removeReservation(reservationNumber);
        }

        // Step 4: Deallocate the room
        Room room = reservation.getRoom();
        if (room != null) {
            room.deallocateRoom(reservation);
        }

        // Feedback
        return "Reservation " + reservationNumber + " cancelled successfully.";
    }
}
