package ru.netology.hibernate.controller;

import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.service.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/person")
public class Controller {
    private Service service;

    @GetMapping("/by-city")
    @Secured({"ROLE_READ"}) // Olga
    public List<Person> getPersonByCity(@RequestParam("city") String city) {
        return service.getPersonByCity(city);
    }


    @GetMapping("/by-ageless")
    @RolesAllowed({"WRITE"}) //Andrey
    public List<Person> findAllByPersonId_AgeLessThanOrderByPersonId(@RequestParam("age") int age) {
        return service.getPersonByAgeLessThan(age);
    }


    @GetMapping("/by-age")
    @PreAuthorize("(hasAnyRole({'ROLE_WRITE', 'ROLE_DELETE'}))") // Andrey, Daria
    public List<Person> getPersonByAge(@RequestParam("age") int age) {
        return service.getPersonByAge(age);
    }


    @GetMapping("/by-name")
    @PostAuthorize("returnObject.get().personId.name == authentication.principal.username")
    public Optional<Person> findPersonByPersonId_NameAndPersonId_Surname(@RequestParam("name") String name,
                                                                         @RequestParam("surname") String surname) {
        return service.getPersonByNameAndSurname(name, surname);
    }
}
