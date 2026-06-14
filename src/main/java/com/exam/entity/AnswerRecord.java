package com.exam.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "answer_records")
public class AnswerRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "user_id", nullable = false)
    private Integer userId;
    
    @Column(name = "question_id", nullable = false)
    private Integer questionId;
    
    @Column(name = "user_answer", nullable = false, length = 10)
    private String userAnswer;
    
    @Column(name = "is_correct", nullable = false)
    private Boolean isCorrect = false;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    // Getter methods
    public Integer getId() {
        return id;
    }
    
    public Integer getUserId() {
        return userId;
    }
    
    public Integer getQuestionId() {
        return questionId;
    }
    
    public String getUserAnswer() {
        return userAnswer;
    }
    
    public Boolean getIsCorrect() {
        return isCorrect;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    // Setter methods
    public void setId(Integer id) {
        this.id = id;
    }
    
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    
    public void setQuestionId(Integer questionId) {
        this.questionId = questionId;
    }
    
    public void setUserAnswer(String userAnswer) {
        this.userAnswer = userAnswer;
    }
    
    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // toString method
    @Override
    public String toString() {
        return "AnswerRecord{" +
                "id=" + id +
                ", userId=" + userId +
                ", questionId=" + questionId +
                ", userAnswer='" + userAnswer + '\'' +
                ", isCorrect=" + isCorrect +
                ", createdAt=" + createdAt +
                '}';
    }
}
