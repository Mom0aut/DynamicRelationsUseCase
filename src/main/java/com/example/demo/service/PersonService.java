package com.example.demo.service;

import at.drm.service.RelationService;
import com.example.demo.dao.DogDao;
import com.example.demo.dao.PersonDao;
import com.example.demo.entity.Dog;
import com.example.demo.entity.Person;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final RelationService relationService;
    private final PersonDao personDao;
    private final DogDao dogDao;

    @Transactional
    public Object createRelation() {
        Person person = new Person();
        personDao.save(person);
        Dog dog = new Dog();
        dogDao.save(dog);
        return relationService.createRelation(person, dog);
    }

}
