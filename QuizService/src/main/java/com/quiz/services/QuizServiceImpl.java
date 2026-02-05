package com.quiz.services;

import com.quiz.entities.Quiz;
import com.quiz.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService{

    private QuizRepository repository;

   private QuestionClient client;

    public QuizServiceImpl(QuizRepository repository, QuestionClient client) {
        this.repository = repository;
        this.client = client;
    }

    @Override
    public Quiz add(Quiz quiz) {
        return repository.save(quiz);
    }

    @Override
    public List<Quiz> get() {
        List<Quiz> quizes = repository.findAll();
        List<Quiz> newQuizList = quizes.stream().map(quiz->{
            quiz.setQuestions(client.getQuestionOfQuiz(quiz.getId()));
            return quiz;
        }).collect(Collectors.toList());
        return newQuizList;
    }

    @Override
    public Quiz get(Long id) {
        Quiz quiz = repository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
         quiz.setQuestions(client.getQuestionOfQuiz(quiz.getId()));
        return quiz;
    }
}
