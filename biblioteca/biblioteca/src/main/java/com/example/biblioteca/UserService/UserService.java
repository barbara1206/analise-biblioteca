package com.example.biblioteca.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

 @Service

public class UserService {
 @Autowired
  
 public String dizerOI(){
    return "oi, tudo bem ?";
 }
}
