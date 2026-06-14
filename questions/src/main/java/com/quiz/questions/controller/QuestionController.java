package com.quiz.questions.controller;

import com.quiz.questions.modelclass.Questions;
import com.quiz.questions.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Questions>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Questions>> getQuestionsById(@PathVariable String category){
        return questionService.getQuestionsById(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> getQuestionsById(@RequestBody List<Questions> question){
        return questionService.addQuestion(question);
    }
}
