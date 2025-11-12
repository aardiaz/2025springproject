package com.bway.springproject.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bway.springproject.model.User;
import com.bway.springproject.repository.ProductRepository;
import com.bway.springproject.service.UserService;
import com.bway.springproject.utils.VerifyRecaptcha;

import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
public class UserController {
	
	@Autowired
	private ProductRepository prodRepo;
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String index(Model model) {
		
		model.addAttribute("pList",prodRepo.findAll());
		return "CustomerHome";
	}
	
	@GetMapping("/login")
	public String getLogin() {
		
		return "LoginForm";
	}
	
	@PostMapping("/login")
	public String postLogin(@ModelAttribute User user,Model model,HttpSession session,@RequestParam("g-recaptcha-response") String gCode) throws IOException {
		
		if(VerifyRecaptcha.verify(gCode)) {
			
				User usr = userService.userLogin(user.getUsername(), user.getPassword());
				
				if(usr != null) {
					
					log.info("--------user login success----");
					
					session.setAttribute("activeuser", usr);
					session.setMaxInactiveInterval(500);
			     	//model.addAttribute("uname",usr.getFname());
					
					if(usr.getRole().equals("CUSTOMER")) {
						
						model.addAttribute("pList",prodRepo.findAll());
						return "CustomerHome";
					}
					
					return "Home";
					
				}else {
					
					log.info("------ login failed --------");
					model.addAttribute("message","user not found !!");
					return "LoginForm";
				}
		}
		
		log.info("------ Not Human -----------");
		model.addAttribute("message","You are Robot !!");
		return "LoginForm";
	}
	
	
	@GetMapping("/signup")
	public String getSignup() {
		
		return "SignupForm";
	}
	
	@PostMapping("/signup")
	public String postSignup(@ModelAttribute User user) {
		
		userService.userSignup(user);
		return "LoginForm";
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		log.info("--------- user logout success--------");
		session.invalidate();//session kill
		return "LoginForm";
	}
	
	@GetMapping("/profile")
	public String getProfile() {
		
		return "Profile";
	}
	
}
