package com.cyro.demo.repo;

import com.cyro.demo.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

  Optional<User> findById(Long id);

  void deleteById(Long userId);

  List<User> findByCountry(String country);

  Optional<User> findByEmail(String email);

  List<User> findByNameContaining(String keyword);


  List<User> findByName(String name);

  @Query("select u from User u where u.email = :email and :id = id")
  List<User> getUserByEmail(String email, Long id);

  @Query("select u from User u where u.country = :country")
  List<User> getUsersByCountry(String country);

}
