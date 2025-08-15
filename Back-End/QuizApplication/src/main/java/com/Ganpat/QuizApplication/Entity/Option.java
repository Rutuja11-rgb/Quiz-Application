package com.Ganpat.QuizApplication.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "options")
public class Option {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long optionId;

    private String questionText;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Quizquestion question;  // ✅ FIXED

    public long getOptionId() {
        return optionId;
    }

    public void setOptionId(long optionId) {
        this.optionId = optionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public Quizquestion getQuestion() {
        return question;
    }

    public void setQuestion(Quizquestion question) {
        this.question = question;
    }
}
