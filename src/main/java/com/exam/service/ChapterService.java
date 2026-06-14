package com.exam.service;

import com.exam.entity.Chapter;
import com.exam.repository.ChapterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChapterService {
    private final ChapterRepository chapterRepository;
    
    @Autowired
    public ChapterService(ChapterRepository chapterRepository) {
        this.chapterRepository = chapterRepository;
    }
    
    public List<Chapter> findAll() {
        return chapterRepository.findAllByOrderBySortOrderAsc();
    }
    
    public Chapter findById(Integer id) {
        return chapterRepository.findById(id).orElse(null);
    }
    
    public Chapter save(Chapter chapter) {
        return chapterRepository.save(chapter);
    }
    
    public void deleteById(Integer id) {
        chapterRepository.deleteById(id);
    }
}
