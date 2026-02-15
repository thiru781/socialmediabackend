package com.example.Photostudio.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

 
 @Entity
public class Post {

    public void setId(Long id) {
            this.id = id;
        }

        public void setContent(String content) {
            this.content = content;
        }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public String getImage() {
        return img;
    }

    public void setImage(String img) {
        this.img = img;
    }

    public User getUser() {
        return user;
    }
private String img;
   private String content;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public void setUser(User user){
        this.user = user;
    }



    
}

 