package com.um.shop.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString
public class ProductVO {

    private Long id;
    private String name;
    private int price;
    private int count;
    private String description;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
    private boolean deleted;
    private List<ProductFileVO> flist;
}
