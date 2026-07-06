package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class QuizService {


    @Autowired
    QuestionRepository questionRepository;

    //Get questions
    public List<Question> getQuestions(){

        return questionRepository.findAll();
    }

    //Add questions
    public void addQuestion(Question question){

        questionRepository.save(question);
    }

    //get questions by ID
//    public Question getQuestionById(int id) {
//        return questionRepository.findById(id).get();
//    }

    public Question getQuestionById(int id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    //delete
    public void deleteQuestion(int id){
        questionRepository.deleteById(id);
    }

    //update

    public void updateQuestion(int id, Question question) {
        question.setId(id);
        questionRepository.save(question);
    }






}
