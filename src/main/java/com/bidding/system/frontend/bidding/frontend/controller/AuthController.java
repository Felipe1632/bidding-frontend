/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding.frontend.controller;

import com.bidding.system.frontend.bidding.frontend.dto.EditalDTO;
import com.bidding.system.frontend.bidding.frontend.dto.LanceDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserDTO;
import com.bidding.system.frontend.bidding.frontend.dto.UserRequestDTO;
import com.bidding.system.frontend.bidding.frontend.service.ApiService;
import com.bidding.system.frontend.bidding.frontend.service.AuthRestClientService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class AuthController {
    
    @Autowired
    private AuthRestClientService restService;
    
    @GetMapping("/inicio")
    public String home(HttpSession session) {
    return "inicio";  
}
    
    @GetMapping("/login")
    public String login(
        Model model
    ) {
        UserRequestDTO credenciais = new UserRequestDTO();
        model.addAttribute("credenciais", credenciais);
        return "login";
    }
    
    
    @PostMapping("/logar")
    public String logar(UserRequestDTO credenciais, HttpSession session){
        try{
            String token = restService.logar(credenciais);
            System.out.println("TOKEN RECEBIDO:");
            System.out.println(token);
            session.setAttribute("token", token);
            return "redirect:/inicio";
        }catch(Exception e){
            return "redirect:/login?error=true";
        }
    }
    
    @GetMapping("/registrar")
    public String registrar(
            Model model
    ) {
        UserDTO newUser = new UserDTO();
        model.addAttribute("user", newUser);
        return "registrar";
    }
    
    @PostMapping("/registrar")
    public String mandarRegistro(
            @ModelAttribute UserDTO user
    ) {
        restService.registrar(user);
        return "redirect:/login";
    }
    
//    @PostMapping("/lance")
//    public String registrarLance(Long editalId, LanceDTO lance, HttpSession session){
//        try{
//            String token = (String) session.getAttribute("token");
//            restService.registrarLance(editalId, lance, token);
//            
//            return "redirect:/editais";
//        }catch(Exception e){
//            return "lance?error=true";
//        }
//    }
}
