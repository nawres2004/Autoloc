
package com.example.autoloc.services;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto);
    ClientResponseDto modifierClient(Long idClient, ClientRequestDto clientRequestDto);
    List<ClientResponseDto> consulterClients();
    ClientResponseDto consulterClient(Long idClient);
    void supprimerClient(Long idClient);
}
