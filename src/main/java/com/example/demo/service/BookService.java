package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {

	private final BookRepository repo;

	public BookService(BookRepository repo) {
		this.repo = repo;
	}

	public Book addBook(Book book) {
		return repo.save(book);
	}

	public Iterable<Book> fetchBooks() {
		return repo.findAll();
	}
}
