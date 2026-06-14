package com.exam.repository;

import com.exam.entity.AnswerRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AnswerRecordRepository extends JpaRepository<AnswerRecord, Integer> {
    List<AnswerRecord> findByUserIdOrderByCreatedAtDesc(Integer userId);
    
    @Query("SELECT COUNT(ar) FROM AnswerRecord ar WHERE ar.userId = ?1")
    long countByUserId(Integer userId);
    
    @Query("SELECT COUNT(ar) FROM AnswerRecord ar WHERE ar.userId = ?1 AND ar.isCorrect = true")
    long countCorrectByUserId(Integer userId);
}
