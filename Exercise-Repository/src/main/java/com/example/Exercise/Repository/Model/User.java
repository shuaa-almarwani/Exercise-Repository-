package com.example.Exercise.Repository.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name should not be empty")
    @Size(min = 5, message = "name have to be more than 4 characters")
    @Column(columnDefinition = "varchar(25) not null")
    private String name;

    @NotEmpty(message = "username should not be empty")
    @Size(min = 5, message = "username have to be more than 4 characters")
    @Column(columnDefinition = "varchar(15) not null unique")
    private String username;
    @NotEmpty(message = "password should not be empty")
    @Size(min = 5, message = "password have to be more than 4 characters")
    @Column(columnDefinition = "varchar(15) not null")
    private String password;
    @Email(message = "email must be valid email")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @NotEmpty(message = "role must not be empty")
    @Pattern(regexp = "(?i)^(Admin|User)$", message = "Role must be Admin or User only")
    @Column(columnDefinition = "varchar(15) not null check (role in ('Admin', 'User'))")
    private String role;
    @Positive(message = "age must be valid ")
    @NotNull(message = "age should not be null")
    @Column(columnDefinition = "int not null")
    private Integer age;


}
