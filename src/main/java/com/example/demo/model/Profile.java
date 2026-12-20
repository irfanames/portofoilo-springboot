package com.example.demo.model;

import java.util.List;

public record Profile(
		String name,
		String nim,
		String program,
		String headline,
		String about,
		String email,
		String github,
		String location,
		List<Education> education,
		List<Experience> experience) {

	public record Education(String period, String institution, String program, String detail) {}
	public record Experience(String title, String organization, List<String> responsibilities) {}
}
