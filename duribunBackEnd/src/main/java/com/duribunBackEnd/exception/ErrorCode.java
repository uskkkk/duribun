package com.duribunBackEnd.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum ErrorCode implements ErrorCodeIfs{
    /*
    * 전역 에러 코드
    * */
    OK(HttpStatus.OK,"200","성공입니다."),
    BAD_REQUEST(HttpStatus.BAD_REQUEST,"400","잘못된 요청입니다."),
    SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR,"500","서버에서 오류가 발생하였습니다..");

    private final HttpStatus status;
    private final String code;
    private final String message;

    @Override
    public HttpStatus getHttpStatusCode() {
        return this.status;
    }

    @Override
    public String getErrorCode() {
        return this.code;
    }

    @Override
    public String getErrorMessage() {
        return this.message;
    }
}
