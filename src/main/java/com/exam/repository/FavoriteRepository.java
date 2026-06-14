package com.exam.repository;

import com.exam.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {
    Optional<Favorite> findByUserIdAndQuestionId(Integer userId, Integer questionId);
    void deleteByUserIdAndQuestionId(Integer userId, Integer questionId);
    boolean existsByUserIdAndQuestionId(Integer userId, Integer questionId);
}
