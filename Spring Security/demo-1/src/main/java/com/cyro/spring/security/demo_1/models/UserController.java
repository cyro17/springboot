package com.cyro.spring.security.demo_1.models;

import com.cyro.spring.security.demo_1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class UserController {

  @Autowired
  private UserService userService;

  @GetMapping("/health")
  public ResponseEntity<String> healthcheck(){
    return ResponseEntity.ok("OK");
  }

  @PostMapping("/add-user")
  public ResponseEntity<String> addUser(
      @RequestParam String username,
      @RequestParam String password){
    User user = userService.saveNewUser(username, password);
    if(user == null){
      return ResponseEntity.badRequest().build();
    }
    return ResponseEntity.ok("OK");

  }

  @PostMapping("/addUser")
  public ResponseEntity<String> addUser(
      @RequestBody UserDto userDto){
    User user = userService.saveNewUser_(userDto);
    if(user == null){
      return ResponseEntity.badRequest().build();
    }
    return ResponseEntity.ok("OK");
  }






}
