package com.ecom.product_service.mapper;

import com.ecom.product_service.dto.ProductResponseDto;
import com.ecom.product_service.entity.Product;

public class ProductMapping {

    public static ProductResponseDto toProductResponseDto(Product product){
        ProductResponseDto responseDto=new ProductResponseDto();
        responseDto.setProductId(product.getProductId());
        responseDto.setName(product.getName());
        responseDto.setDescription(product.getDescription());
        responseDto.setPrice(product.getPrice());
        responseDto.setStockQuantity(product.getStockQuantity());
        responseDto.setInStock(product.getInStock());
        responseDto.setCategoryName(product.getCategory().getName());
        return responseDto;
    }

    public static Product toProductEntity(ProductResponseDto responseDto){
        Product product=new Product();
        product.setProductId(responseDto.getProductId());
        product.setName(responseDto.getName());
        product.setDescription(responseDto.getDescription());
        product.setPrice(responseDto.getPrice());
        product.setStockQuantity(responseDto.getStockQuantity());
        product.setInStock(responseDto.getInStock());
        // Note: Category mapping should be handled separately
        return product;
    }

}
