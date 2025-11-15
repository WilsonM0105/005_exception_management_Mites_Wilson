package com.example.minimarketplus.product

import org.springframework.stereotype.Service

@Service
class ProductService(
    private val productRepository: ProductRepository
) {

    fun createProduct(product: Product): Product {
        if (product.stock >= 10) {
            throw StockOutOfRangeException("Stock must be less than 10")
        }

        if (productRepository.existsByName(product.name)) {
            throw ProductAlreadyExistsException("Product with name '${product.name}' already exists")
        }

        return productRepository.save(product)
    }

    fun getProductById(id: Long): Product {
        return productRepository.findById(id)
            .orElseThrow { ProductNotFoundException("Product with id $id not found") }
    }
}
