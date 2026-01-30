package com.mateus.booklog.dto;

import java.time.LocalDate;

public record BookRequestDTO (
    String title,
    LocalDate publicationDate,
    LocalDate readingStartDate,
    LocalDate readingEndDate,
    Integer numberOfPages,
    String publicationCountry,
    String author,
    Double rating,
    Boolean isRead
) {}