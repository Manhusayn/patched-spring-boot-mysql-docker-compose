package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

import jakarta.validation.Valid;

@RestController
public class BookController {

	private final BookService service;

	public BookController(BookService service) {
		this.service = service;
	}

	@PostMapping(value = "/add", consumes = "application/json")
	public ResponseEntity<String> createBook(@Valid @RequestBody Book book) {
		service.addBook(book);
		return new ResponseEntity<>("Book is stored in Database", HttpStatus.CREATED);
	}

	@GetMapping(value = "/fetch", produces = "application/json")
	public ResponseEntity<Iterable<Book>> readBooks() {
		return new ResponseEntity<>(service.fetchBooks(), HttpStatus.OK);
	}
}
