package com.example.tuwaiqexercise20.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Address {

    @Id
    private String id;

    @NotEmpty(message = "Area must be not empty")
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String area;

    @NotEmpty(message = "Street must be not empty")
    @Column(columnDefinition = "varchar(20)",nullable = false)
    private String street;

    @NotNull(message = "Building number must be not empty")
    @Positive(message = "Building number must be positive")
    @Column(nullable = false)
    private Integer buildingNumber;

    @OneToOne
    @MapsId                        // Address.id = Teacher.id (shared primary key)
    @JoinColumn(name = "teacher_id")
    @JsonIgnore                      // prevents infinite loop when serializing Teacher->Address->Teacher
    private Teacher teacher;

}
