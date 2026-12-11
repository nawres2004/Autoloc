
package com.example.autoloc.services;

import java.math.BigDecimal;
import com.example.autoloc.entities.Vehicule;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehicule(Long idVehicule);
    void supprimerVehicule(Long idVehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();

    // Keywords
    List<Vehicule> getVehiculesTarifSuperieur(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifInferieur(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesParMarque(String marque);
    List<Vehicule> getVehiculesSuvOuBerline();
    List<Vehicule> getVehiculesParMarqueTarifInferieur(String marque, BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesTriesParTarif();
    List<Vehicule> getVehiculesTriesParTarifDecroissant();
}
