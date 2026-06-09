package com.um.shop.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.um.shop.vo.BoardFileVO;


@Mapper
public interface BoardFileMapper {
    void insertFile(BoardFileVO fileVO);
    List<BoardFileVO> findByBoardId(Long boardId);
    void deleteByBoardId(Long boardId);
}
