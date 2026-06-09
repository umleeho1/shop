package com.um.shop.mapper;

import com.um.shop.vo.BoardVO;
import com.um.shop.vo.PageVO;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
//데이터베이스 작업을 하는게 역할
@Mapper
public interface BoardMapper {

    public void insertBoard(BoardVO boardVO);
    //selectBoardList이름만 보면 보드에 검색해서 리스트로 가져 오겠다.
    List<BoardVO> selectBoardList(PageVO pageVO);
    //삭제요청 - id를조건으로 삭제하겠다
    void deleteById(Long id);
    //id로 튜플하나 가져오기
    BoardVO getBoardById(Long id);

    void updateById(BoardVO boardVO);
    int getBoardCount();

}
