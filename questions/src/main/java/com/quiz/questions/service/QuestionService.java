package com.quiz.questions.service;

import com.quiz.questions.modelclass.Questions;
import com.quiz.questions.repository.QuestionDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<List<Questions>> getAllQuestions() {
        return new ResponseEntity<>(questionDAO.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<List<Questions>> getQuestionsById(String category) {
        return new ResponseEntity<>(questionDAO.findByCategory(category), HttpStatus.OK);
    }

    public ResponseEntity<String> addQuestion(List<Questions> question) {
        for(Questions questions : question) {
            questionDAO.save(questions);
        }
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }
}
