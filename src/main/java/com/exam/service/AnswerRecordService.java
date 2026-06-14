package com.exam.service;

import com.exam.entity.AnswerRecord;
import com.exam.entity.Question;
import com.exam.repository.AnswerRecordRepository;
import com.exam.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AnswerRecordService {
    private final AnswerRecordRepository answerRecordRepository;
    private final QuestionRepository questionRepository;
    
    @Autowired
    public AnswerRecordService(AnswerRecordRepository answerRecordRepository, QuestionRepository questionRepository) {
        this.answerRecordRepository = answerRecordRepository;
        this.questionRepository = questionRepository;
    }
    
    @Transactional
    public Map<String, Object> submitAnswer(Integer userId, Integer questionId, String userAnswer) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("题目不存在"));
        
        boolean isCorrect = userAnswer.equalsIgnoreCase(question.getAnswer());
        
        AnswerRecord record = new AnswerRecord();
        record.setUserId(userId);
        record.setQuestionId(questionId);
        record.setUserAnswer(userAnswer);
        record.setIsCorrect(isCorrect);
        answerRecordRepository.save(record);
        
        // 更新错误次数
        if (!isCorrect) {
            question.setErrorCount(question.getErrorCount() + 1);
            questionRepository.save(question);
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("isCorrect", isCorrect);
        result.put("correctAnswer", question.getAnswer());
        result.put("questionId", questionId);
        
        return result;
    }
    
    public List<AnswerRecord> findByUserId(Integer userId) {
        return answerRecordRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
    
    public Map<String, Object> getStats(Integer userId) {
        long total = answerRecordRepository.countByUserId(userId);
        long correct = answerRecordRepository.countCorrectByUserId(userId);
        long wrong = total - correct;
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("correct", correct);
        stats.put("wrong", wrong);
        stats.put("accuracy", total > 0 ? String.format("%.2f", (double) correct / total * 100) : "0.00");
        
        return stats;
    }
}
