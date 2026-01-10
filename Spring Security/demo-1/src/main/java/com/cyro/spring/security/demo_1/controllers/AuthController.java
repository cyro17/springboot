package com.cyro.spring.security.demo_1.controllers;


import com.cyro.spring.security.demo_1.dto.LoginRequestDTO;
import com.cyro.spring.security.demo_1.dto.LoginResponseDTO;
import com.cyro.spring.security.demo_1.dto.SignupRequestDTO;
import com.cyro.spring.security.demo_1.dto.SignupResponseDTO;
import com.cyro.spring.security.demo_1.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthService authService;

  @GetMapping("/health")
  public ResponseEntity<String> health() {
    return ResponseEntity.ok("OK");
  }

  @PostMapping("/login")
  public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
    return ResponseEntity.ok(authService.login(loginRequestDTO));
  }

  @PostMapping("/signup")
  public ResponseEntity<SignupResponseDTO> signup(@RequestBody SignupRequestDTO signupRequestDto) {
    return ResponseEntity.ok(authService.signup(signupRequestDto));
  }
}
