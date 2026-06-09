package com.um.shop.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PageVO {

    private int page = 1;
    private int size = 10;
    private int totalCount;
    private int offset;
    private int totalPages;
    private int startPage; 
    private int endPage;
    
    private boolean prev;
    private boolean next;

    public int getOffset() {
        offset = (page - 1) * size;
        return offset;
    }

    //페이지 계산 
    public void paginate() {
        //블록사이즈 5로 설정 
        int blockSize = 5;
        // (1+5)/2 = 3  중앙 기준으로 페이지블록 계산
        int pivot = (1 + blockSize) / 2; 

        // 전체 페이지 수 0이면 0, 아니면 전체 게시글 수 / 페이지당 게시글 수
        totalPages = (totalCount == 0) ? 0 : (int) Math.ceil((double) totalCount / size);

        //페이지블록 계산 토탈페이지가 0이면 startPage와 endPage는 1로 설정, 아니면 페이지블록 계산
        if (totalPages == 0) {
            startPage = 1;
            endPage   = 1;
        } else {
            //startPage는 현재 페이지가 피벗보다 작거나 같으면 1, 아니면 현재 페이지에서 피벗-1을 뺀 값
            startPage = (page <= pivot) ? 1 : page - (pivot - 1);
            //endPage는 startPage에서 blockSize-1을 더한 값
            endPage   = startPage + blockSize - 1;

            
            if (endPage > totalPages) {
                //endPage가 전체 페이지 수보다 크면 endPage는 전체 페이지 수로 설정
                endPage   = totalPages;
                //기본1, endPage가 5보다 작을 때는 startPage가 1이 되도록 설정
                startPage = Math.max(1, endPage - blockSize + 1);
            }
        }

        prev = startPage > 1;        
        next = endPage < totalPages; 
    }
}
