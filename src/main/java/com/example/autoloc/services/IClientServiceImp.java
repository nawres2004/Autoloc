
package com.example.autoloc.services;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import com.example.autoloc.mapper.ClientMapper;
import com.example.autoloc.repositories.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto) {
        Client client = clientMapper.toEntity(clientRequestDto);
        Client savedClient = clientRepository.save(client);
        return clientMapper.toResponseDto(savedClient);
    }

    @Override
    public ClientResponseDto modifierClient(Long idClient, ClientRequestDto clientRequestDto) {
        return clientRepository.findById(idClient)
                .map(existingClient -> {
                    existingClient.setNom(clientRequestDto.getNom());
                    existingClient.setPrenom(clientRequestDto.getPrenom());
                    existingClient.setEmail(clientRequestDto.getEmail());
                    existingClient.setTelephone(clientRequestDto.getTelephone());
                    return clientMapper.toResponseDto(clientRepository.save(existingClient));
                })
                .orElse(null);
    }

    @Override
    public List<ClientResponseDto> consulterClients() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto consulterClient(Long idClient) {
        return clientRepository.findById(idClient)
                .map(clientMapper::toResponseDto)
                .orElse(null);
    }

    @Override
    public void supprimerClient(Long idClient) {
        clientRepository.deleteById(idClient);
    }
}
