package ru.netology.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.entity.PersonProfile;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonProfile> {

    @Query("SELECT p FROM Person p WHERE lower(p.cityOfLiving) = lower(:city)")
    List<Person> findByCityOfLiving(@Param("city") String city);

    List<Person> findByPersonId_AgeLessThanOrderByPersonId_Age(int ageIsLessThan);

    List<Person> findByPersonId_Age(int age);

    Optional<Person> findFirst1ByPersonId_NameAndPersonId_Surname(String name, String surname);

}

