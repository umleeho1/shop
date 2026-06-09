package com.um.shop.mapper;

import com.um.shop.vo.BoardVO;
import com.um.shop.vo.PageVO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BoardMapperTest {

    @Autowired
    private BoardMapper boardMapper;

    @Test
    void insertBoard() {
        int beforeCount = boardMapper.getBoardCount();

        BoardVO board = BoardVO.builder()
                .writer("tester")
                .title("test title")
                .content("test content")
                .build();

        boardMapper.insertBoard(board);

        int afterCount = boardMapper.getBoardCount();
        // 삽입 후 게시글 수가 1 증가했는지 확인
        assertThat(afterCount).isEqualTo(beforeCount + 1);
    }

    @Test
    void selectBoardList() {
        PageVO pageVO = new PageVO(); // 기본값: page=1, size=10

        List<BoardVO> list = boardMapper.selectBoardList(pageVO);

        // null이 아니고, size 이하의 개수가 반환되는지 확인
        assertThat(list).isNotNull();
        assertThat(list.size()).isLessThanOrEqualTo(pageVO.getSize());

        // 각 게시글에 writer, title이 비어있지 않은지 확인
        list.forEach(b -> {
            assertThat(b.getWriter()).isNotBlank();
            assertThat(b.getTitle()).isNotBlank();
        });

        list.forEach(System.out::println);
    }

    @Test
    void getBoardCount() {
        int count = boardMapper.getBoardCount();

        // 음수가 나오면 안됨
        assertThat(count).isGreaterThanOrEqualTo(0);
        System.out.println("total count: " + count);
    }

    @Test
    void getBoardById() {
        // 먼저 insert해서 확실히 존재하는 데이터로 조회
        BoardVO inserted = BoardVO.builder()
                .writer("tester")
                .title("find me")
                .content("find content")
                .build();
        boardMapper.insertBoard(inserted);

        // 가장 최근 게시글 1개를 가져와서 id 추출
        PageVO pageVO = new PageVO();
        pageVO.setSize(1);
        List<BoardVO> list = boardMapper.selectBoardList(pageVO);
        assertThat(list).isNotEmpty();

        Long targetId = list.get(0).getId();
        BoardVO found = boardMapper.getBoardById(targetId);

        // 조회된 데이터가 null이 아니고, id가 일치하는지 확인
        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(targetId);
        assertThat(found.getWriter()).isNotBlank();
        assertThat(found.getTitle()).isNotBlank();
        System.out.println("found: " + found);
    }

    @Test
    void updateById() {
        // 먼저 insert
        BoardVO inserted = BoardVO.builder()
                .writer("original writer")
                .title("original title")
                .content("original content")
                .build();
        boardMapper.insertBoard(inserted);

        // 방금 넣은 게시글 id 가져오기
        PageVO pageVO = new PageVO();
        pageVO.setSize(1);
        Long targetId = boardMapper.selectBoardList(pageVO).get(0).getId();

        // update
        BoardVO updated = BoardVO.builder()
                .id(targetId)
                .writer("updated writer")
                .title("updated title")
                .content("updated content")
                .build();
        boardMapper.updateById(updated);

        // 다시 조회해서 실제로 값이 바뀌었는지 확인
        BoardVO result = boardMapper.getBoardById(targetId);
        assertThat(result.getTitle()).isEqualTo("updated title");
        assertThat(result.getContent()).isEqualTo("updated content");
        assertThat(result.getWriter()).isEqualTo("updated writer");
        System.out.println("updated result: " + result);
    }

    @Test
    void deleteById() {
        // 먼저 insert
        BoardVO inserted = BoardVO.builder()
                .writer("to be deleted")
                .title("delete me")
                .content("delete content")
                .build();
        boardMapper.insertBoard(inserted);

        int beforeCount = boardMapper.getBoardCount();

        // 방금 넣은 게시글 id 가져오기
        PageVO pageVO = new PageVO();
        pageVO.setSize(1);
        Long targetId = boardMapper.selectBoardList(pageVO).get(0).getId();

        boardMapper.deleteById(targetId);

        int afterCount = boardMapper.getBoardCount();
        // 삭제 후 게시글 수가 1 감소했는지 확인
        assertThat(afterCount).isEqualTo(beforeCount - 1);

        // 삭제된 id로 조회하면 null이어야 함
        BoardVO deleted = boardMapper.getBoardById(targetId);
        assertThat(deleted).isNull();
    }
}