package com.springrest.rest.Repositories;

import com.springrest.rest.Entities.RestDB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface RestRepository  extends JpaRepository<RestDB, Long> {

    RestDB findAllById(Long id);
}
