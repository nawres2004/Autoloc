package com.example.autoloc.controllers;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import com.example.autoloc.entities.Reservation;
import com.example.autoloc.services.IReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    private final IReservationService reservationService;
    @PostMapping
    public Reservation ajouterReservation(
            @RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }
    @PutMapping
    public Reservation modifierReservation(
            @RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }
    @GetMapping
    public List<Reservation> getall() {
        return reservationService.consulterReservations();
    }
    @GetMapping("/getById/{idReservation}")
    public Reservation getReservationById(
            @PathVariable Long idReservation) {
        return reservationService.consulterReservation(idReservation);
    }
    @DeleteMapping("/delete/{idReservation}")
    public void deleteReservation(@PathVariable Long idReservation) {
        reservationService.supprimerReservation(idReservation);
    }

    @GetMapping("/getReservationsByClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/countReservationsByClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }

    // Scénario 14 : GET /reservation/debutApres/2026-11-30
    @GetMapping("/debutApres/{date}")
    public List<Reservation> getReservationsDebutApres(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDebutApres(date);
    }

    // Scénario 15 : GET /reservation/finAvant/2026-12-10
    @GetMapping("/finAvant/{date}")
    public List<Reservation> getReservationsFinAvant(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsFinAvant(date);
    }
}
