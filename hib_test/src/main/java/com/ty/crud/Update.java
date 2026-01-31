package com.ty.crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class Update {

	public static void main(String[] args) {
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Books books = em.find(Books.class, 1);
		
          if(books != null) {
			
			et.begin();
			
			 Author author = books.getAuthor();
			 
			 if(author.getAid()==1) {
				 author.setAname("XYZ");
			 }
			 
			 em.merge(author);
			
			
			
		    
			
			et.commit();
			
			
		}
          
          System.out.println("Update Success");
		

	}

}
