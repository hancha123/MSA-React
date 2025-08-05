package com.moneyverse.user.controller;

import java.util.List;

import com.example.common.dto.UserDto;

import com.moneyverse.user.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

  @GetMapping
  public List<UserDto> getUsers() {
    return List.of(
      new UserDto(1L, "<<< Alice Kensington >>>", "alice@example.com"),
      new UserDto(2L, "+++ Bob +++", "bob@example.com")
    );
  }
  
  @GetMapping("/sub1")
  public List<UserDto> getUsersSub1() {
    return List.of(
      new UserDto(1L, "<<< Pekete >>>", "pekete@example.com"),
      new UserDto(2L, "+++ Sharga +++", "sharga@example.com")
    );
  }  
  

  @Autowired
  private UserService userService;
  
  @GetMapping("/list")
  public List<UserDto> getUsersList() {
    return userService.selectUserList();
  }    
  
  @PostMapping
  public ResponseEntity<UserDto> createUser(@RequestBody UserDto user) {
      // 저장 로직
	  userService.createUser(user);
	  
      return ResponseEntity.ok(user);
  }

  @PutMapping("/{id}")
  public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto user) {
      // 수정 로직
      user.setId(id);
      userService.updateUser(user);
      
      return ResponseEntity.ok(user);
  }
  
}