/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding.frontend.service;

import com.bidding.system.frontend.bidding.frontend.dto.EditalDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserRequestDTO;
import java.util.Arrays;
import java.util.List;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

/**
 *
 * @author Aluno
 */
@Service
public class AuthRestClientService {
    
   private final RestClient restClient;
   
       public AuthRestClientService() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:9000")
                .build();
    }
       
   public String logar(UserRequestDTO user){
       return restClient.post()
       .uri("/api/auth/logar")
               .body(user)
               .retrieve()
               .body(String.class);
   }
   
       public void registrar(UserDTO user ) {
        user.setRole("FORNECEDOR");
        String retorno = 
            restClient
                .post()
                .uri("/auth/registrar")
                .body(user)
                .retrieve()
                .body(String.class);
    }
       
       public List<EditalDTO> listarEditais(String token) {
        EditalDTO[] editais = restClient.get()
                .uri("/editais/list")
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .body(EditalDTO[].class);

        return Arrays.asList(editais);
    }
           public void criarEdital(EditalDTO edital, String token){
           String retorno = restClient.post()
                   .uri("/editais/novo")
                   .header("Authorization", "Bearer " + token)
                   .retrieve()
                   .body(String.class);

           }
    
//    public String registrarLance(@RequestParam Long editalId, @RequestBody LanceDTO lance, String token){
//        HttpHeaders headers = new HttpHeaders();
//        headers.setBearerAuth(token);
//        HttpEntity entity = new HttpEntity(lance, headers);
//        
//        return restTemplate.exchange(BASE_URL + "/api/auth/lance",
//                HttpMethod.POST, entity, String.class).getBody();
//    }
}
