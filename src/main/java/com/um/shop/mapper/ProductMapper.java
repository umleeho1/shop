package com.um.shop.mapper;

import com.um.shop.vo.ProductSearchVO;
import com.um.shop.vo.ProductVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductMapper {

    void insertProduct(ProductVO productVO);
    List<ProductVO> searchProductList(ProductSearchVO searchVO);
    int countProductList(ProductSearchVO searchVO);
    ProductVO getProductById(Long id);
    void updateProduct(ProductVO productVO);
    void deleteProduct(Long id);
}
