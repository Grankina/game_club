package linka_pc.game_club.reservations;


import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;

import java.time.LocalDateTime;

public record Reservation (
        @Null
        Long id,
        @NotNull
        Long userId,
        @NotNull
        Long roomId,
        @FutureOrPresent
        @NotNull
        LocalDateTime startDate,
        @FutureOrPresent
        @NotNull
        LocalDateTime endDate,
        ReservationStatus status

){
}
