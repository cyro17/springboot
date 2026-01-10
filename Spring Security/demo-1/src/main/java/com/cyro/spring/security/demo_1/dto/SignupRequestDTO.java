package com.cyro.spring.security.demo_1.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class SignupRequestDTO {
  private String username;
  private String password;
}
