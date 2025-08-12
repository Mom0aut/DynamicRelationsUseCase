package com.example.demo.entity;

import at.drm.annotation.Relation;
import at.drm.model.RelationIdentity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Relation(sourceClass = Person.class)
@Entity
@Data
public class Person implements RelationIdentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Override
    public String getType() {
        return "PersonType";
    }

    public Long getId() {
        return id;
    }
}
