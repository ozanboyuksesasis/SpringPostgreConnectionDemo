package com.example.aisiz.exception;

import com.example.aisiz.dto.ErrorResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 1. Durum: Sizin kod içinde manuel fırlattığınız çakışma hataları
	@ExceptionHandler(ResourceConflictException.class)
	public ResponseEntity<ErrorResponse> handleResourceConflict(ResourceConflictException ex) {
		ErrorResponse error = new ErrorResponse(
				HttpStatus.CONFLICT.value(), // 409
				"Conflict",
				ex.getMessage(),
				LocalDateTime.now()
		);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}

	// 2. Durum: Veri tabanı seviyesindeki UNIQUE kısıtlaması ihlalleri (SQL Hataları)
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
		ErrorResponse error = new ErrorResponse(
				HttpStatus.CONFLICT.value(), // 409
				"Database Conflict",
				"Bu kayıt veri tabanında zaten mevcut veya kısıtlamaları ihlal ediyor.",
				LocalDateTime.now()
		);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}

	//genel tüm hatalar için
	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ErrorResponse> handleResourceConflict(BusinessException ex) {
		ErrorResponse error = new ErrorResponse(
				HttpStatus.INTERNAL_SERVER_ERROR.value(), // 500
				"BusinessException",
				ex.getMessage(),
				LocalDateTime.now()
		);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}

