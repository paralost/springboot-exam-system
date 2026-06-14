package com.exam.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "questions")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String title;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private QuestionType type = QuestionType.single;
    
    @Column(name = "option_a", nullable = false)
    private String optionA;
    
    @Column(name = "option_b", nullable = false)
    private String optionB;
    
    @Column(name = "option_c", nullable = false)
    private String optionC;
    
    @Column(name = "option_d", nullable = false)
    private String optionD;
    
    @Column(nullable = false, length = 10)
    private String answer;
    
    private String tag = "";
    
    private String chapter = "";
    
    @Column(name = "error_count")
    private Integer errorCount = 0;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    public enum QuestionType {
        single, multiple
    }
    
    // Getter methods
    public Integer getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public QuestionType getType() {
        return type;
    }
    
    public String getOptionA() {
        return optionA;
    }
    
    public String getOptionB() {
        return optionB;
    }
    
    public String getOptionC() {
        return optionC;
    }
    
    public String getOptionD() {
        return optionD;
    }
    
    public String getAnswer() {
        return answer;
    }
    
    public String getTag() {
        return tag;
    }
    
    public String getChapter() {
        return chapter;
    }
    
    public Integer getErrorCount() {
        return errorCount;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    // Setter methods
    public void setId(Integer id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setType(QuestionType type) {
        this.type = type;
    }
    
    public void setOptionA(String optionA) {
        this.optionA = optionA;
    }
    
    public void setOptionB(String optionB) {
        this.optionB = optionB;
    }
    
    public void setOptionC(String optionC) {
        this.optionC = optionC;
    }
    
    public void setOptionD(String optionD) {
        this.optionD = optionD;
    }
    
    public void setAnswer(String answer) {
        this.answer = answer;
    }
    
    public void setTag(String tag) {
        this.tag = tag;
    }
    
    public void setChapter(String chapter) {
        this.chapter = chapter;
    }
    
    public void setErrorCount(Integer errorCount) {
        this.errorCount = errorCount;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // toString method
    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", type=" + type +
                ", optionA='" + optionA + '\'' +
                ", optionB='" + optionB + '\'' +
                ", optionC='" + optionC + '\'' +
                ", optionD='" + optionD + '\'' +
                ", answer='" + answer + '\'' +
                ", tag='" + tag + '\'' +
                ", chapter='" + chapter + '\'' +
                ", errorCount=" + errorCount +
                ", createdAt=" + createdAt +
                '}';
    }
}
