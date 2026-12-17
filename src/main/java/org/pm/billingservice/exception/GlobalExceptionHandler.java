package org.pm.billingservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.pm.billingservice.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationException(MethodArgumentNotValidException ex){

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error-> errors.put(error.getField(), error.getDefaultMessage()));

        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setTimestamp(LocalDateTime.now());
        errorResponseDto.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponseDto.setError("Validation Failed");
        errorResponseDto.setValidationErrors(errors);

        return new ResponseEntity<>(errorResponseDto, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(BillNotFountException.class)
    public ResponseEntity<ErrorResponseDto> handleBillNotFoundException(BillNotFountException ex){

        String msg = ex.getMessage();
        log.info("Bill not found: {}", msg);
        ErrorResponseDto errorResponse = validationError(msg);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConsultationNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleConsultationNotFoundException(ConsultationNotFoundException ex){


        String msg = ex.getMessage();
        ErrorResponseDto errorResponse = validationError(msg);
        log.info("Consultation not found: {}", msg);
        /*Map<String, String> errors = new HashMap<>();
        errors.put("message", ex.getMessage());
        return ResponseEntity.ok().body(errors);*/

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);

    }

    private ErrorResponseDto validationError(String exMsg){

        Map<String, String> errors = new HashMap<>();
        errors.put("message", exMsg);

        ErrorResponseDto errorResponseDto = new ErrorResponseDto();
        errorResponseDto.setTimestamp(LocalDateTime.now());
        errorResponseDto.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponseDto.setError("Validation Failed");
        errorResponseDto.setValidationErrors(errors);

        return errorResponseDto;

    }
}
