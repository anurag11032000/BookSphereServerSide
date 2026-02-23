package com.anurag.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.anurag.entity.Book;
import com.anurag.entity.User;
import com.anurag.service.BookService;
import com.anurag.service.UserService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class BookController {
	@Autowired
	BookService bookservice;
	
	
	@GetMapping("/")
	public String home() {
		return "Welcome to Book Web Service";
	}
	
	@PostMapping("/saveBook")
	public boolean saveBook(@RequestBody Book book) {
		return bookservice.saveBook(book);
	}
	
	@GetMapping("/booksByName/{name}")
	public List<Book> booksByName(@PathVariable String name) {
		return bookservice.searchBook(name);
	}
	
	@GetMapping("/getBook/{id}")
	public Book getBook(@PathVariable int id) {
		return bookservice.getBook(id);
	}
	
	@GetMapping("/getAllBooks")
	public List<Book> getAllBooks() {
		return bookservice.getAllBooks();
	}
	
	@PostMapping("/getAllBooksByUser")
	public List<Book> getAllBooks(@RequestBody User user) {
		return bookservice.getAllBooks(user);
	}
	
	@PutMapping("updateBook")
	public Book updateBook(@RequestBody Book book) {
		return bookservice.updateBook(book);
	}
	
	@PutMapping("updateBookCoverImage/{id}")
	public boolean updateBookCoverImage(@PathVariable int id, @RequestBody byte[] ci) {
		return bookservice.updateBookCoverImage(id, ci);
	}
	
	@PutMapping("updateBookCoverImage2/{id}")
	public boolean updateBookCoverImage2(@PathVariable int id, @RequestPart MultipartFile ci) {
		return bookservice.updateBookCoverImage2(id, ci);
	}
	
	@PutMapping("updateContent/{id}")
	public boolean updateContent(@PathVariable int id, @RequestBody byte[] c) {
		return bookservice.updateBookContent(id, c);
	}
	
	@PutMapping("updateContent2/{id}")
	public boolean updateContent2(@PathVariable int id, @RequestPart MultipartFile c) {
		return bookservice.updateBookContent2(id, c);
	}
	
	@DeleteMapping("/deleteBook/{id}")
	public boolean deleteBook(@PathVariable int id) {
		return bookservice.deleteBook(id);
	}
	
	@PostMapping("/updateImage/{id}")
	public Boolean updateImage(@PathVariable int id, @RequestParam("cImage") MultipartFile file) throws IOException {
		bookservice.save(id, file);
	    return true;
	}
	
	
	@PostMapping("/updatePdf/{id}")
	public Boolean updatePdf(@PathVariable int id, @RequestParam("ctn") MultipartFile file) throws IOException {
		bookservice.savePdf(id, file);
		return true;
	}
	
	@PostMapping("/updatePrice/{id}/{price}")
	public boolean updatePrice(@PathVariable int id,
	                                           @PathVariable int price) {

	    bookservice.savePrice(id, price);

	    return true;
	}
	
	@GetMapping("/search/{keyword}")
    public ResponseEntity<List<Book>> searchBooks(@PathVariable String keyword) {

        List<Book> books = bookservice.searchBooks(keyword);

        return ResponseEntity.ok(books);
    }
	
	@GetMapping("/getBook2/{id}")
	public ResponseEntity<Book> getBook2(@PathVariable int id) {

	    Book book = bookservice.getBookById(id);

	    return ResponseEntity.ok(book);
	}
	
	 
	 
	
	
	
	
	 
	
	
	
	
	
	
	
	
	
	
}
