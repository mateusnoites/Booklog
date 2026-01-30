package com.mateus.booklog.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mateus.booklog.dto.BookRequestDTO;
import com.mateus.booklog.entity.Book;
import com.mateus.booklog.exceptions.AbsentResourceException;
import com.mateus.booklog.exceptions.ResourceAlreadyExistsException;
import com.mateus.booklog.repository.BookRepository;

@Service
public class BookService {
    
    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> list() {
        Sort sort = Sort.by("title").ascending();
        return bookRepository.findAll(sort);
    }

    public Book create(BookRequestDTO data) {
        Book book = new Book(data);

        Optional<Book> livroExistente = bookRepository.findByTitle(book.getTitle());

        if (livroExistente.isPresent()) {
            throw new ResourceAlreadyExistsException (
                "Livro com título "
                + book.getTitle() +
                "já cadastrado."
            );
        }

        return bookRepository.save(book);
    }

    public void delete(Long id) {
        Optional<Book> book = bookRepository.findById(id);

        if (!book.isPresent()) {
            throw new AbsentResourceException(
                "O livro com id \""
                + id +
                "\" não existe."
            );
        }

        bookRepository.deleteById(id);
    }

    public Book update(Book book) {
        Optional<Book> livroExistente = bookRepository.findById(book.getId());

        if (!livroExistente.isPresent()) {
            throw new AbsentResourceException(
                "O livro com ID "
                + book.getId() +
                " não existe."
            );
        }

        return bookRepository.save(book);
    }

    public List<Book> bestBooks() {
        Sort sort = Sort.by("rating").descending().and(
            Sort.by("entryDate").descending()
        );

        return bookRepository.findAll(sort)
                         .stream()
                         .filter(b -> (b.getRating() != null) && (b.getRating() >= 4))
                         .toList();
    }

}
