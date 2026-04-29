package com.duribunBackEnd.common;

import com.duribunBackEnd.exception.ErrorCode;
import com.duribunBackEnd.exception.ErrorCodeIfs;

public record Api<T>(String code, String message, T data) {

    public static <T> Api<T> ok(T data) {
        return new Api<>(
                ErrorCode.OK.getErrorCode(),
                ErrorCode.OK.getErrorMessage(),
                data
        );
    }

    public static Api<Object> error(ErrorCodeIfs errorCode) {
        return new Api<>(
                errorCode.getErrorCode(),
                errorCode.getErrorMessage(),
                null
        );
    }

    public static Api<Object> error(ErrorCodeIfs errorCode, String customMessage) {
        return new Api<>(
                errorCode.getErrorCode(),
                customMessage,
                null
        );
    }
}
