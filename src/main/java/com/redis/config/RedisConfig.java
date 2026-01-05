package com.redis.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String ,Object> redisTemplate(RedisConnectionFactory factory){
        //Template to perform operation in spring boot
        RedisTemplate<String,Object> template = new RedisTemplate<>();
        //Create low level connection to template
        template.setConnectionFactory(factory);
        //Convert Java String to redis String
        template.setKeySerializer(new StringRedisSerializer());
        //Convert java Object to json
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return template;
    }
}
