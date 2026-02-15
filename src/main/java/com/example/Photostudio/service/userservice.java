package com.example.Photostudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.Photostudio.Repostry.PostRepo;
import com.example.Photostudio.Repostry.userRepository;
import com.example.Photostudio.model.Post;
import com.example.Photostudio.model.User;

import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@Service
public class userservice {
    @Autowired
private userRepository repo;

//register purpose
public String savedata(User users ){
    // Optional<User> user = repo.findByEmail(users.getEmail());
    if(repo.findByEmail(users.getEmail()).isPresent()){
 throw new RuntimeException("already exists");
    }
    else{
 repo.save(users);
    }
   
    return"register successfully";
 
}

// all the reg data 
public List<User> getdata(){
    return repo.findAll();
}

//  get the reg data 
public Optional<User> getid(Long ID){
    return repo.findById(ID);
}

// Delete single reg data
public String deleteid(Long ID){
repo.deleteById(ID);
return "deleted successfully";
}
  
// Delete all reg data
public  String deletall(){
    repo.deleteAll();
    return "deleted successfully";
    
}
//login purpose
public String login(String email, String password,HttpSession session)
{
    User user = repo.findByEmail(email).orElseThrow(()-> new RuntimeException("first register"));
   
    if (!user.getPassword().equals(password)) {

        throw new RuntimeException("not valid password");
    } 
 session.setAttribute("USER_ID", user.getId());
 

    return"login successfully";

} 

   // GET LOGGED-IN USER
    public User getLoggedInUser(HttpSession session) {

        Long userId = (Long) session.getAttribute("USER_ID");

        if (userId == null) {
            throw new RuntimeException("User not logged in");
        }

        return repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
//
//update user
public User updateuser(String name,Long number,HttpSession session){

    Long userId = (Long) session.getAttribute("USER_ID");
if (userId == null) {

    throw new RuntimeException("User not logged in");
}
    
User user = repo.findById(userId).orElseThrow(()-> new RuntimeException("not found the user account"));

user.setName(name);
user.setNumber(number);

return repo.save(user);

}
//post create

  @Autowired
    private PostRepo postRepo;

    public Post createPost(String content,MultipartFile image, HttpSession session)throws IOException  {

        User user = this.getLoggedInUser(session);//call a method same class
Post post = new Post();
        post.setContent(content);


   

        if(image != null && !image.isEmpty()){
            String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
            Path uploadPath = Paths.get("uploads");

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Files.copy(image.getInputStream(), uploadPath.resolve(fileName));
            post.setImage(fileName);
        }
             post.setUser(user); // ⭐ LINK USER
        return postRepo.save(post);
    }
//getpost 
public Post getPostById(Long postId, HttpSession session) {

    User user = getLoggedInUser(session);

    Post post = postRepo.findById(postId)
            .orElseThrow(() -> new RuntimeException("Post not found"));

    if (post.getUser().getId() != user.getId()) {
        throw new RuntimeException("Access denied");
    }

    return post;
}

public String deletePost(Long postId, HttpSession session) {

    //  Get logged-in user
    User user = getLoggedInUser(session);

    //  Get post from DB
    Post post = postRepo.findById(postId)
            .orElseThrow(() -> new RuntimeException("Post not found"));

    //  Ownership check
    if (post.getUser().getId() != user.getId()) {
        throw new RuntimeException("Access denied");
    }

    //  Delete post
    postRepo.delete(post);

    return "Post deleted successfully";
}

//get all post public
public List<Post> getAllPosts() {
    return postRepo.findAll();
}

}

