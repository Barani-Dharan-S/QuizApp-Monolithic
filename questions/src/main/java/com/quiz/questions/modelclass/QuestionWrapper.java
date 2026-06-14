package com.quiz.questions.modelclass;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "QuestionWrapper" , schema="quiz")
public class QuestionWrapper {

    public QuestionWrapper(Integer id, String question, String option1, String option2, String option3) {
        this.id = id;
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
    }

    @Id
    private Integer id;
    private String question;
    private String option1;
    private String option2;
    private String option3;
}
