/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding.frontend.controller;

import com.bidding.system.frontend.bidding.frontend.dto.EditalDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserRequestDTO;
import com.bidding.system.frontend.bidding.frontend.service.ApiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class AutoController {
    
    @Autowired
    private ApiService apiService;
    
    
    @PostMapping("/login")
    public String logar(UserRequestDTO dto, HttpSession session){
        try{
            String token = apiService.logar(dto);
            session.setAttribute("token", token);
            return "redirect:/editais";
        }catch(Exception e){
            return "login?error=true";
        }
    }
    
    @PostMapping("/registro")
    public String registrarUsuario(UserDTO user, HttpSession session){
        try{
            String token = apiService.registrarUsuario(user);
            session.setAttribute("token", token);
            return "redirect:/editais";
        }catch(Exception e){
            return "registro?error=true";
        }
    }
    
    @PostMapping("/edital")
    public String criarEdital(EditalDTO edital){
        try{
            //Criar no Service
            String token = apiService.criarEdital.(edital);
            return "redirect:/editais";
        }catch(Exception e){
            return "edital?error=true";
        }
    }
}
