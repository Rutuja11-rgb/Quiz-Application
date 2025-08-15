package com.Ganpat.QuizApplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ganpat.QuizApplication.Entity.Quizquestion;
import com.Ganpat.QuizApplication.Repo.QuestionRepo;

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
