package com.colonelkatsu.lifelongJourney.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

	@GetMapping({ "/" })
	public String home(Model model) {
		model.addAttribute("invitationName", "Tamu Undangan");
		return ("index");
	}

	@GetMapping({ "/invitation-to/{invitationName}" })
	public String homeWithName(Model model, @PathVariable String invitationName) {
		model.addAttribute("invitationName", invitationName.replace('+', ' '));
		return ("index");
	}

	@GetMapping({ "/invitation-for/{invitationName}" })
	public String homeWithNameNoGift(Model model, @PathVariable String invitationName) {
		model.addAttribute("invitationName", invitationName.replace('+', ' '));
		return ("index-nogift");
	}
}