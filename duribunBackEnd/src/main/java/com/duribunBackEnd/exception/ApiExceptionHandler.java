package com.duribunBackEnd.exception;

import com.duribunBackEnd.common.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
@Order(value = Integer.MIN_VALUE)
public class ApiExceptionHandler {

    @ExceptionHandler(value = ApiException.class)
    public ResponseEntity<Api<Object>> handleApiException(ApiException ex) {
        log.error("ApiException: code={}, message={}",
                ex.getErrorCodeIfs().getErrorCode(),
                ex.getErrorMessage());

        return ResponseEntity
                .status(ex.getErrorCodeIfs().getHttpStatusCode())
                .body(Api.error(ex.getErrorCodeIfs(), ex.getErrorMessage()));
    }

    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<Api<Object>> handleException(Exception ex) {
        log.error("Unhandled Exception: ", ex);

        return ResponseEntity
                .status(ErrorCode.SERVER_ERROR.getHttpStatusCode())
                .body(Api.error(ErrorCode.SERVER_ERROR));
    }
}
