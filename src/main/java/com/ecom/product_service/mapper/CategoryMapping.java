package com.ecom.product_service.mapper;

import com.ecom.product_service.dto.CategoryRequestDto;
import com.ecom.product_service.dto.CategoryResponseDto;
import com.ecom.product_service.entity.Category;

public class CategoryMapping {

    public static CategoryResponseDto toCategoryResponseDto(Category category){
        CategoryResponseDto responseDto=new CategoryResponseDto();
        responseDto.setCategoryId(category.getCategoryId());
        responseDto.setName(category.getName());
        responseDto.setDescription(category.getDescription());
        return responseDto;
    }

    public static Category toCategoryEntity(CategoryResponseDto responseDto){
        Category category=new Category();
        category.setCategoryId(responseDto.getCategoryId());
        category.setName(responseDto.getName());
        category.setDescription(responseDto.getDescription());

        return category;
    }
}
