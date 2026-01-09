package com.cyro.demo.models;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name = "courses")
@ToString(exclude = "users")
@EqualsAndHashCode(exclude = "users")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private int duration;

  @Builder.Default
  @ManyToMany(mappedBy = "courses")
  private Set<User> users = new HashSet<>();

}
