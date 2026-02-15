package com.example.Photostudio.controller;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.Photostudio.Repostry.PostRepo;
import com.example.Photostudio.model.Post;
import com.example.Photostudio.model.User;
import com.example.Photostudio.service.likepostService;
import com.example.Photostudio.service.userservice;

import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/user")
public class usercotrl {

    @Autowired
    private userservice userser;
 

    // register
    @PostMapping("/register")
    public String reg(@RequestBody User users) {
          
            userser.savedata(users);
      return "register successful";
    }
    
    
    //getting
    @GetMapping("/userdata")
    public List<User> get() {
        return userser.getdata();
    }
    @GetMapping("/userByid/{Id}")
    public Optional <User> getbyid(@PathVariable Long Id){
        return userser.getid(Id);
    }
//update
@PutMapping("/register/updateprofile")
public String update(@RequestBody User user,HttpSession session)
{
    userser.updateuser(user.getName(), user.getNumber(), session);
    return "updated successfully";
}
//deleting
    @DeleteMapping("/Useraccountdelete/{Id}")
    public void dele(@PathVariable Long Id){
      userser.deleteid(Id);
    }
//deleting all

@DeleteMapping("/deleteall")
public void deletalls()
{
    userser.deletall();
}

//loging posting

@PostMapping("/login")
public String log(@RequestBody User users,HttpSession session){
    userser.login(users.getEmail(), users.getPassword(),session);

    return"login successfully";
}

//posting
   @PostMapping(value = "/postcreate", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Post create( HttpSession session, @RequestParam(value = "image", required = false)MultipartFile image,@RequestParam("content") String content) throws IOException {
        
        return userser.createPost(content, image, session);
    }
  @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "Logged out successfully";
    }

    @GetMapping("/postget/{id}")
    public Post GetPostById(@PathVariable Long id, HttpSession session) {
        return userser.getPostById(id, session);
    }
    @DeleteMapping("/postdelete/{id}")
public String deletePost(@PathVariable Long id, HttpSession session) {
    return userser.deletePost(id, session);
}
@GetMapping("/allpost")
public List<Post> getPublicPosts() {
    return userser.getAllPosts();
}


@Autowired
private likepostService likeser;
@PostMapping("/posts/{postId}/like")
public String likePost(
        @PathVariable Long postId,
        HttpSession session) {

    return likeser.likePost(postId, session);
}
 @DeleteMapping("/posts/{postId}/like")
public String unlikePost(
        @PathVariable Long postId,
        HttpSession session) {

    return likeser.unlike(postId, session);
}



 
}
 