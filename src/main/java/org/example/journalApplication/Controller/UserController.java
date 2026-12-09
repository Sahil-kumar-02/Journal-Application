package org.example.journalApplication.Controller;

import org.example.journalApplication.Entity.User;
import org.example.journalApplication.Repository.UserRepository;
import org.example.journalApplication.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
    @Autowired
    UserRepository userRepository;

    @PutMapping("/update-user")
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userIndDb = userService.findByUserName(userName);
        userIndDb.setUserName(user.getUserName());
        userIndDb.setPassword(user.getPassword());
        userService.saveNewUser(userIndDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

//    @GetMapping
//    public List<User> getAllUser(){
//        return userService.getAll();
//    }

//    @GetMapping("id/{id}")
//    public Optional<User> getUser(@PathVariable ObjectId id){
//        return userService.findById(id);
//    }

//    @DeleteMapping("id/{id}")
//    public void deleteUser(@PathVariable ObjectId id){
//        userService.deleteById(id);
//    }

}
