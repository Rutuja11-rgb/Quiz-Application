package com.Rutuja.QuizApplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Rutuja.QuizApplication.Entity.Quizquestion;
import com.Rutuja.QuizApplication.Repo.QuestionRepo;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo questionRepo;

    public List<Quizquestion> getAllQuestion() {
        return questionRepo.findAll();
    }

    public Quizquestion saveQuestion(Quizquestion quizquestion) {
        return questionRepo.save(quizquestion);
    }

    public List<Quizquestion> getQuestionsBySubject(String subject) {
        return questionRepo.findBySubjectIgnoreCase(subject);
    }
}
