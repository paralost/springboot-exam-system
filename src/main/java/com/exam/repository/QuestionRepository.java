package com.exam.repository;

import com.exam.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {
    List<Question> findByChapter(String chapter);
    
    @Query(value = "SELECT DISTINCT chapter FROM questions WHERE chapter != '' ORDER BY chapter", nativeQuery = true)
    List<String> findDistinctChapters();
    
    @Query(value = "SELECT * FROM questions ORDER BY RAND() LIMIT ?1", nativeQuery = true)
    List<Question> findRandomQuestions(int limit);
    
    @Query(value = "SELECT q.* FROM questions q INNER JOIN answer_records ar ON q.id = ar.question_id " +
                   "WHERE ar.user_id = ?1 AND ar.is_correct = 0 GROUP BY q.id", nativeQuery = true)
    List<Question> findWrongQuestionsByUserId(Integer userId);
    
    @Query(value = "SELECT q.* FROM questions q INNER JOIN favorites f ON q.id = f.question_id " +
                   "WHERE f.user_id = ?1 ORDER BY f.created_at DESC", nativeQuery = true)
    List<Question> findFavoriteQuestionsByUserId(Integer userId);
}
