package com.sidhu.url_shortener.model;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table
@Entity
public class UrlMapping {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, length = 2048)
	private String Orignalurl;
	@Column( unique = true, length = 10)
	private String shortCode;
    @Column(nullable = false)
	private Long clickcount;
    @Column(nullable = false)
	private LocalDateTime createdAt;
	public String getOrignalurl() {
		return Orignalurl;
	}
	public String getShortcode() {
		return shortCode;
	}
	public Long getClickcount() {
		return clickcount;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setOrignalurl(String orignalurl) {
		Orignalurl = orignalurl;
	}
	public void setShortcode(String shortcode) {
		this.shortCode = shortcode;
	}
	public void setClickcount(Long clickcount) {
		this.clickcount = clickcount;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "UrlMapping [id=" + id + ", Orignalurl=" + Orignalurl + ", shortcode=" + shortCode + ", clickcount="
				+ clickcount + ", createdAt=" + createdAt + "]";
	}
    
}
