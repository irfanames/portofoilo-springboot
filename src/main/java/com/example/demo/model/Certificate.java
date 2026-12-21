package com.example.demo.model;

public class Certificate {
	private Long id;
	private String title;
	private String issuer;
	private String year;
	private String imageUrl;
	private String link;

	public Certificate() {}
	public Certificate(Long id, String title, String issuer, String year, String imageUrl) {
		this(id, title, issuer, year, imageUrl, "");
	}
	public Certificate(Long id, String title, String issuer, String year, String imageUrl, String link) {
		this.id = id; this.title = title; this.issuer = issuer; this.year = year; this.imageUrl = imageUrl; this.link = link;
	}
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getIssuer() { return issuer; }
	public void setIssuer(String issuer) { this.issuer = issuer; }
	public String getYear() { return year; }
	public void setYear(String year) { this.year = year; }
	public String getImageUrl() { return imageUrl; }
	public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
	public String getLink() { return link; }
	public void setLink(String link) { this.link = link; }
}
