package com.example.Photostudio.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Photostudio.Repostry.LikeRepository;
import com.example.Photostudio.Repostry.PostRepo;
import com.example.Photostudio.Repostry.userRepository;
import com.example.Photostudio.model.Post;
import com.example.Photostudio.model.User;
import com.example.Photostudio.model.likes;

import jakarta.servlet.http.HttpSession;

@Service
public class likepostService {

    @Autowired
    private LikeRepository likeRepo;

  
  @Autowired
    private PostRepo postRepo;
        @Autowired
private userRepository repo;
    
public String likePost(Long postId, HttpSession session) {

    Long userId = (Long) session.getAttribute("USER_ID");

    if (userId == null) {
        throw new RuntimeException("Please login");
    }

    // Check if already liked
    Optional<likes> existingLike =  likeRepo.findByUserIdAndPostId(userId, postId);

   
    likeRepo.countByPostId(postId);

    if (existingLike.isPresent()) {
        return "Already liked";
    }

    User user = repo.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Post post = postRepo.findById(postId)
            .orElseThrow(() -> new RuntimeException("Post not found"));

    likes like = new likes();
    like.setUser(user);
    like.setPost(post);

    likeRepo.save(like);

    return "Post liked";
}

//unlike 
public String unlike (Long postID,HttpSession session)
{
    Long userid = (Long) session.getAttribute("USER_ID");
      if (userid == null) {
        throw new RuntimeException("Please login");
    }

likes like = likeRepo.findByUserIdAndPostId(userid, postID).orElseThrow(()->new RuntimeException("likes not found "));

likeRepo.delete(like);

return "unlike";
}

 
}
