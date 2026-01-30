package com.mateus.booklog.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.mateus.booklog.dto.BookRequestDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Book {

    // Propriedades
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(name="publication_date", nullable=false)
    private LocalDate publicationDate;

    @Column(name="reading_start_date")
    private LocalDate readingStartDate;

    @Column(name="reading_end_date")
    private LocalDate readingEndDate;

    @CreationTimestamp
    @Column(name="entry_date", nullable=false, updatable=false)
    private LocalDateTime entryDate;

    @Column(name="number_of_pages", nullable=false)
    private Integer numberOfPages;

    @Column(name="publication_country", nullable=false)
    private String publicationCountry;

    @Column(nullable=false)
    private String author;

    private Double rating;

    @Column(name="is_read", nullable=false)
    private Boolean isRead = false;

    // Construtor
    public Book(BookRequestDTO data) {
        this.title = data.title();
        this.author = data.author();
        this.publicationDate = data.publicationDate();
        this.readingStartDate = data.readingStartDate();
        this.readingEndDate = data.readingEndDate();
        this.numberOfPages = data.numberOfPages();
        this.publicationCountry = data.publicationCountry();
        this.rating = data.rating();
        this.isRead = data.isRead() != null ? data.isRead() : false;
    }

    public Book() {
    }

    // Funções públicas
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public LocalDate getReadingStartDate() {
        return readingStartDate;
    }

    public void setReadingStartDate(LocalDate readingStartDate) {
        this.readingStartDate = readingStartDate;
    }

    public LocalDate getReadingEndDate() {
        return readingEndDate;
    }

    public void setReadingEndDate(LocalDate readingEndDate) {
        this.readingEndDate = readingEndDate;
    }

    public Integer getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(Integer numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public String getPublicationCountry() {
        return publicationCountry;
    }

    public void setPublicationCountry(String publicationCountry) {
        this.publicationCountry = publicationCountry;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public LocalDateTime getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDateTime entryDate) {
        this.entryDate = entryDate;
    }

}
