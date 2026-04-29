package com.duribunBackEnd.controller;

import com.duribunBackEnd.common.Api;
import com.duribunBackEnd.exception.ApiException;
import com.duribunBackEnd.exception.ErrorCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public ResponseEntity<Api<String>> hello() {
        return ResponseEntity.ok(Api.ok("Hello"));
    }

    @GetMapping("/error400")
    public ResponseEntity<Api<Object>> throwCustom() {
        throw new ApiException(ErrorCode.BAD_REQUEST);
    }
}
