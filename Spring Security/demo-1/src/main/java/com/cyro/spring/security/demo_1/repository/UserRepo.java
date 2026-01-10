package com.cyro.spring.security.demo_1.repository;

import com.cyro.spring.security.demo_1.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
  User findByUsername(String username);
}
