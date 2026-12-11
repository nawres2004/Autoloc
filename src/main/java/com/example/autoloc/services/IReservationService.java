
package com.example.autoloc.services;
import java.time.LocalDate;

import com.example.autoloc.entities.Reservation;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation reservation);
    Reservation modifierReservation(Reservation reservation);
    List<Reservation> consulterReservations();
    Reservation consulterReservation(Long idReservation);
    void supprimerReservation(Long idReservation);

    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
    List<Reservation> getReservationsDebutApres(LocalDate date);
    List<Reservation> getReservationsFinAvant(LocalDate date);
}
