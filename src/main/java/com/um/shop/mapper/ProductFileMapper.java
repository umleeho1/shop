package com.um.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.um.shop.vo.ProductFileVO;

@Mapper
public interface ProductFileMapper {
    void insertFile(ProductFileVO fileVO);
    List<ProductFileVO> findByProductId(Long productId);
    void deleteByProductId(Long productId);
}
