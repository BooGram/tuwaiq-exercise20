package com.example.tuwaiqexercise20.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Teacher {

    @Id
    private  Integer id;

    @NotEmpty(message = "name must be not empty")
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String name;

    @NotNull(message = "age must be not null")
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private Integer age;

    @Email(message = "email must be has @")
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String email;

    @NotNull(message = "salary must not null")
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private double salary;

    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL)  // one teacher -> one address
    private Address address;
}
