package com.um.shop.utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import com.um.shop.vo.BoardFileVO;
import com.um.shop.vo.ProductFileVO;

public class FileUploadUtil {

        public static List<ProductFileVO> saveProductFiles(
                        MultipartFile[] files,
                        String uploadPath) {

                List<ProductFileVO> fileList = new ArrayList<>();
                File folder = new File(uploadPath);
                if (!folder.exists()) {
                        folder.mkdirs();
                }
                for (MultipartFile file : files) {
                        if (file.isEmpty()) continue;
                        try {
                                String originalName = file.getOriginalFilename();
                                String uuid = UUID.randomUUID().toString();
                                String savedName = uuid + "_" + originalName;
                                File saveFile = new File(uploadPath + File.separator + savedName);
                                file.transferTo(saveFile);
                                ProductFileVO fileVO = new ProductFileVO();
                                fileVO.setOriginalName(originalName);
                                fileVO.setSavedName(savedName);
                                fileVO.setFilePath(uploadPath);
                                fileVO.setFileSize(file.getSize());
                                fileList.add(fileVO);
                        } catch (Exception e) {
                                e.printStackTrace();
                        }
                }
                return fileList;
        }

        // 파일 저장 메서드
        public static List<BoardFileVO> saveFiles(
                        MultipartFile[] files,
                        String uploadPath) {

                List<BoardFileVO> fileList = new ArrayList<>();

                // 업로드 폴더 생성
                File folder = new File(uploadPath);

                if (!folder.exists()) {
                        folder.mkdirs();
                }

                // 파일 저장
                for (MultipartFile file : files) {
                        // 빈 파일 제외
                        if (file.isEmpty()) {
                                continue;
                        }

                        try {
                                // 원본 파일명
                                String originalName = file.getOriginalFilename();
                                // UUID 생성, 파일명 중복 방지 위해 랜덤한 글자
                                String uuid = UUID.randomUUID().toString();
                                // 저장 파일명 중복될일이없음
                                String savedName = uuid + "_" + originalName;
                                // 저장 파일 객체
                                File saveFile = new File(uploadPath
                                                + File.separator
                                                + savedName);
                                // 실제 파일 저장
                                file.transferTo(saveFile);
                               // 파일 VO 생성 이유는 board_file 테이블에 저장하기 위해서
                               //메타정보를 생성해준다
                               //파일을 저장했으면 파일의 정보를 db에 저장해야한다.
                                BoardFileVO fileVO = new BoardFileVO();
                                fileVO.setOriginalName(originalName);
                                fileVO.setSavedName(savedName);
                                fileVO.setFilePath(uploadPath);
                                fileVO.setFileSize(file.getSize());

                                
                                // 리스트 추가
                                fileList.add(fileVO);

                        } catch (Exception e) {
                                e.printStackTrace();
                        }
                }
                return fileList;

        }

}
