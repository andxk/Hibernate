package ru.netology.hibernate.service;

import lombok.AllArgsConstructor;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class Service {
    private PersonRepository repository;

    public List<Person> getPersonByCity(String city) {
        return repository.findByCityOfLiving(city);
    }

    public List<Person> getPersonByAgeLessThan(int age) {
        return repository.findByPersonId_AgeLessThanOrderByPersonId_Age(age);
    }

    public List<Person> getPersonByAge(int age) {
        return repository.findByPersonId_Age(age);
    }

    public Optional<Person> getPersonByNameAndSurname(String name, String surname) {
        return repository.findFirst1ByPersonId_NameAndPersonId_Surname(name, surname);
    }

}
