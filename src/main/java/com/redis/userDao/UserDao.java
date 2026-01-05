package com.redis.userDao;

import com.redis.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;
import java.util.Map;

@Repository
public class UserDao {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    private static final String key = "USER";

    //Save User in Redis DB
    public User save(User user){
        redisTemplate.opsForHash().put(key ,user.getUserId() , user);
        return  user;
    }

    //Get USer by User Id
    public User getUserById(String userId){
        return  (User)redisTemplate.opsForHash().get(key, userId);
    }

    //Get All User
    public Map<Object , Object>   findAll(){
        return redisTemplate.opsForHash().entries(key);
    }

    //Delete
    public void delete(String userId){
        redisTemplate.opsForHash().delete(key,userId);
    }
}
