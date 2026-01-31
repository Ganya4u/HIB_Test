package com.ty.crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class DeleteAuthor {

	public static void main(String[] args) {
		
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Books books = em.find(Books.class, 1);
		
		if(books != null) {
			
			et.begin();
			Author author  = books.getAuthor();
			
			if (author != null ) {
		         
				for (Books  bk : author.getBooks()) {
					bk.setAuthor(null);
				}
				
				em.remove(author);
				
			}
			et.commit();
		}
		
		System.out.println("Deleted Author");
		

	}

}
