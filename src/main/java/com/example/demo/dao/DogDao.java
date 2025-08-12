package com.example.demo.dao;

import com.example.demo.entity.Dog;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DogDao extends CrudRepository<Dog, Long> {

}
