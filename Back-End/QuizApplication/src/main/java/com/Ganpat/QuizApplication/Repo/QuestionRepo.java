package com.Ganpat.QuizApplication.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Ganpat.QuizApplication.Entity.Quizquestion;

@Repository
public interface QuestionRepo extends JpaRepository<Quizquestion, Long> {
    List<Quizquestion> findBySubjectIgnoreCase(String subject);
}
