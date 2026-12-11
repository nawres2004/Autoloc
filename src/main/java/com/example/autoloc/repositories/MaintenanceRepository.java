
package com.example.autoloc.repositories;
import java.util.List;
import java.time.LocalDate;

import com.example.autoloc.entities.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // Scénario 16 : maintenances dont la date de fin est comprise entre deux dates
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
