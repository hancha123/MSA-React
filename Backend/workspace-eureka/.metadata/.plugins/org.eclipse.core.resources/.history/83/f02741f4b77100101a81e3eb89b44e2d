package com.moneyverse.user.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.common.dto.UserDto;

@Mapper				// pom.xml에 'org.mybatis.spring.boot' dependency 추가해야 함
public interface UserMapper {
	// 전체 사용자 조회
	List<UserDto> selectUserList();

	// ID로 사용자 조회
	List<UserDto> selectUserById(String id);
	
    // 사용자 생성
    int createUser(UserDto user);

    // 사용자 수정
    int updateUser(UserDto user);
}
