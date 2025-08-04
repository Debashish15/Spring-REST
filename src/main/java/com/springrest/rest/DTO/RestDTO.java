package com.springrest.rest.DTO;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;

public class RestDTO {

    private String name;

    private String age ;

    private String college ;

    private String city;

    private String password;
}
