package com.example.demo.controller;

import com.example.demo.model.Certificate;
import com.example.demo.model.Project;
import com.example.demo.service.PortfolioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {
	private static final String SESSION_KEY = "portfolioAdmin";
	private final PortfolioService portfolioService;
	private final String adminUsername;
	private final String adminPassword;

	public AdminController(PortfolioService portfolioService,
			@Value("${portfolio.admin.username}") String adminUsername,
			@Value("${portfolio.admin.password}") String adminPassword) {
		this.portfolioService = portfolioService;
		this.adminUsername = adminUsername;
		this.adminPassword = adminPassword;
	}

	@GetMapping("/shea")
	public String loginPage(HttpSession session, Model model) {
		if (session.getAttribute(SESSION_KEY) != null) return "redirect:/dashboard";
		model.addAttribute("error", false);
		return "login";
	}

	@PostMapping("/shea")
	public String login(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
		if (adminUsername.equals(username) && adminPassword.equals(password)) {
			session.setAttribute(SESSION_KEY, true);
			return "redirect:/dashboard";
		}
		model.addAttribute("error", true);
		return "login";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}

	@GetMapping("/dashboard")
	public String dashboard(HttpSession session, Model model) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		model.addAttribute("projects", portfolioService.getProjects());
		model.addAttribute("certificates", portfolioService.getCertificates());
		model.addAttribute("newProject", new Project());
		model.addAttribute("newCertificate", new Certificate());
		return "dashboard";
	}

	@PostMapping("/dashboard/projects")
	public String addProject(@ModelAttribute Project project, HttpSession session) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		portfolioService.addProject(project);
		return "redirect:/dashboard#projects";
	}

	@PostMapping("/dashboard/projects/{id}/delete")
	public String deleteProject(@PathVariable Long id, HttpSession session) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		portfolioService.deleteProject(id);
		return "redirect:/dashboard#projects";
	}

	@PostMapping("/dashboard/projects/{id}/edit")
	public String editProject(@PathVariable Long id, @ModelAttribute Project changed, HttpSession session) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		portfolioService.updateProject(id, changed);
		return "redirect:/dashboard#projects";
	}

	@GetMapping("/dashboard/projects/{id}/edit")
	public String editProjectPage(@PathVariable Long id, HttpSession session, Model model) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		Project project = portfolioService.getProject(id).orElse(null);
		if (project == null) return "redirect:/dashboard#projects";
		model.addAttribute("project", project);
		return "edit-project";
	}

	@PostMapping("/dashboard/certificates")
	public String addCertificate(@ModelAttribute Certificate certificate, HttpSession session) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		portfolioService.addCertificate(certificate);
		return "redirect:/dashboard#certificates";
	}

	@PostMapping("/dashboard/certificates/{id}/delete")
	public String deleteCertificate(@PathVariable Long id, HttpSession session) {
		if (session.getAttribute(SESSION_KEY) == null) return "redirect:/shea";
		portfolioService.deleteCertificate(id);
		return "redirect:/dashboard#certificates";
	}

}


