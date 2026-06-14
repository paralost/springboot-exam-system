package com.exam.service;

import com.exam.entity.Question;
import com.exam.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    private final QuestionRepository questionRepository;
    
    @Autowired
    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }
    
    public List<Question> findAll() {
        return questionRepository.findAll();
    }
    
    public Question findById(Integer id) {
        return questionRepository.findById(id).orElse(null);
    }
    
    public Question save(Question question) {
        return questionRepository.save(question);
    }
    
    public void deleteById(Integer id) {
        questionRepository.deleteById(id);
    }
    
    public List<Question> findByChapter(String chapter) {
        return questionRepository.findByChapter(chapter);
    }
    
    public List<String> findDistinctChapters() {
        return questionRepository.findDistinctChapters();
    }
    
    public List<Question> findRandomQuestions(int limit) {
        return questionRepository.findRandomQuestions(limit);
    }
    
    public List<Question> findWrongQuestions(Integer userId) {
        return questionRepository.findWrongQuestionsByUserId(userId);
    }
    
    public List<Question> findFavoriteQuestions(Integer userId) {
        return questionRepository.findFavoriteQuestionsByUserId(userId);
    }
    
    @Transactional
    public void importCsv(MultipartFile file) throws Exception {
        List<Question> questions = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            // 跳过表头
            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
                if (parts.length >= 7) {
                    Question q = new Question();
                    q.setTitle(removeQuotes(parts[0]));
                    q.setType(Question.QuestionType.valueOf(removeQuotes(parts[1]).toLowerCase()));
                    q.setOptionA(removeQuotes(parts[2]));
                    q.setOptionB(removeQuotes(parts[3]));
                    q.setOptionC(removeQuotes(parts[4]));
                    q.setOptionD(removeQuotes(parts[5]));
                    q.setAnswer(removeQuotes(parts[6]));
                    if (parts.length > 7) q.setTag(removeQuotes(parts[7]));
                    if (parts.length > 8) q.setChapter(removeQuotes(parts[8]));
                    questions.add(q);
                }
            }
        }
        
        questionRepository.saveAll(questions);
    }
    
    private String removeQuotes(String s) {
        if (s.startsWith("\"") && s.endsWith("\"")) {
            return s.substring(1, s.length() - 1);
        }
        return s;
    }
}
