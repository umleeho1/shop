package com.um.shop.service;

import com.um.shop.vo.ProductSearchVO;
import com.um.shop.vo.ProductVO;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ProductService {
    void insertProduct(ProductVO productVO, MultipartFile[] files);
    List<ProductVO> getProductList(ProductSearchVO searchVO);
    ProductVO getProduct(Long id);
    void updateProduct(ProductVO productVO);
    void deleteProduct(Long id);
}
