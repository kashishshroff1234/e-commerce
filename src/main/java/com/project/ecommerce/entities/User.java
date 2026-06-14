package com.project.ecommerce.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "user")
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;
    private String email;
    private Long phoneNumber;
    private String password;

    @ManyToOne
    private Role role;

    @OneToMany
    private List<Order> orderList;

    @OneToOne
    private Cart cart;
}
