package com.ty.crud;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class FetchByBooks {

	public static void main(String[] args) {
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		Books books = em.find(Books.class, 1);
		
		if(books != null) {
			System.out.println(books.getBid());
			System.out.println(books.getBname());
			System.out.println(books.getBprice());
			
			System.out.println("-------Author-----");
			
			Author author  = books.getAuthor();
			
			System.out.println(author.getAname());
			System.out.println(author.getAphone());
		}

	}

}
