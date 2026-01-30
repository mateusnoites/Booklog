package com.mateus.booklog.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mateus.booklog.dto.BookRequestDTO;
import com.mateus.booklog.entity.Book;
import com.mateus.booklog.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Book>> list() {
        return ResponseEntity.ok(service.list());
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody BookRequestDTO book) {
        Book savedBook = service.create(book);
        return ResponseEntity
               .status(HttpStatus.CREATED)
               .body(savedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<Book> update(@RequestBody Book book) {
        return ResponseEntity.ok(service.update(book));
    }

    // Funções a parte

    @GetMapping("/best")
    public ResponseEntity<List<Book>> bestBooks() {
        return ResponseEntity.ok(service.bestBooks());
    }

}
