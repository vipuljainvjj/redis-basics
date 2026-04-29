package com.vipul.redis.controller;


import com.vipul.redis.model.Expense;
import com.vipul.redis.service.RedisOperations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class RedisController {

    private RedisOperations<Expense> redisOperations;

    @Autowired
    public RedisController(RedisOperations<Expense> redisOperations) {
        this.redisOperations = redisOperations;
    }

    @PostMapping("/insertElement")
    public ResponseEntity<String> insertCache(String key, String hashkey, @RequestBody Expense value) {
        redisOperations.addElement(key, hashkey, value);
        return new ResponseEntity<>("SUCCESS", HttpStatus.OK);
    }

    @GetMapping("/value")
    public  ResponseEntity<Expense> value(String key, String hashkey) {
        return new ResponseEntity<>(redisOperations.fetchElement(key, hashkey), HttpStatus.OK);
    }

    @DeleteMapping("/hashkey")
    public ResponseEntity<Long> deleteHashkey(String key, String hashkey) {
        return new ResponseEntity<>(redisOperations.deleteHashkey(key, hashkey), HttpStatus.OK);
    }

    @DeleteMapping("/key")
    public ResponseEntity<Boolean> deleteKey(String key) {
        return new ResponseEntity<>(redisOperations.deleteKey(key), HttpStatus.OK);
    }

    @PostMapping("/publish")
    public ResponseEntity<Boolean> publish(@RequestBody Expense message ) {
        redisOperations.sendMessage(message);
        return new ResponseEntity<>(true, HttpStatus.OK);
    }

}
