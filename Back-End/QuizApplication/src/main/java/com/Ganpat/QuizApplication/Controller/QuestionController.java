package com.Ganpat.QuizApplication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Ganpat.QuizApplication.Entity.Quizquestion;
import com.Ganpat.QuizApplication.Service.QuestionService;

@CrossOrigin(origins = "http://localhost:3000") // Change frontend port if needed
@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    // ✅ Home Page Test
    @GetMapping("/home")
    public String homePage() {
        return "Welcome to Quiz application";
    }

    // ✅ Get all questions
    @GetMapping
    public List<Quizquestion> getAllQuestions() {
        return questionService.getAllQuestion();
    }

    // ✅ Get questions by subject
    @GetMapping("/{subject}")
    public List<Quizquestion> getQuestionsBySubject(@PathVariable String subject) {
        return questionService.getQuestionsBySubject(subject);
    }

    // ✅ Save a question
    @PostMapping(value = "/save", consumes = "application/json", produces = "application/json")
    public Quizquestion saveQuestion(@RequestBody Quizquestion quizquestion) {
        return questionService.saveQuestion(quizquestion);
    }
}
