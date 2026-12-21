package com.example.demo;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private WebApplicationContext context;

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		this.mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
	}

	@Test
	void homePageShowsNimProdiAndNoBrokenHeroGif() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("202515035")))
				.andExpect(content().string(containsString("Teknologi Rekayasa Perangkat Lunak")))
				.andExpect(content().string(containsString("https://github.com/irfanames")))
				.andExpect(content().string(not(containsString("Animation1.gif"))));
	}

	@Test
	void apiProfileReturnsCompleteProfileIncludingGithub() throws Exception {
		mockMvc.perform(get("/api/profile"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.nim").value("202515035"))
				.andExpect(jsonPath("$.program").value("Teknologi Rekayasa Perangkat Lunak"))
				.andExpect(jsonPath("$.github").value("https://github.com/irfanames"));
	}

	@Test
	void apiContactValidationReturnsStructuredBadRequest() throws Exception {
		mockMvc.perform(post("/api/contact")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"name\":\"\",\"email\":\"salah\",\"message\":\"\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.status").value(400))
				.andExpect(jsonPath("$.message").value("Validasi input gagal"))
				.andExpect(jsonPath("$.errors.name").value("Nama wajib diisi"))
				.andExpect(jsonPath("$.errors.email").value("Format email tidak valid"))
				.andExpect(jsonPath("$.errors.message").value("Pesan wajib diisi"));
	}

	@Test
	void apiProjectsValidationReturnsStructuredBadRequest() throws Exception {
		mockMvc.perform(post("/api/projects")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"name\":\"\",\"description\":\"\",\"technology\":\"\"}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.status").value(400))
				.andExpect(jsonPath("$.errors.name").value("Nama proyek wajib diisi"))
				.andExpect(jsonPath("$.errors.description").value("Deskripsi proyek wajib diisi"))
				.andExpect(jsonPath("$.errors.technology").value("Teknologi wajib diisi"));
	}
}
