package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.advice;


import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
@Data

public class ApiError {
    public LocalDateTime localDateTime;

    public HttpStatus httpStatus;

    public String error;

    public ApiError(){
        this.localDateTime = LocalDateTime.now();
    }

    public ApiError(HttpStatus status, String error){
        this();
        this.error = error;
        this.httpStatus = status;
    }



}
