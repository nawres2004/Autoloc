
package com.example.autoloc.services;
import com.example.autoloc.entities.enums.CategorieVehicule;
import com.example.autoloc.entities.enums.StatutVehicule;
import java.math.BigDecimal;
import com.example.autoloc.entities.Vehicule;
import com.example.autoloc.repositories.VehiculeRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import com.example.autoloc.entities.Equipement;
import com.example.autoloc.repositories.EquipementRepository;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;
@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> consulterVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule consulterVehicule(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        if (equipement.getVehicules() == null) {
            equipement.setVehicules(new ArrayList<>());
        }

        // Éviter d'affecter deux fois le même équipement au même véhicule
        boolean dejaAffecte = equipement.getVehicules().stream()
                .anyMatch(v -> v.getIdVehicule().equals(idVehicule));
        if (!dejaAffecte) {
            equipement.getVehicules().add(vehicule);
        }

        equipementRepository.save(equipement);

        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        if (equipement.getVehicules() != null) {

            equipement.getVehicules().removeIf(
                    v -> v.getIdVehicule().equals(idVehicule)
            );
        }
        equipementRepository.save(equipement);
        return vehicule;
    }

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    // Scénario 8
    @Override
    public List<Vehicule> getVehiculesTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // Scénario 9
    @Override
    public List<Vehicule> getVehiculesTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    // Scénario 10
    @Override
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // Scénario 11
    @Override
    public List<Vehicule> getVehiculesDisponiblesParMarque(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    // Scénario 12
    @Override
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    // Scénario 13
    @Override
    public List<Vehicule> getVehiculesParMarqueTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // Scénario 17
    @Override
    public List<Vehicule> getVehiculesDisponiblesTriesParTarif() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    // Scénario 18
    @Override
    public List<Vehicule> getVehiculesTriesParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    // Q1: Actualisation des données des véhicules
    @Scheduled(fixedRate = 60000, initialDelay = 5000)
    public void actualiserEtatVehicules() {

        // Récupérer la liste des véhicules
        List<Vehicule> vehicules = vehiculeRepository.findAll();

        // Afficher le nombre total de véhicules
        System.out.println("Nombre total de véhicules : " + vehicules.size());

        // Afficher la date et l'heure de l'actualisation
        System.out.println("Date et heure d'actualisation : " +LocalDateTime.now());
    }
    // Q3 : Génération d'un rapport périodique
    // Tous les lundis à 09h00 (cron modifiable via la propriété rapport.vehicules.cron)
    @Scheduled(cron = "${rapport.vehicules.cron:0 0 9 * * MON}")
    public void genererRapportVehicules() {

        // Récupérer tous les véhicules
        List<Vehicule> vehicules = vehiculeRepository.findAll();

        // Calculer le nombre total de véhicules
        int nombreVehicules = vehicules.size();

        // Afficher le rapport
        System.out.println("===== RAPPORT DES VEHICULES =====");
        System.out.println("Nombre total de véhicules : " + nombreVehicules);
        System.out.println("Date et heure de génération : " + LocalDateTime.now());
        System.out.println("=================================");
    }
}
