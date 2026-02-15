package com.example.Photostudio.model;

 

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    private String name;
    private String email;
    private String password;
    private  String address;
    private Long number;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Post> posts;
    
      public User() {
    }
       public User(Long id, String name, String email, String password, String address, Long number) {
        Id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
        this.number = number;
    }
 

   
 

    public long getId() {
        return Id;
    }


    public void setId(long id) {
        Id = id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public String getAddress() {
        return address;
    }


    public void setAddress(String address) {
        this.address = address;
    }


    public  Long getNumber() {
        return number;
    }


    public void setNumber(long number) {
        this.number = number;
    }
       

}

