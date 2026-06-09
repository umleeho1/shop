package com.um.shop.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ProductSearchVO extends PageVO {

    private String keyword;
    private Integer minPrice;
    private Integer maxPrice;
    private String sort;

}
