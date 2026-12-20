package com.example.demo.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ContactMessage {
	@NotBlank(message = "Nama wajib diisi")
	@Size(max = 100, message = "Nama maksimal 100 karakter")
	private String name;

	@NotBlank(message = "Email wajib diisi")
	@Email(message = "Format email tidak valid")
	private String email;

	@NotBlank(message = "Pesan wajib diisi")
	@Size(max = 2000, message = "Pesan maksimal 2000 karakter")
	private String message;

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getMessage() { return message; }
	public void setMessage(String message) { this.message = message; }
}
