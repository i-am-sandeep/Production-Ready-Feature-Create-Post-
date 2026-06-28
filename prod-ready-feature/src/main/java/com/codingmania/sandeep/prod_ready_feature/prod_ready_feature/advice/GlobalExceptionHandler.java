package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.advice;


import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.exception.ResourcceNotFoundException;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Data
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourcceNotFoundException.class)

    public ResponseEntity<ApiError> handleResourceNotFoundExcpetion(ResourcceNotFoundException exception){
        ApiError apiError = new ApiError(HttpStatus.NOT_FOUND, exception.getMessage());
        return new ResponseEntity<ApiError>(apiError,HttpStatus.NOT_FOUND);
    }

}
