package com.wait.killer.pb.offer.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PBResourceNotFoundCustomException extends RuntimeException {

    public PBResourceNotFoundCustomException(String message) {
        super(message);
    }
}
