package com.ty.crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class Save {

	public static void main(String[] args) {
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Author a1 = new Author(3, "Ganesh Khandekar", 789785263);
		
		Books b1 = new Books(6, "Tails Of LLL", 8400);
		
		Books b2 = new Books(7, "Tails Of GGG", 9800);
		
		b1.setAuthor(a1);
		b2.setAuthor(a1);
		
		et.begin();
		em.persist(a1);
		em.persist(b1);
		em.persist(b2);
		
		et.commit();
		
		System.out.println("Data Saved");
		



	}

}
