/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding.frontend.service;

import com.bidding.system.frontend.bidding.frontend.dto.EditalDTO;
import com.bidding.system.frontend.bidding.frontend.dto.LanceDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserRequestDTO;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author Aluno
 */
@Service
public class ApiService {
    private final RestTemplate restTemplate;
    private final String BASE_URL = "http://localhost:9000";
    
    public ApiService(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }
    
    public List<EditalDTO> listarEditais(String token){
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        HttpEntity entity = new HttpEntity(headers);
        
        return restTemplate.exchange(BASE_URL + "/api/editais",
                HttpMethod.GET, entity, new ParameterizedTypeReference< List<EditalDTO> >(){}).getBody();
    }
    
    public String logar(UserRequestDTO user){
        HttpHeaders headers = new HttpHeaders();
        HttpEntity entity = new HttpEntity(headers);
        
        return restTemplate.exchange(BASE_URL + "/api/auth/logar",
                HttpMethod.POST, entity, new ParameterizedTypeReference<String>(){}).getBody();
    }
    
    public String registrarUsuario(UserDTO user){
        HttpHeaders headers = new HttpHeaders();
        HttpEntity entity = new HttpEntity(user,headers);
        
        return restTemplate.exchange(BASE_URL + "/api/auth/registro",
                HttpMethod.POST, entity, String.class).getBody();
    }
    
    public String criarEdital(EditalDTO edital, String token){
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        HttpEntity entity = new HttpEntity(edital,headers);
        
        return restTemplate.exchange(BASE_URL + "/api/auth/edital",
                HttpMethod.POST, entity, String.class).getBody();
    }
    
    public String registrarLance(@RequestParam Long editalId, @RequestBody LanceDTO lance, String token){
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        HttpEntity entity = new HttpEntity(lance, headers);
        
        return restTemplate.exchange(BASE_URL + "/api/auth/lance",
                HttpMethod.POST, entity, String.class).getBody();
    }
}
