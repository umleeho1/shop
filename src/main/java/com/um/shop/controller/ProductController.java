package com.um.shop.controller;

import com.um.shop.service.ProductService;
import com.um.shop.vo.ProductSearchVO;
import com.um.shop.vo.ProductVO;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    // 상품 목록 -검색 +정렬
    @GetMapping("/products")
    public String getProductList(@ModelAttribute ProductSearchVO searchVO, Model model) {
        List<ProductVO> products = productService.getProductList(searchVO);
        model.addAttribute("products", products);
        model.addAttribute("searchVO", searchVO);
        return "products/list";
    }

    // 상품 등록 폼
    @GetMapping("/products/new")
    public String getProductForm(Model model) {
        model.addAttribute("product", new ProductVO());
        return "products/form";
    }

    // 상품 등록 처리
    @PostMapping("/products/new")
    public String insertProduct(
            @ModelAttribute ProductVO productVO,
            @RequestParam("files") MultipartFile[] files) {
        productService.insertProduct(productVO, files);
        return "redirect:/products";
    }

    // 상품 상세
    @GetMapping("/products/{id}")
    public String getProductDetail(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", productService.getProduct(id));
        return "products/detail";
    }

    // 상품 수정 폼
    @GetMapping("/products/edit/{id}")
    public String getProductEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("product", productService.getProduct(id));
        return "products/form";
    }

    // 상품 수정 처리
    @PostMapping("/products/update")
    public String updateProduct(@ModelAttribute ProductVO productVO) {
        productService.updateProduct(productVO);
        return "redirect:/products/" + productVO.getId();
    }

    // 상품 삭제
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}
