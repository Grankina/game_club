package linka_pc.game_club.reservations;


public record ReservationSearchFilter(
        Long roomId,
        Long userId,
        Integer pageSize,
        Integer pageNumber


) {
}
