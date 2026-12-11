package com.example.autoloc.controllers;

import com.example.autoloc.config.ValidationExceptionHandler;
import com.example.autoloc.entities.Client;
import com.example.autoloc.mapper.ClientMapperImpl;
import com.example.autoloc.repositories.ClientRepository;
import com.example.autoloc.services.IClientServiceImp;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ClientController.class)
@Import({IClientServiceImp.class, ClientMapperImpl.class, ValidationExceptionHandler.class})
class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClientRepository clientRepository;

    @Test
    void ajouterClient_avecToutesLesInformations_retourne201EtDto() throws Exception {
        when(clientRepository.save(any(Client.class))).thenAnswer(invocation -> {
            Client c = invocation.getArgument(0);
            c.setIdClient(1L);
            return c;
        });

        String payload = """
                {
                  "nom": "Ben Ali",
                  "prenom": "Sami",
                  "email": "sami.benali@example.com",
                  "telephone": "20123456"
                }
                """;

        mockMvc.perform(post("/api/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idClient").value(1))
                .andExpect(jsonPath("$.nom").value("Ben Ali"))
                .andExpect(jsonPath("$.prenom").value("Sami"))
                .andExpect(jsonPath("$.telephone").value("20123456"))
                .andExpect(jsonPath("$.email").doesNotExist());

        ArgumentCaptor<Client> captor = ArgumentCaptor.forClass(Client.class);
        verify(clientRepository).save(captor.capture());
        assertThat(captor.getValue().getEmail()).isEqualTo("sami.benali@example.com");
    }

    @Test
    void ajouterClient_sansEmailNiTelephone_retourne201EtDto() throws Exception {
        when(clientRepository.save(any(Client.class))).thenAnswer(invocation -> {
            Client c = invocation.getArgument(0);
            c.setIdClient(2L);
            return c;
        });

        String payload = """
                {
                  "nom": "Trabelsi",
                  "prenom": "Amine"
                }
                """;

        mockMvc.perform(post("/api/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idClient").value(2))
                .andExpect(jsonPath("$.nom").value("Trabelsi"))
                .andExpect(jsonPath("$.prenom").value("Amine"))
                .andExpect(jsonPath("$.telephone").isEmpty());
    }

    @Test
    void consulterClientParId_existant_retourne200EtDto() throws Exception {
        Client client = new Client();
        client.setIdClient(1L);
        client.setNom("Ben Ali");
        client.setPrenom("Sami");
        client.setEmail("sami.benali@example.com");
        client.setTelephone("20123456");

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        mockMvc.perform(get("/api/clients/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idClient").value(1))
                .andExpect(jsonPath("$.nom").value("Ben Ali"))
                .andExpect(jsonPath("$.prenom").value("Sami"))
                .andExpect(jsonPath("$.telephone").value("20123456"))
                .andExpect(jsonPath("$.email").doesNotExist());
    }

    @Test
    void consulterClientParId_inexistant_retourne404() throws Exception {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/clients/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void ajouterClient_donneesInvalides_retourne400ValidationError() throws Exception {
        String payload = """
                {
                  "nom": "",
                  "prenom": "   ",
                  "email": "email-invalide"
                }
                """;

        mockMvc.perform(post("/api/clients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.nom").value("Le nom est obligatoire"))
                .andExpect(jsonPath("$.prenom").value("Le prénom est obligatoire"))
                .andExpect(jsonPath("$.email").value("L'email doit être valide"));

        verifyNoInteractions(clientRepository);
    }
}
