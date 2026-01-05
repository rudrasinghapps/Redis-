package com.redis.controller;

import com.redis.entity.User;
import com.redis.userDao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserDao userDao;

    @PostMapping
    public User addUser(@RequestBody User user) {
        user.setUserId(UUID.randomUUID().toString());
        return userDao.save(user);
    }

    @GetMapping("/userId/{userId}")
    public User getUserById(@PathVariable String userId){
       return userDao.getUserById(userId);
    }

    @DeleteMapping("/userId/{userId}")
    public void deleteUserById(@PathVariable String userId){
        userDao.delete(userId);
    }

    @GetMapping
    public List<User> getAllUser(){
        Map<Object, Object> map = userDao.findAll();
        List<User> list = new ArrayList<>();
        for(Object ob:map.values()) list.add((User)ob);
        return list;
    }

}
