package ru.netology.hibernate.service;

import lombok.AllArgsConstructor;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.repository.PersonRepository;

import java.util.List;

@AllArgsConstructor
@org.springframework.stereotype.Service
public class Service {
    private PersonRepository repository;

    public List<Person> getPersonByCity(String city) {
        return repository.getPersonByCity(city);
    }

}
