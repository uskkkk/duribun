package com.duribunBackEnd.exception;

import lombok.Getter;

@Getter
public class ApiException extends RuntimeException{

    private final ErrorCodeIfs errorCodeIfs;
    private final String errorMessage;

    public ApiException(ErrorCodeIfs errorCodeIfs) {
        super(errorCodeIfs.getErrorMessage());
        this.errorCodeIfs = errorCodeIfs;
        this.errorMessage = errorCodeIfs.getErrorMessage();
    }
}
