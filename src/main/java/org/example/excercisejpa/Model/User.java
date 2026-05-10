package org.example.excercisejpa.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
//
//            * username (must not be empty, have to be more than 5 length long).
    @NotEmpty(message = "Name can not be empty")
    @Size(min=6,message="Name should be more than 5")
    @Column(columnDefinition = "varchar(50) not null ")
    private String name;
//
//            * password (must not be empty, have to be more than 6 length long, must have
//characters and digits).
    @NotEmpty(message = "Password can not be empty")
    @Size(min = 6, message = "Password should be more than 6")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).+$")
    @Column(columnDefinition = "varchar(255) not null ")
    private String password;
//
//            * email (must not be empty, must be valid email).
    @NotEmpty(message = "Email can not be empty")
    @Email
    @Column(columnDefinition = "varchar(50) not null ")
    private String email;
//
//            * role (must not be empty, have to be in ( “Admin”,”Customer”)).
    @NotEmpty(message = "Role can not be empty")
    @Pattern(regexp = "(?i)^(Admin|Customer)$")
    @Column(columnDefinition = "varchar(20) not null check(role='Admin' OR role='Customer')")
    private String role;
    @NotNull(message = "Balance can not be empty")
    @PositiveOrZero(message = "Balance must be positive")
    @Column(columnDefinition = "int not null check(balance>=0)")
    private Integer balance;


}
