package com.example.demo;

import com.example.demo.service.PersonService;
import io.zonky.test.db.AutoConfigureEmbeddedDatabase;
import io.zonky.test.db.AutoConfigureEmbeddedDatabase.DatabaseProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureEmbeddedDatabase(provider = DatabaseProvider.ZONKY)
class DemoApplicationTests {

    @Autowired
    private PersonService personService;

    @Test
    void createRelation() {
        Object relation = personService.createRelation();
        System.out.println(relation);
    }

}
