package com.example.demo.controller;

import com.example.demo.model.ContactMessage;
import com.example.demo.model.Project;
import com.example.demo.model.Profile;
import com.example.demo.model.Skill;
import com.example.demo.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {
	private final PortfolioService portfolioService;

	public ApiController(PortfolioService portfolioService) { this.portfolioService = portfolioService; }

	@GetMapping("/profile")
	public Profile profile() { return portfolioService.getProfile(); }

	@GetMapping("/skills")
	public List<Skill> skills() { return portfolioService.getSkills(); }

	@GetMapping("/projects")
	public List<Project> projects() { return portfolioService.getProjects(); }

	@GetMapping("/projects/{id}")
	public ResponseEntity<?> project(@PathVariable Long id) {
		return portfolioService.getProject(id).<ResponseEntity<?>>map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Proyek tidak ditemukan")));
	}

	@PostMapping("/projects")
	public ResponseEntity<Project> addProject(@Valid @RequestBody Project project) {
		return ResponseEntity.status(HttpStatus.CREATED).body(portfolioService.addProject(project));
	}

	@PutMapping("/projects/{id}")
	public ResponseEntity<?> updateProject(@PathVariable Long id, @Valid @RequestBody Project project) {
		return portfolioService.updateProject(id, project).<ResponseEntity<?>>map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Proyek tidak ditemukan")));
	}

	@DeleteMapping("/projects/{id}")
	public ResponseEntity<?> deleteProject(@PathVariable Long id) {
		if (!portfolioService.deleteProject(id)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "Proyek tidak ditemukan"));
		}
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@PostMapping("/contact")
	public ResponseEntity<?> contact(@Valid @RequestBody ContactMessage message) {
		portfolioService.addMessage(message);
		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Pesan berhasil diterima. Terima kasih!"));
	}
}
