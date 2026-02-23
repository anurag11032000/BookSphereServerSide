package com.anurag.service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.anurag.entity.Book;
import com.anurag.entity.User;
import com.anurag.repo.BookRepo;
import com.anurag.repo.UserRepo;

@Service
public class BookService {
	@Autowired
	private BookRepo bookRepo;
	
	public boolean saveBook(Book book) {
		
		bookRepo.save(book);
		return  true;
	}
	
	public List<Book> getAllBooks(){
		return bookRepo.findAll();
	}
	
	public Book getBook(int id) {
		return bookRepo.findById(id).orElse(null);
	}
	
	
	public List<Book> getAllBooks(User u){
		return bookRepo.findAllByUser(u);
	}
	
	public boolean deleteBook(int id) {
		if(bookRepo.findById(id).orElse(null)==null) {
			return false;
		}
		bookRepo.deleteById(id);
		return true;
	}
	
	public List<Book> searchBook(String name){
		//return bookRepo.findAllByName(name);
		return bookRepo.findAllByNameLike("%"+name+"%");
	}
	
	public Book updateBook(Book book) {
		Book b = bookRepo.findById(book.getId()).orElse(null);
		if(b == null) {
			return null;
		}
		b.setName(book.getName());
		b.setPrice(book.getPrice());
		bookRepo.save(b);
		return b;
	}
	
	public boolean updateBookCoverImage(int id , byte[]ci) {
		Book b = bookRepo.findById(id).orElse(null);
		if(b == null) {
			return false;
		}
		b.setCoverImage(ci);
		bookRepo.save(b);
		return true;
	}
	
	public boolean updateBookContent(int id , byte[] c) {
		Book b = bookRepo.findById(id).orElse(null);
		if(b == null) {
			return false;
		}
		
		b.setContent(c);
		bookRepo.save(b);
		return true;
	}

	public boolean updateBookCoverImage2(int id, MultipartFile ci) {
		byte [] b;
		try {
			b = ci.getBytes();
		}catch(IOException e) {
			b = null;
		}
		return updateBookCoverImage(id,b);
	}

	public boolean updateBookContent2(int id, MultipartFile ct) {
		byte b[];
		try {
			b = ct.getBytes();
		}catch(IOException e) {
			b = null;
		}
		return updateBookContent(id, b);
	}

	public void save(int id, MultipartFile file) throws IOException {
		Book book = bookRepo.findById(id).orElseThrow();
	    book.setCoverImage(file.getBytes());
	    bookRepo.save(book);
	}

	public void savePdf(int id, MultipartFile file) throws IOException {
		Book book = bookRepo.findById(id).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
	    book.setContent(file.getBytes());
	    bookRepo.save(book);
	}

	public void savePrice(int id, int price) {

	    Book book = bookRepo.findById(id) .orElseThrow(() ->new RuntimeException("Book not found"));
	    book.setPrice(price);
	    bookRepo.save(book);
	}

	public List<Book> searchBooks(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return Collections.emptyList();
        }

        return bookRepo.findByNameContainingIgnoreCase(keyword);
    }

	public Book getBookById(int id) {
	    return bookRepo.findById(id) .orElseThrow(() -> new RuntimeException("Book not found"));
	}
}
