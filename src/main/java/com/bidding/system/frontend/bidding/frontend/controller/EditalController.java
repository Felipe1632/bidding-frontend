/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bidding.system.frontend.bidding.frontend.controller;

import com.bidding.system.frontend.bidding.frontend.dto.EditalDTO;
import com.bidding.system.frontend.bidding.frontend.service.ApiService;
import com.bidding.system.frontend.bidding.frontend.service.AuthRestClientService;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class EditalController {
    
    @Autowired
    private AuthRestClientService restService;
    
    @GetMapping("/editais")
    public List<EditalDTO> listarEditais(HttpSession session){
        try{
            String token = (String) session.getAttribute("token");
            return restService.listarEditais(token);
        }catch(Exception e){
            return new ArrayList(); 
        }
    }
    
//    @PostMapping("/edital")
//    public String criarEdital(EditalDTO edital, HttpSession session){
//        try{
//            String token = (String) session.getAttribute("token");
//            return restService.criarEdital(edital, token);
//            
//        }catch(Exception e){
//            return "edital?error=true";
//        }
//    }
}
