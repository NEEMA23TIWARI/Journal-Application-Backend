package com.NeemaTiwari.journalApp.Controller;


import com.NeemaTiwari.journalApp.Entity.User;
import com.NeemaTiwari.journalApp.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    // Crud operations
    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAllUsers(){
        return UserService.getAll();
    }

    @PostMapping
    public  User createUser(@RequestBody User user){
      return  UserService.saveEntry(user);

    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        User userInDb= userService.findByUserName(user.getUserName());
        if(userInDb != null){
            userInDb.setUserName(user.getUserName());
            userInDb.setPassword(user.getPassword());
            userService.saveEntry(userInDb);
        }
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}




