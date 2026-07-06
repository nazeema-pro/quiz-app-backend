package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//Repository = the bridge between your Java code and the database.
//Your Service will call the Repository, Repository talks to MySQL, brings back the data, S
// seervice returns it to Controller, Controller sends it as JSON.

//Service says "give me all questions"
//Repository goes to MySQL, fetches them, brings them back
//Service returns them to Controller


@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

}