package com.cyro.spring.security.demo_1.service;

import com.cyro.spring.security.demo_1.config.JwtUtil;
import com.cyro.spring.security.demo_1.config.UserDetailsServiceImpl;
import com.cyro.spring.security.demo_1.dto.LoginRequestDTO;
import com.cyro.spring.security.demo_1.dto.LoginResponseDTO;
import com.cyro.spring.security.demo_1.dto.SignupRequestDTO;
import com.cyro.spring.security.demo_1.dto.SignupResponseDTO;
import com.cyro.spring.security.demo_1.models.User;
import com.cyro.spring.security.demo_1.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.Authentication;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;
  private final PasswordEncoder passwordEncoder;
  private final UserRepo userRepo;
  private final UserDetailsServiceImpl userDetailsService;

  public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {

    try{
      Authentication authentication = authenticationManager.authenticate(
          new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
      );

      SecurityContextHolder.getContext().setAuthentication(authentication);
      com.cyro.spring.security.demo_1.models.User user  = (User) authentication.getPrincipal();

      log.info(user.toString());

      String token = jwtUtil.generateToken(user);
      return  new LoginResponseDTO(token, user.getId());
    } catch (AuthenticationException e) {
      throw new AuthorizationDeniedException("Invalid username or password");
    }


  }

  public SignupResponseDTO signup(SignupRequestDTO signupRequestDto) {
    User user = User.builder().username(signupRequestDto.getUsername())
        .password(passwordEncoder.encode(signupRequestDto.getPassword()))
        .roles(List.of("USER"))
        .build();
    User savedUser = userRepo.save(user);

    return SignupResponseDTO.builder()
        .username(savedUser.getUsername())
        .id(savedUser.getId())
        .build();
  }
}
