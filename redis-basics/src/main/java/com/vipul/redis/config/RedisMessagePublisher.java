package com.vipul.redis.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisMessagePublisher<T> {

    private RedisTemplate<String, T> redisTemplate;

    @Value("${spring.data.redis.channel.topic}")
    private String channelTopic;

    @Autowired
    RedisMessagePublisher(RedisTemplate<String, T> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void sendMessage(T message) {
        redisTemplate.convertAndSend(channelTopic, message);
    }



}
