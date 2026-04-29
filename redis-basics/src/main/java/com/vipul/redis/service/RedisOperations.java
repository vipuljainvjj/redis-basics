package com.vipul.redis.service;

import com.vipul.redis.config.RedisMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisOperations<T> {

    private RedisTemplate<String, T> redisTemplate;
    private HashOperations<String, String, T> hashOperations;
    private RedisMessagePublisher<T> redisMessagePublisher;


    @Autowired
    public RedisOperations(RedisTemplate<String, T> redisTemplate,
                           HashOperations<String, String, T> hashOperations,
                           RedisMessagePublisher<T> redisMessagePublisher) {
        this.redisTemplate = redisTemplate;
        this.hashOperations = hashOperations;
        this.redisMessagePublisher = redisMessagePublisher;
    }

    public void addElement(String key, String hashkey, T value) {
        hashOperations.put(key, hashkey, value);
    }

    public T fetchElement(String key, String hashkey) {
        return hashOperations.get(key, hashkey);
    }

    public long deleteHashkey(String key, String hashkey) {
        return hashOperations.delete(key, hashkey);
    }

    public boolean deleteKey(String key) {
        return hashOperations.getOperations().delete(key);
    }

    public void sendMessage(T message) {
        redisMessagePublisher.sendMessage(message);
    }

}
