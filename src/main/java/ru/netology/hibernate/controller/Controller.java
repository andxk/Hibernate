package ru.netology.hibernate.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.service.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
public class Controller {
    private Service service;

    @GetMapping("/person/by-city")
    public List<Person> getPersonByCity(@RequestParam("city") String city) {
        return service.getPersonByCity(city);
    }


    @GetMapping("/person/by-age")
    public List<Person> findAllByPersonId_AgeLessThanOrderByPersonId(@RequestParam("age") int age) {
        return service.getPersonByAgeLessThan(age);
    }


    @GetMapping("/person/by-name")
    public Optional<Person> findPersonByPersonId_NameAndPersonId_Surname(@RequestParam("name") String name,
                                                                         @RequestParam("surname") String surname) {
        return service.getPersonByNameAndSurname(name, surname);
    }
}
