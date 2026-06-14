package com.quiz.questions.repository;

import com.quiz.questions.modelclass.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDAO extends JpaRepository<Questions, Integer> {

    List<Questions> findByCategory(String category);

    @Query(value = "SELECT *\n" +
            "            FROM quiz.questions q\n" +
            "            WHERE q.category = :category\n" +
            "            ORDER BY random()\n" +
            "            LIMIT :numQ", nativeQuery = true)
    List<Questions> findRandomQuestionsByCategory(String category, Integer numQ);
}
