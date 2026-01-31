package com.ty.crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class Update2 {

	public static void main(String[] args) {
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Author author = em.find(Author.class, 1);
		
		if(author != null) {
			et.begin();
			
			List<Books> books = author.getBooks();
			
			for (Books books2 : books) {
				if(books2.getBid()==1) {
					books2.setBprice(1000);
				}
			}
			
			
			et.commit();
		}
		
		
		System.out.println("Update  Book");
		

	}

}
