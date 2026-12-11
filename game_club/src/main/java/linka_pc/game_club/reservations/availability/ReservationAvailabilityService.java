package linka_pc.game_club.reservations.availability;

import linka_pc.game_club.reservations.ReservationRepository;
import linka_pc.game_club.reservations.ReservationStatus;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

@Service
public class ReservationAvailabilityService {

    private static final Logger log = (Logger) LoggerFactory.getLogger(ReservationAvailabilityService.class);

    private ReservationRepository repository;

    public ReservationAvailabilityService(ReservationRepository repository) {
        this.repository = repository;
    }

    public boolean isReservationAvailable(
            Long roomId,
            LocalDateTime startDate,
            LocalDateTime endDate
    ){
        if(!endDate.isAfter(startDate)){
            throw new IllegalArgumentException("Start date must be 1 hour earlier than end date");
        }

        List<Long> conflictingIds = repository.findConflictReservationIds(
                roomId,
                startDate,
                endDate,
                ReservationStatus.APPROVED
        );
        if (conflictingIds.isEmpty()) {
            return true;
        }
        
        return false;

    }
}

