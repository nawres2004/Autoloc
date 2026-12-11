package com.example.autoloc.controllers;

import java.math.BigDecimal;import com.example.autoloc.entities.Vehicule;
import com.example.autoloc.services.IVehiculeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;
    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }
    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }
    @GetMapping
    public List<Vehicule> getall() {
        return vehiculeService.consulterVehicules();
    }
    @GetMapping("/getById/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehicule(idVehicule);
    }
    @DeleteMapping("/delete/{idVehicule}")
    public void deleteVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }
    // Affecter un équipement
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    // Désaffecter un équipement
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/getVehiculesByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

    // Scénario 8 : GET /vehicule/tarifSuperieur/100
    @GetMapping("/tarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieur(tarif);
    }

    // Scénario 9 : GET /vehicule/tarifInferieur/50
    @GetMapping("/tarifInferieur/{tarif}")
    public List<Vehicule> getVehiculesTarifInferieur(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieur(tarif);
    }

    // Scénario 10 : GET /vehicule/tarifSuperieurOuEgal/80
    @GetMapping("/tarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgal(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgal(tarif);
    }

    // Scénario 11 : GET /vehicule/disponiblesParMarque/Peugeot
    @GetMapping("/disponiblesParMarque/{marque}")
    public List<Vehicule> getVehiculesDisponiblesParMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesDisponiblesParMarque(marque);
    }

    // Scénario 12 : GET /vehicule/suvOuBerline
    @GetMapping("/suvOuBerline")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.getVehiculesSuvOuBerline();
    }

    // Scénario 13 : GET /vehicule/marqueTarifInferieur/Peugeot/100
    @GetMapping("/marqueTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> getVehiculesParMarqueTarifInferieur(@PathVariable String marque, @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesParMarqueTarifInferieur(marque, tarif);
    }

    // Scénario 17 : GET /vehicule/disponiblesTriesParTarif
    @GetMapping("/disponiblesTriesParTarif")
    public List<Vehicule> getVehiculesDisponiblesTriesParTarif() {
        return vehiculeService.getVehiculesDisponiblesTriesParTarif();
    }

    // Scénario 18 : GET /vehicule/triesParTarifDecroissant
    @GetMapping("/triesParTarifDecroissant")
    public List<Vehicule> getVehiculesTriesParTarifDecroissant() {
        return vehiculeService.getVehiculesTriesParTarifDecroissant();
    }
}
