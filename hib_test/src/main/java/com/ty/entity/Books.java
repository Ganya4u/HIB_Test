package com.ty.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;


@Entity
public class Books {
	
	@Id
	private int bid ;
	
	private String bname ;
	
	private double bprice ;
	
	@ManyToOne
	@JoinColumn(name = "author_id")
	
	private Author author ;
	
	
	
	

	
	

	public Books() {
		
	}



	public Books(int bid, String bname, double bprice) {
		
		this.bid = bid;
		this.bname = bname;
		this.bprice = bprice;
	}



	public int getBid() {
		return bid;
	}



	public void setBid(int bid) {
		this.bid = bid;
	}



	public String getBname() {
		return bname;
	}



	public void setBname(String bname) {
		this.bname = bname;
	}



	public double getBprice() {
		return bprice;
	}



	public void setBprice(double bprice) {
		this.bprice = bprice;
	}



	public Author getAuthor() {
		return author;
	}



	public void setAuthor(Author author) {
		this.author = author;
	}



	
	
	
	
	
	
	
	
	

}
