package com.ty.crud;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.ty.entity.Author;
import com.ty.entity.Books;

public class FetchByAuthor {

	public static void main(String[] args) {
		EntityManagerFactory emf =	Persistence.createEntityManagerFactory("dev");
		EntityManager em =	emf.createEntityManager();
		
		
		Author author = em.find(Author.class, 1);
		
		if(author != null) {
			System.out.println(author.getAname());
			System.out.println(author.getAphone());
			
			System.out.println("-------Books-----");
			
			List<Books> books = author.getBooks();
			
			for (Books books2 : books) {
				System.out.println(books2.getBname());
				System.out.println(books2.getBprice());
			}
		}
		

	}

}
