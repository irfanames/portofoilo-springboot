package com.example.demo.controller;

import com.example.demo.model.ContactMessage;
import com.example.demo.model.Project;
import com.example.demo.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PortfolioPageController {
	private final PortfolioService portfolioService;
	public PortfolioPageController(PortfolioService portfolioService) { this.portfolioService = portfolioService; }

	@GetMapping("/")
	public String home(Model model) {
		addPortfolioData(model);
		model.addAttribute("contactMessage", new ContactMessage());
		return "index";
	}

	@GetMapping("/project/{slug}")
	public String projectDetail(@PathVariable String slug, Model model) {
		Project project = portfolioService.getProjectBySlug(slug).orElseGet(() -> {
			try { return portfolioService.getProject(Long.parseLong(slug)).orElse(null); }
			catch (NumberFormatException ignored) { return null; }
		});
		if (project == null) return "redirect:/#projects";
		model.addAttribute("project", project);
		model.addAttribute("profile", portfolioService.getProfile());
		return "project-detail";
	}

	@GetMapping("/thank-you")
	public String thankYou(Model model) {
		model.addAttribute("profile", portfolioService.getProfile());
		return "thank-you";
	}

	@PostMapping("/contact")
	public String submitContact(@Valid ContactMessage contactMessage, BindingResult result, Model model) {
		if (result.hasErrors()) {
			addPortfolioData(model);
			model.addAttribute("contactError", "Periksa kembali nama, email, dan pesan Anda.");
			return "index";
		}
		portfolioService.addMessage(contactMessage);
		return "redirect:/thank-you";
	}

	private void addPortfolioData(Model model) {
		model.addAttribute("profile", portfolioService.getProfile());
		model.addAttribute("skills", portfolioService.getSkills());
		model.addAttribute("projects", portfolioService.getProjects());
		model.addAttribute("certificates", portfolioService.getCertificates());
	}
}
