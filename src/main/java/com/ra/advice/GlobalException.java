package com.ra.advice;

import com.ra.model.dto.responseDto.DataResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalException {
    //khong tim thay tai nguyen
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<DataResponse>  handleNoSuchElementException(NoSuchElementException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(DataResponse.builder()
                        .message(ex.getMessage())
                        .status(HttpStatus.NOT_FOUND.value())
                .build());
    }
    //loi 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<DataResponse>  handleHttpServerErrorException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(DataResponse.builder()
                        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message(ex.getMessage())
                .build());
    }
@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<DataResponse>  handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
    List<String> error=ex.getBindingResult().getFieldErrors().stream().map(err->err.getDefaultMessage()).collect(Collectors.toList());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            DataResponse.builder()
                    .message("Bad Request")
                    .status(HttpStatus.BAD_REQUEST.value())
                    .data(error)
                    .build());
}
}
