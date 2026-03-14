package com.ou.helloworld.lab1;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonController {

    public record Person(String name, int age) {
    }

    @GetMapping("/person/list")
    public List<Person> getPersonList() {
        return List.of(
            new Person("Nguyên", 19),
            new Person("Hiền", 20),
            new Person("Hửu", 21)
        );
    }
}