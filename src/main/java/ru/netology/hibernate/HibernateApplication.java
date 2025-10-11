package ru.netology.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.entity.PersonProfile;

import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

@SpringBootApplication
public class HibernateApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(HibernateApplication.class, args);
    }

    @PersistenceContext
    EntityManager entityManager;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        var random = new Random();

        var cities = List.of("MOSCOW", "KALUGA", "TAMBOV", "VRN");
        var names = List.of("Andrey", "Anton", "Vovan", "Petr", "Alexey");
        var surnames = List.of("Ivanov", "Petrow", "Sidorov", "Филипсон", "Abstract");

        for (int i = 0; i < 6; i++) {
            var person = Person.builder()
                    .personId(PersonProfile.builder()
                            .name(names.get(random.nextInt(names.size())))
                            .surname(surnames.get(random.nextInt(surnames.size())))
                            .age(random.nextInt(18, 65))
                            .build())
                    .cityOfLiving(cities.get(random.nextInt(cities.size())))
                    .phoneNumber("+7 900 " + String.valueOf(random.nextInt(100_00_00, 999_99_99))
                            .replaceFirst("(\\d{3})(\\d{2})(\\d+)", "$1-$2-$3"))
                    .build();
            entityManager.persist(person);
        }
    }
}
