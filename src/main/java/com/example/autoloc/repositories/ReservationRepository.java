
package com.example.autoloc.repositories;
import java.time.LocalDate;

import com.example.autoloc.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();

    // ===== Keywords Spring Data JPA =====

    // Scénario 14 : réservations dont la date de début est postérieure à une date donnée
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 15 : réservations dont la date de fin est antérieure à une date donnée
    List<Reservation> findByDateFinBefore(LocalDate date);
}
