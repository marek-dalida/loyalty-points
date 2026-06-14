package com.userrepository.exception;

public class NotFoundEntityException extends RuntimeException {
    public NotFoundEntityException(Long id) {
        super("Not found entity with given id : %d".formatted(id));
    }
}
