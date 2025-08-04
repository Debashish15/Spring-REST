package com.springrest.rest.Controller;

import com.springrest.rest.Entities.RestDB;
import com.springrest.rest.Repositories.RestRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@org.springframework.web.bind.annotation.RestController
@AllArgsConstructor
@RequestMapping("/DB")
public class RestController {

    private RestRepository repository;

    @GetMapping("/All")
    public List<RestDB> getAllDetails() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public RestDB getDetails(@PathVariable long id) {
        return repository.findById(id).orElse(null);
    }
}
