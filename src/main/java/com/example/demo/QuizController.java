package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//Tells Spring "this Java class handles web requests." Without it, Spring ignores your class
@RestController
public class QuizController {

    @Autowired
    QuizService quizService;
    //@Autowired = Spring creates the QuizService object for you and injects it into the controller. You don't write new QuizService() yourself. Spring manages it.
    //This is called Inversion of Control — instead of you controlling object creation, Spring

        //Tells Spring "when someone visits /questions in the browser, run this method." That's it.


    @GetMapping("/questions")
    public List<Question> getQuestions() {
        return quizService.getQuestions();
    }


    @PostMapping("/questions")
    public String addQuestion(@RequestBody Question question){
        quizService.addQuestion(question);
        return "question added sucesfully";
    }

    @GetMapping("/questions/{id}")
    public Question getQuestionById(@PathVariable int id) {
        return quizService.getQuestionById(id);
    }

    @DeleteMapping("/questions/{id}")
    public String deleteQuestion(@PathVariable int id){
        quizService.deleteQuestion(id);
        return "Question deleted succesfully";
    }

    @PutMapping("/questions/{id}")
    public String updateQuestion(@PathVariable int id, @RequestBody Question question){
        quizService.updateQuestion(id,question);
        return "Updated the question";
    }




}
