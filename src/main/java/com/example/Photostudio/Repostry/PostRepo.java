package com.example.Photostudio.Repostry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Photostudio.model.Post;

public interface PostRepo extends JpaRepository<Post,Long>{

    Optional<Post>findById(Long id);

}
