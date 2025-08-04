package com.springrest.rest.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Entity
@Table(name = "RestDB")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RestDB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Name Must not be blank")
    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "age",nullable = false)
    private String age ;

    @Column(name = "college",nullable = false,length = 25)
    private String college ;

    @Column(name = "city",nullable = false)
    private String city;

    @JsonIgnore
    @Column(name = "Password",nullable = false)
    private String password;

}
