package com.moneyverse.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.common.dto.UserDto;

import com.moneyverse.user.mapper.UserMapper;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserMapper userMapper;

	@Override
	public List<UserDto> selectUserList() {
		// TODO Auto-generated method stub
		return userMapper.selectUserList();
	}

	@Override
	public List<UserDto> selectUserById(String id) {
		// TODO Auto-generated method stub
		return userMapper.selectUserById(id);
	}

	@Override
	public int createUser(UserDto user) {
		// TODO Auto-generated method stub
		return userMapper.createUser(user);
	}

	@Override
	public int updateUser(UserDto user) {
		// TODO Auto-generated method stub
		return userMapper.updateUser(user);
	}


}
