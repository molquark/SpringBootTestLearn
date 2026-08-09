package com.molquark.springboottestlearn.exception;

import com.molquark.springboottestlearn.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("unhandled exception caught by GlobalExceptionHandler", e);
        return Result.error(Result.CODE_ERROR, e.getMessage());
    }
}
