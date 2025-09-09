package com.example.sringBootCrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.sringBootCrud.model.user;
import com.example.sringBootCrud.repository.userRep;

import jakarta.servlet.http.HttpSession;

@Controller
public class userController {
	
	@Autowired
	private userRep rep;
	
	@RequestMapping("/")
	public String getLogin() {
		return "login";
		
	}
	@PostMapping("/loginuser")
    public String login(@RequestParam String email,
    		@RequestParam String password,
                        HttpSession session) {
		user user=rep.findByemail(email);
            if (user!=null && user.getPassword().equals(password)) {
                session.setAttribute("emp", user);
                return "home";
            }
        
        session.setAttribute("error", "Invalid email or password!");
        return "login";
    }
	@RequestMapping("/register")
	public String getReg() {
		return "reg";
	}
	@PostMapping("/save")
	public String getSave(@ModelAttribute user e, Model model) {
	    try {
			user user=rep.findByemail(e.getEmail());
			if(user!=null) {
		       model.addAttribute("message", "Email already exists!");

			}
			else {
				
				rep.save(e);
				model.addAttribute("message", "Registration successful!");
			}
	    } catch (Exception ex) {
	        model.addAttribute("message", "Registration failed: " + ex.getMessage());
	    }
	    return "reg";  
	}
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login";
    }
	
	
	
}
