package com.example.minimarketplus.error

import com.example.minimarketplus.product.ProductAlreadyExistsException
import com.example.minimarketplus.product.ProductNotFoundException
import com.example.minimarketplus.product.StockOutOfRangeException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(StockOutOfRangeException::class)
    fun handleStockOutOfRange(ex: StockOutOfRangeException): ResponseEntity<ErrorResponse> {
        val response = ErrorResponse(
            error = ex.message ?: "Stock out of range",
            status = HttpStatus.BAD_REQUEST.value()
        )
        return ResponseEntity(response, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(ProductAlreadyExistsException::class)
    fun handleProductAlreadyExists(ex: ProductAlreadyExistsException): ResponseEntity<ErrorResponse> {
        val response = ErrorResponse(
            error = ex.message ?: "Product already exists",
            status = HttpStatus.BAD_REQUEST.value()
        )
        return ResponseEntity(response, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(ProductNotFoundException::class)
    fun handleProductNotFound(ex: ProductNotFoundException): ResponseEntity<ErrorResponse> {
        val response = ErrorResponse(
            error = ex.message ?: "Product not found",
            status = HttpStatus.NOT_FOUND.value()
        )
        return ResponseEntity(response, HttpStatus.NOT_FOUND)
    }
}
