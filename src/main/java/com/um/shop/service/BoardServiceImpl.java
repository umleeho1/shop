package com.um.shop.service;

import java.io.File;

import com.um.shop.mapper.BoardFileMapper;
import com.um.shop.mapper.BoardMapper;
import com.um.shop.utils.FileUploadUtil;
import com.um.shop.vo.BoardFileVO;
import com.um.shop.vo.BoardVO;
import com.um.shop.vo.PageVO;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

//고객의 요청을 처리해 주는게 역할
//메서드 네이밍시.. 고객의 요청의 
@Service
@AllArgsConstructor //fianl로정의 된 변수에 주소를 주입
public class BoardServiceImpl implements BoardService {

    // @Autowired
    private final BoardMapper boardMapper;
    private final BoardFileMapper boardFileMapper;

    @Override
    public void insertBoard(BoardVO boardVO, MultipartFile[] files) {
        //게시글이 보더테이플에 저장되고
        //저장되기 전에는 id값이 없음, 저장된 후에는 id값이 생긴다
        System.out.println("전:"+boardVO.getId());
        boardMapper.insertBoard(boardVO);
        System.out.println("후:"+boardVO.getId());
        //이떄 방금 저장된 글 번호를 알 수 있다.
        //여기서 저장된 글 번호와 첨부파일 정보를 조합하여 board_file 테이블에
        //첨부파일이 어떤 글의 파일인지 정보를 저장하면 된다./
        //이전에 해야 할 일은 임시공간에 있는 파일을 로컬 지정된 위치에 저장
        Long boardId = boardVO.getId();
        String uploadPath = "C:/upload/";//파일저장위치
        List<BoardFileVO> fileList = FileUploadUtil.saveFiles(files, uploadPath);
        for (BoardFileVO fileVO : fileList) {
            fileVO.setBoardId(boardId);
            //데이터베이스에 저장
            boardFileMapper.insertFile(fileVO);
        }

    }

    @Override
    public List<BoardVO> getBoardList(PageVO pageVO) {
        //컨트롤러로 부터 리스트달라고 서비스요청을 받음
        //데이터베이스 책임이없다
        //mapper에게 다시요청
        //List<BoardVO> boardlist = boardMapper.selectBoardList();
        List<BoardVO> boardlist = boardMapper.selectBoardList(pageVO);
        
        return boardlist;
    }

    @Override
    public void deleteBoard(Long id) {

        List<BoardFileVO> flist = boardFileMapper.findByBoardId(id);

        // board 소프트 삭제 (deleted = 1)
        boardMapper.deleteById(id);

        boardFileMapper.deleteByBoardId(id);

        //실제 파일을 폴더에서 삭제
        for (BoardFileVO fileVO : flist) {
            File file = new File(fileVO.getFilePath(), fileVO.getSavedName());
            if (file.exists()) {
                file.delete();
            }
        }
    }

    @Override
    public BoardVO detailBoard(Long id) {
        BoardVO boardVO = boardMapper.getBoardById(id);
        //첨부파일도 가져와서 추가하자..
        List<BoardFileVO> flist = boardFileMapper.findByBoardId(id);
        boardVO.setFlist(flist);
        return boardVO; //리턴시에는 첨부파일 정보까지 포함..
    }

    @Override
    public void updateBoard(BoardVO boardVO) {
        boardMapper.updateById(boardVO);
    }

    @Override
    public int getBoardCount() {
        return boardMapper.getBoardCount();
    }

}
