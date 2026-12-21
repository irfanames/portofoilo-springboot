package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.demo.model.Certificate;
import com.example.demo.model.ContactMessage;
import com.example.demo.model.Profile;
import com.example.demo.model.Project;
import com.example.demo.model.Skill;

@Service
public class PortfolioService {
	private final List<Project> projects = new ArrayList<>();
	private final List<Certificate> certificates = new ArrayList<>();
	private final List<ContactMessage> messages = new ArrayList<>();
	private final AtomicLong nextProjectId = new AtomicLong(4);
	private final AtomicLong nextCertificateId = new AtomicLong(4);

	private final Profile profile = new Profile(
			"Muhammad Irfan", "202515035", "Teknologi Rekayasa Perangkat Lunak",
			"Network & Systems Specialist | Software Engineering",
			"Hello! I'm Muhammad Irfan, a tech enthusiast focused on the synergy between Network Infrastructure and Software Development. Having graduated from SMK Negeri 1 Kotabaru in Computer and Network Engineering, I possess a solid foundation in IT infrastructure. I am currently a student at Politeknik Kelapa Sawit Citra Widya Edukasi. My goal is to bridge the gap between hardware connectivity and software logic, ensuring that applications are built on secure and optimized network environments.",
			"bisnis@irfanames.com", "https://github.com/irfanames", "Indonesia",
			List.of(
					new Profile.Education("Saat ini", "Politeknik Kelapa Sawit Citra Widya Edukasi", "Mahasiswa", ""),
					new Profile.Education("Lulus", "SMK Negeri 1 Kotabaru", "Teknik Komputer dan Jaringan", "")),
			List.of(new Profile.Experience("IT Department Intern", "Palm Oil Company", List.of(
					"Memelihara dan mengelola komputer kantor agar mendukung pekerjaan administrasi.",
					"Mendiagnosis dan menangani gangguan koneksi jaringan perusahaan.",
					"Merencanakan dan memasang sistem kamera CCTV untuk pemantauan area.",
					"Mengelola instalasi perangkat lunak dan memberi dukungan teknis kepada karyawan."))));

	private final List<Skill> skills = List.of(
			new Skill("Java", "Software Engineering", 45),
			new Skill("Tailwind CSS", "Web Development", 40),
			new Skill("Pengembangan Web", "Web Development", 50),
			new Skill("Network Engineering", "Infrastruktur", 75),
			new Skill("Network Troubleshooting", "Infrastruktur", 70),
			new Skill("System Design", "Software Engineering", 35));

	public PortfolioService() {
		projects.add(new Project(
				1L,
				"Sistem Manajemen Pertanian (SIMTAN)",
				"Sistem informasi berbasis Java untuk manajemen hulu ke hilir sektor pertanian, mencakup manajemen lahan, pencatatan tanaman, panen, penjualan & stok otomatis, hingga analisis keuangan kas.",
				"Java, OOP, File I/O",
				"https://github.com/irfanames/SistemManajemenPertanian",
				"Java App"));
		projects.add(new Project(
				2L,
				"Portofolio Web Spring Boot",
				"Aplikasi portofolio web pribadi berbasis Spring Boot dan Thymeleaf lengkap dengan endpoint REST API CRUD, validasi input, tema gelap/terang, serta dashboard admin.",
				"Java, Spring Boot, Thymeleaf, REST API, CSS",
				"https://github.com/irfanames/portofoilo-springboot",
				"Web App"));
		projects.add(new Project(
				3L,
				"Termux WhatsApp Bot",
				"Bot otomasi WhatsApp berbasis Node.js untuk lingkungan Termux dengan berbagai fitur seperti pembuat stiker, manajemen grup, pengumuman, dan perintah utilitas otomatis.",
				"JavaScript, Node.js, Baileys, Termux",
				"https://github.com/irfanames/TERMUX-WHATSAPP-BOT",
				"Automation Bot"));
		certificates.add(new Certificate(1L, "Data Science", "BISA AI Academy", "2026", "", ""));
		certificates.add(new Certificate(2L, "Cloud Computing", "BISA AI Academy", "2026", "", ""));
		certificates.add(new Certificate(3L, "Networking Competition — E-TIME 2026", "Politeknik Negeri Jakarta", "2026", "", "https://drive.google.com/file/d/1DgSZFQsMjacNs0sCOH9FtCb8DHJs1DEB/view?usp=sharing"));
	}

	public Profile getProfile() { return profile; }
	public List<Skill> getSkills() { return skills; }
	public synchronized List<Project> getProjects() { return new ArrayList<>(projects); }
	public synchronized Optional<Project> getProject(Long id) { return projects.stream().filter(project -> project.getId().equals(id)).findFirst(); }
	public synchronized Optional<Project> getProjectBySlug(String slug) { return projects.stream().filter(project -> project.getSlug().equals(slug)).findFirst(); }
	public synchronized Project addProject(Project project) {
		project.setId(nextProjectId.getAndIncrement());
		projects.add(project);
		return project;
	}
	public synchronized Optional<Project> updateProject(Long id, Project changed) {
		int index = indexOfProject(id);
		if (index < 0) return Optional.empty();
		changed.setId(id);
		projects.set(index, changed);
		return Optional.of(changed);
	}
	public synchronized boolean deleteProject(Long id) { return projects.removeIf(project -> project.getId().equals(id)); }
	public synchronized List<Certificate> getCertificates() { return new ArrayList<>(certificates); }
	public synchronized Certificate addCertificate(Certificate certificate) {
		certificate.setId(nextCertificateId.getAndIncrement());
		certificates.add(certificate);
		return certificate;
	}
	public synchronized boolean deleteCertificate(Long id) { return certificates.removeIf(certificate -> certificate.getId().equals(id)); }
	public synchronized void addMessage(ContactMessage message) { messages.add(message); }
	public synchronized List<ContactMessage> getMessages() { return new ArrayList<>(messages); }

	private int indexOfProject(Long id) {
		for (int index = 0; index < projects.size(); index++) {
			if (projects.get(index).getId().equals(id)) return index;
		}
		return -1;
	}
}
