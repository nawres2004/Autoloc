
package com.example.autoloc.services;
import java.time.LocalDate;

import com.example.autoloc.entities.Maintenance;
import java.util.List;

public interface IMaintenanceService {
    Maintenance ajouterMaintenance(Maintenance maintenance);
    Maintenance modifierMaintenance(Maintenance maintenance);
    List<Maintenance> consulterMaintenances();
    Maintenance consulterMaintenance(Long idMaintenance);
    void supprimerMaintenance(Long idMaintenance);
    List<Maintenance> getMaintenancesFinEntre(LocalDate dateDebut, LocalDate dateFin);
}
