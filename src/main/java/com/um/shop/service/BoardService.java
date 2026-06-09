package com.um.shop.service;

import com.um.shop.vo.BoardVO;
import com.um.shop.vo.PageVO;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface BoardService {
    void insertBoard(BoardVO boardVO, MultipartFile[] files);
    List<BoardVO> getBoardList(PageVO pageVO);

    //삭제에 대한 서비스를 정의
    void deleteBoard(Long id);
    //글자세히 보기 서비스
    BoardVO detailBoard(Long id);
    void updateBoard(BoardVO boardVO);
    int getBoardCount();
}
