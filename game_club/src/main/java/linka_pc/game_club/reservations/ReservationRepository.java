package linka_pc.game_club.reservations;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<ReservationEntity,Long> {

    //List<ReservationEntity> findAllByStatusIs(ReservationStatus status);

    @Modifying
    @Query("update ReservationEntity r set r.status=:status where r.id=:id")
    void setStatus(
            @Param("id") Long id,
            @Param("status") ReservationStatus reservationStatus
    );

    @Query("select r.id from ReservationEntity r where r.roomId =: roomId and :startDate < r.endDate and r.startDate<:endDate and r.status = :status")
    List<Long> findConflictReservationIds(
            @Param("roomId") Long roomId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            @Param("status") ReservationStatus status
    );

    @Query("select r from ReservationEntity r where (:roomId Is null or r.roomId = :roomId) and (:userId is null or r.userId = :userId)")
    List<ReservationEntity> searchAllByFilter(
            @Param("roomId") Long roomId,
            @Param("userId") Long userId,
            Pageable pageable

    );
}
