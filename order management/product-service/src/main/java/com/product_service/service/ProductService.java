package com.product_service.service;

import com.product_service.dto.ProductRequestDto;
import com.product_service.dto.ProductResponseDto;
import com.product_service.entity.Product;
import com.product_service.exception.DuplicateProductSkuException;
import com.product_service.exception.ProductNotFoundException;
import com.product_service.repositroy.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto request) {

        String sku = normaliseSku(request.sku());
        if (productRepository.existsBySku(sku)) {
            throw new DuplicateProductSkuException("Product with SKU " + sku + " already exists");
        }
        Product product = new Product();
        product.setName(request.name().trim());
        product.setSku(request.sku());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuantity(request.stockQuantity());
        Product saveProduct = productRepository.save(product);
        return mapToResponse(saveProduct);

    }

    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with " + id));

        return mapToResponse(product);
    }

    @Transactional
    public ProductResponseDto updateProduct(Long id, ProductRequestDto request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with " + id));


        String sku = normaliseSku(request.sku());
        if (productRepository.existsBySku(sku)) {
            throw new DuplicateProductSkuException("Product with SKU " + sku + " already exists");
        }
        product.setName(request.name().trim());
        product.setSku(request.sku());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuantity(request.stockQuantity());
        Product updatedProduct = productRepository.save(product);
        return mapToResponse(updatedProduct);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with " + id));
        productRepository.delete(product);
    }


    private String normaliseSku(String sku) {
        return sku.trim().toLowerCase(Locale.ROOT);
    }


    private ProductResponseDto mapToResponse(Product product){
        return  new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity()
        );
    }
}
