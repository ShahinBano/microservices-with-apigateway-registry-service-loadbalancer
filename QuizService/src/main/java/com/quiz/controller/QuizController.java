package com.quiz.controller;

import com.quiz.entities.Quiz;
import com.quiz.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class QuizController {

    private QuizService service;

    @Autowired
    public QuizController(QuizService service) {
        this.service = service;
    }
    //create
    @PostMapping("/quiz")
    public Quiz create(@RequestBody Quiz quiz) {
        return service.add(quiz);
    }

    //get all
    @GetMapping("/quiz")
    public List<Quiz> get(){
        return service.get();
    }

    //get by id
    @GetMapping("quiz/{id}")
    public Quiz getOne(@PathVariable long id){
        return service.get(id);
    }

}
