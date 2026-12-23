package com.oms.user_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity

@Table(name ="users",
uniqueConstraints = {@UniqueConstraint(
        name = "uk_users_email",
        columnNames = "email"
)})

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private String phone;


}
