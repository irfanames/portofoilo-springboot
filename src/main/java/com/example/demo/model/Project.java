package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Project {
	private Long id;

	@NotBlank(message = "Nama proyek wajib diisi")
	@Size(max = 100, message = "Nama proyek maksimal 100 karakter")
	private String name;

	@NotBlank(message = "Deskripsi proyek wajib diisi")
	@Size(max = 1000, message = "Deskripsi maksimal 1000 karakter")
	private String description;

	@NotBlank(message = "Teknologi wajib diisi")
	private String technology;

	private String link;
	private String category;

	public Project() {}

	public Project(Long id, String name, String description, String technology, String link, String category) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.technology = technology;
		this.link = link;
		this.category = category;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
	public String getTechnology() { return technology; }
	public void setTechnology(String technology) { this.technology = technology; }
	public String getLink() { return link; }
	public void setLink(String link) { this.link = link; }
	public String getCategory() { return category; }
	public void setCategory(String category) { this.category = category; }
	public String getSlug() {
		return name == null ? "project" : name.toLowerCase(java.util.Locale.ROOT)
				.replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");
	}
}
