package com.vipul.redis.config;

import org.jspecify.annotations.Nullable;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RedisMessageSubscriber implements MessageListener {

    @Override
    public void onMessage(Message message, byte @Nullable [] pattern) {
        String channel = Optional.ofNullable(pattern).map(String::new).orElse("NO_CHANNEL_PATTERN");
        String subscribedMessage = Optional.of(message).map(Message::getBody).map(String::new).get();
        System.out.println(String.format(
                "%s message received  on channel %s", subscribedMessage, channel
        ));
    }

}
