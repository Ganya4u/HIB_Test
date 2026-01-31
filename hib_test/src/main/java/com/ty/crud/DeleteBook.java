package com.ty.crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class DeleteBook {

	public static void main(String[] args) {
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		
		Author author = em.find(Author.class, 2);
		
		if(author != null) {
			
			et.begin();
			List<Books> books = author.getBooks();
			
			for (Books books2 : books) {
				if(books2.getBid()==4) {
//			   books2.setAuthor(null);
					em.remove(books2);
					
					
				}
					
				}
			et.commit();
			
			}
		
		System.out.println("Deleted Book");

	}

}
