package com.raghu.books.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.raghu.books.entity.Book;

@RestController
@RequestMapping("/api")
public class BookController {
	
	public BookController() {
		Books();
	}

	private final List<Book> books = new ArrayList<>();

	public void Books() {
		books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Fiction"));
		books.add(new Book("To Kill a Mockingbird", "Harper Lee", "Fiction"));
		books.add(new Book("1984", "George Orwell", "Dystopian"));
		books.add(new Book("Hill House", "Netflix", "Horrer"));
		books.add(new Book("A Brief History of Time", "Stephen Hawking", "Science"));
		books.add(new Book("Mathematics", "Stephen Hawking", "Math"));

	}

	@GetMapping("/allbooks")
	public List<Book> getBooks() {
		return books;
	}

	@GetMapping("/books/{title}")
	public Book getBookById(@PathVariable String title) {
		for (Book book : books) {
			if (book.getTitle().equalsIgnoreCase(title)) {
				return book;
			}
		}
		return null;
	}

	@GetMapping("/books")
	public List<Book> getBooksByCategory(@RequestParam String category) {
		if (category == null) {
			return books;
		}
		List<Book> filteredBooks = new ArrayList<>();
		for (Book book : books) {
			if (book.getCategory().equalsIgnoreCase(category)) {
				filteredBooks.add(book);
			}
		}
		return filteredBooks;
	}
	
	@PostMapping("/books")
	public void addBook(@RequestBody Book newBook) {
		for (Book b : books) {
			if (b.getTitle().equalsIgnoreCase(newBook.getTitle())) {
				return;
			}
		}
		books.add(newBook);
		
	}

}
