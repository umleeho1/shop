package com.um.shop.service;

import java.io.File;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.um.shop.mapper.ProductFileMapper;
import com.um.shop.mapper.ProductMapper;
import com.um.shop.utils.FileUploadUtil;
import com.um.shop.vo.ProductFileVO;
import com.um.shop.vo.ProductSearchVO;
import com.um.shop.vo.ProductVO;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final ProductFileMapper productFileMapper;

    @Override
    public void insertProduct(ProductVO productVO, MultipartFile[] files) {
        productMapper.insertProduct(productVO);
        Long productId = productVO.getId();
        String uploadPath = "C:/upload/";
        List<ProductFileVO> fileList = FileUploadUtil.saveProductFiles(files, uploadPath);
        for (ProductFileVO fileVO : fileList) {
            fileVO.setProductId(productId);
            productFileMapper.insertFile(fileVO);
        }
    }

    @Override
    public List<ProductVO> getProductList(ProductSearchVO searchVO) {
        searchVO.setTotalCount(productMapper.countProductList(searchVO));
        searchVO.paginate();
        return productMapper.searchProductList(searchVO);
    }

    @Override
    public ProductVO getProduct(Long id) {
        ProductVO productVO = productMapper.getProductById(id);
        List<ProductFileVO> flist = productFileMapper.findByProductId(id);
        productVO.setFlist(flist);
        return productVO;
    }

    @Override
    public void updateProduct(ProductVO productVO) {
        productMapper.updateProduct(productVO);
    }

    @Override
    public void deleteProduct(Long id) {
        List<ProductFileVO> flist = productFileMapper.findByProductId(id);

        productMapper.deleteProduct(id);

        productFileMapper.deleteByProductId(id);

        for (ProductFileVO fileVO : flist) {
            File file = new File(fileVO.getFilePath(), fileVO.getSavedName());
            if (file.exists()) {
                file.delete();
            }
        }
    }
}
