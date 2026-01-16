package messaging_service.service.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BlockedUserService {

    private final RedisTemplate<String, String> redisTemplate;

    public boolean isBlocked(String userId) {
        String key = "blocked:user:" + userId;
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
}