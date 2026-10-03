
package com.example.autoloc.services;

import com.example.autoloc.entities.Contrat;
import java.util.List;

public interface IContratService {

    Contrat ajouterContrat(Contrat contrat);

    Contrat modifierContrat(Contrat contrat);

    List<Contrat> consulterContrats();

    Contrat consulterContrat(Long idContrat);

    void supprimerContrat(Long idContrat);

    Contrat consulterContratById(Long idContrat);
    void supprimerContratById(Long idContrat);
}
