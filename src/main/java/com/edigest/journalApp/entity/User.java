package com.edigest.journalApp.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// I WANTED TO LINK A PARTICULAR USER TO A LIST OF JOURNAL ENTRIES
@Entity
@Table(name = "users")
public class User {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY) //gen id auto
	private Long id;
	@Column(unique = true) //unique uname will be there
	@NotNull(message = "User Name should not be null") //while setting value these annotation will do null check
	private String userName;
	@NotBlank(message = "Password should not be blank")
	private String password;
	
	@OneToMany
	private List<JournalEntry> journalEntry = new ArrayList<>();
	private List<String>roles;
	
	public List<String> getRoles() {
		return roles;
	}
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public List<JournalEntry> getJournalEntry() {
		return journalEntry;
	}
	public void setJournalEntry(List<JournalEntry> journalEntry) {
		this.journalEntry = journalEntry;
	}
	public User(Long id, @NotNull(message = "User Name should not be null") String userName,
			@NotBlank(message = "Password should not be blank") String password, List<JournalEntry> journalEntry) {
		super();
		this.id = id;
		this.userName = userName;
		this.password = password;
		this.journalEntry = journalEntry;
	}
	public User() {
	}
	
	
	
}
