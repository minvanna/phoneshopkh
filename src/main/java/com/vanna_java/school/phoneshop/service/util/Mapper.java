package com.vanna_java.school.phoneshop.service.util;

import com.vanna_java.school.phoneshop.dto.BrandDTO;
import com.vanna_java.school.phoneshop.entity.Brand;

import lombok.Data;

@Data
public class Mapper {
    public static Brand toEntity(BrandDTO dto) {
        Brand brand = new Brand();
        brand.setId(dto.getId());
        brand.setName(dto.getName());
        return brand;
    }
}
