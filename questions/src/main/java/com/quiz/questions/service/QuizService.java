package com.quiz.questions.service;

import com.quiz.questions.modelclass.QuestionWrapper;
import com.quiz.questions.modelclass.Questions;
import com.quiz.questions.modelclass.Quiz;
import com.quiz.questions.modelclass.Response;
import com.quiz.questions.repository.QuestionDAO;
import com.quiz.questions.repository.QuizDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDAO quizDAO;

    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<String> createQuiz(String category, Integer numQ, String title) {

        List<Questions> questions = questionDAO.findRandomQuestionsByCategory(category, numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        System.out.println("Questions found: " + questions.size());
        quizDAO.save(quiz);
        return new ResponseEntity<>("Added Quiz SuccessFully", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(Integer id) {
        Optional<Quiz> quiz  = quizDAO.findById(id);
        List<Questions> questionsFromQuiz = quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for(Questions q : questionsFromQuiz){
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestion(), q.getOption1(), q.getOption2(), q.getOption3());
            questionsForUser.add(qw);
        }
        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(Integer id, List<Response> response) {
        Optional<Quiz> quiz  = quizDAO.findById(id);
        List<Questions> questionsFromQuiz = quiz.get().getQuestions();
        System.out.println("Questions :" + questionsFromQuiz);
        int count = 0;
        for(Response res : response){
            for(Questions qs : questionsFromQuiz){
                if(qs.getId() == res.getId()){
                    if(qs.getRightAnswer().equalsIgnoreCase(res.getResponse()))
                        count+=1;
                }
            }
        }
        return new ResponseEntity<>(count, HttpStatus.OK);
    }
}
