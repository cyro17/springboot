package com.cyro.spring.security.demo_1.service;

import com.cyro.spring.security.demo_1.models.User;
import com.cyro.spring.security.demo_1.models.UserDto;
import com.cyro.spring.security.demo_1.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

  @Autowired
  private UserRepo userRepo;

  @Autowired
  private BCryptPasswordEncoder passwordEncoder;

  public User saveNewUser(String username, String password) {
    User user = User.builder()
        .username(username)
        .password(passwordEncoder.encode(password))
        .roles(List.of("USER"))
        .build();

    return  userRepo.save(user);
  }


  public User saveNewUser_(UserDto userDto) {
    User user = User.builder()
        .username(userDto.getUsername())
        .password(passwordEncoder.encode(userDto.getPassword()))
        .roles(List.of("USER"))
        .build();
    return  userRepo.save(user);
  }
}
