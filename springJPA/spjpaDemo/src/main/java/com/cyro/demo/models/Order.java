package com.cyro.demo.models;

import jakarta.persistence.*;
import lombok.*;

@Data
@Table(name = "orders")
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;
  private int qty;
  private double price;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "customer_id")
  private User customer;

}
