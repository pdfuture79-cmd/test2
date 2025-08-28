package kr.or.kdissw.admin.mapper;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
 

 

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
 
 

/**
 * 사용자 정보 MyBatis Mapper 인터페이스
 */
@Mapper  
public interface UserMapper {
     
    /**
     * 전체 사용자 수 조회
     * @return 사용자 수
     */
    int selectUserCount();
}