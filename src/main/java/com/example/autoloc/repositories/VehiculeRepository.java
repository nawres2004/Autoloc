
package com.example.autoloc.repositories;
import com.example.autoloc.entities.enums.CategorieVehicule;

import com.example.autoloc.entities.enums.StatutVehicule;
import java.math.BigDecimal;
import com.example.autoloc.entities.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();

    // ===== Keywords Spring Data JPA =====

    // Scénario 8 : véhicules dont le tarif est supérieur à une valeur (ex. 100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9 : véhicules dont le tarif est inférieur à une valeur (ex. 50 DT)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10 : véhicules dont le tarif est supérieur ou égal à une valeur (ex. 80 DT)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // Scénario 11 : véhicules d'une marque donnée ET ayant un statut donné (DISPONIBLE)
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 12 : véhicules de la catégorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Scénario 13 : véhicules d'une marque donnée ET dont le tarif est inférieur à une valeur (ex. 100 DT)
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // Scénario 17 : véhicules d'un statut donné (DISPONIBLE) classés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18 : tous les véhicules classés par tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
