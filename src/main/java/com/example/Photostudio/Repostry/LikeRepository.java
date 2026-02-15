package com.example.Photostudio.Repostry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Photostudio.model.likes;

public interface LikeRepository extends JpaRepository<likes, Long> {

    Optional<likes> findByUserIdAndPostId(Long userId, Long postId);

    Long countByPostId(Long postId);


    
}
