package linka_pc.game_club.reservations;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Обработка http запросов
@RestController
@RequestMapping("/reservation")
public class ReservationController {

    private static final Logger log = LoggerFactory.getLogger(ReservationController.class);
    private final ReservationServise reservationServise;

    public ReservationController(ReservationServise reservationServise) {
        this.reservationServise = reservationServise;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationByID(@PathVariable("id") Long id) {
        log.info("Called getReservationById " + id);
        return ResponseEntity.status(200)
                .body(reservationServise.getReservationById(id));

    }

    @GetMapping()
    public ResponseEntity<List<Reservation>> getAllReservation(
            @RequestParam(name = "roomId", required = false) Long roomId,
            @RequestParam(name = "userId", required = false) Long userId,
            @RequestParam(name = "pageSize", required = false) Integer pageSize,
            @RequestParam(name = "pageNumber", required = false) Integer pageNumber
    ) {
        log.info("Called getAllReservation");
        var filter = new ReservationSearchFilter(
                roomId,
                userId,
                pageSize,
                pageNumber
        );
        return ResponseEntity.ok(reservationServise.searchAllByFilter(
                filter
        ));
    }

    @PostMapping()
    public ResponseEntity<Reservation> createReservation(
            @RequestBody @Valid Reservation reservationToCreate) {
        log.info("Called createReservation");
        return ResponseEntity.status(201)
                .header("test-header", "123")
                .body(reservationServise.createReservation(reservationToCreate));
        //return reservationServise.createReservation(reservationToCreate);

    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> updateReservation(
            @PathVariable("id") Long id,
            @RequestBody @Valid Reservation reservationToUpdate

    ) {
        log.info("Called updateReservation id={}, reservationToUpdate={}",
                id, reservationToUpdate);
        var updated = reservationServise.updateReservation(id, reservationToUpdate);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<Void> deleteReservation(
            @PathVariable("id") Long id
    ) {
        log.info("Called deleteReservation: id{}", id);

        reservationServise.cancelReservation(id);
        return ResponseEntity.ok()
                .build();


    }


    @PostMapping("/{id}/approved")
    public ResponseEntity<Reservation> approveReservation(
            @PathVariable("id") Long id
    ) {
        log.info("Called approveReservation: id={}", id);
        var reservation = reservationServise.approveReservation(id);
        return ResponseEntity.ok(reservation);
    }


}

