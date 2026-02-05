package com.question.controller;

import com.question.entities.Question;
import com.question.services.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @PostMapping
    public Question create(@RequestBody Question question){
        return service.create(question);
    }

    @GetMapping
    public List<Question> getAll(){
        return service.get();
    }

    @GetMapping("/{questionId}")
    public Question getOne(@PathVariable Long questionId){
        return service.getOne(questionId);
    }

    @GetMapping("/quiz/{quizId}")
    public  List<Question> getQuestionOfQuiz(@PathVariable Long quizId){
        return service.getQuestionOfQuiz(quizId);
    }

}
