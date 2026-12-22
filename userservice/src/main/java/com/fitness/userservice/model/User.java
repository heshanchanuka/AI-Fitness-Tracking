package com.fitness.userservice.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.servlet.handler.UserRoleAuthorizationInterceptor;

import java.time.LocalDateTime;

@Entity
@Table(name= "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
private String id;
    @Column(unique=true, nullable=false)
private String email;

    private String KeycloakId;
    @Column(nullable=false)
private String password;
private String firstnName;
private String lastName;
@Enumerated(EnumType.STRING)
private UserRole role = UserRole.USER;
@CreationTimestamp
private LocalDateTime createdAt;
@UpdateTimestamp
private LocalDateTime updatedAt;

}
