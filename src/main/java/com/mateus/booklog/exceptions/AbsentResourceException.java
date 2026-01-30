package com.mateus.booklog.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class AbsentResourceException extends RuntimeException {
    public AbsentResourceException(String message) {
        super(message);
    }
}
