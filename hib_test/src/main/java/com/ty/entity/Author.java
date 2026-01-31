package com.ty.entity;



import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;



@Entity
public class Author {
	
	@Id
	private int aid ;
	
	private String aname ;
	
	@Column(length = 10 , nullable = false , unique = true)
	private long aphone ;
	
	@OneToMany (mappedBy = "author")
	
	private List<Books> books ;
	
	@CreationTimestamp
	private LocalDateTime createdDate;  

	@UpdateTimestamp
	private LocalDateTime updatedDate;  
	
	
	
  
	
	
	public Author() {
		
	}

	public Author(int aid, String aname, long aphone) {
		
		this.aid = aid;
		this.aname = aname;
		this.aphone = aphone;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getAname() {
		return aname;
	}

	public void setAname(String aname) {
		this.aname = aname;
	}

	public long getAphone() {
		return aphone;
	}

	public void setAphone(long aphone) {
		this.aphone = aphone;
	}

	public List<Books> getBooks() {
		return books;
	}

	public void setBooks(List<Books> books) {
		this.books = books;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	

}
