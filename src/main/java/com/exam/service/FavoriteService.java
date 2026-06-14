package com.exam.service;

import com.exam.entity.Favorite;
import com.exam.repository.FavoriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashMap;
import java.util.Map;

@Service
public class FavoriteService {
    private final FavoriteRepository favoriteRepository;
    
    @Autowired
    public FavoriteService(FavoriteRepository favoriteRepository) {
        this.favoriteRepository = favoriteRepository;
    }
    
    @Transactional
    public Map<String, Object> toggleFavorite(Integer userId, Integer questionId) {
        Map<String, Object> result = new HashMap<>();
        
        if (favoriteRepository.existsByUserIdAndQuestionId(userId, questionId)) {
            favoriteRepository.deleteByUserIdAndQuestionId(userId, questionId);
            result.put("favorited", false);
        } else {
            Favorite favorite = new Favorite();
            favorite.setUserId(userId);
            favorite.setQuestionId(questionId);
            favoriteRepository.save(favorite);
            result.put("favorited", true);
        }
        
        return result;
    }
    
    public boolean isFavorited(Integer userId, Integer questionId) {
        return favoriteRepository.existsByUserIdAndQuestionId(userId, questionId);
    }
}
