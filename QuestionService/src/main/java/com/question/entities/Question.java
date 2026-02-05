package com.question.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;
    @Column(name = "question_desc")
    private  String question;

    @Column(name = "quiz_id")
    private Long quizId;

    public Question() {
    }

    public Question(Long questionId, String question, Long quizId) {
        this.questionId = questionId;
        this.question = question;
        this.quizId = quizId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public Question setQuestionId(Long questionId) {
        this.questionId = questionId;
        return this;
    }

    public String getQuestion() {
        return question;
    }

    public Question setQuestion(String question) {
        this.question = question;
        return this;
    }

    public Long getQuizId() {
        return quizId;
    }

    public Question setQuizId(Long quizId) {
        this.quizId = quizId;
        return this;
    }

    @Override
    public String toString() {
        return "Question{" +
                "questionId=" + questionId +
                ", question='" + question + '\'' +
                ", quizId=" + quizId +
                '}';
    }
}
