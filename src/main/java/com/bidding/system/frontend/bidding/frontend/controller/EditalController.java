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
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Aluno
 */
@Controller
@RequestMapping("/editais")
public class EditalController {
    
    @Autowired
    private AuthRestClientService restService;
    
    @GetMapping("/list")
    public String listarEditais(HttpSession session, Model model){
        try{
            String token = (String) session.getAttribute("token");
            System.out.println(token);
            List<EditalDTO> editais = restService.listarEditais(token);
            System.out.println(editais.size());
            model.addAttribute("editais", editais);
            return "editais";
       }catch(Exception e){
            
           model.addAttribute("editais", new ArrayList<>());
           e.printStackTrace();
           return "redirect:/login";
           
       }
   }
    
    @GetMapping("/novo")
    public String criarEdital(EditalDTO edital, HttpSession session, Model model){
        EditalDTO newEdital = new EditalDTO();
        model.addAttribute("edital", newEdital);
        return "editais-criar";
    }
    
    @PostMapping("/novo")
    public String mandarEdital(@ModelAttribute EditalDTO edital, HttpSession session){
        String token = (String) session.getAttribute("token");
        restService.criarEdital(edital, token);
        return "redirect:/editais";
    }
}
