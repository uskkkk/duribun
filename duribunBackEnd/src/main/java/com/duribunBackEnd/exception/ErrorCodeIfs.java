package com.duribunBackEnd.exception;

import org.springframework.http.HttpStatus;

public interface ErrorCodeIfs {

    HttpStatus getHttpStatusCode(); // Http 응답 코드

    String getErrorCode(); // 상태 코드

    String getErrorMessage(); // 메세지
}
