package com.enesbayram.redis_playground.cache.impl;

import com.enesbayram.redis_playground.cache.IRedisCacheProvider;
import com.enesbayram.redis_playground.enums.CacheType;
import com.enesbayram.redis_playground.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.types.Expiration;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

@Service
@Slf4j
@RequiredArgsConstructor
public class RedisCacheProviderImpl implements IRedisCacheProvider {

    private final StringRedisTemplate stringRedisTemplate;

    private final JsonUtil jsonUtil;

    @Override
    public <T> T getOrFetch(Supplier<T> supplier, Class<T> targetType, CacheType cacheType, String... keyParts) {
        return get(targetType, cacheType, keyParts)
                .orElseGet(() -> set(supplier.get(), cacheType, keyParts));
    }

    @Override
    public <T> Optional<T> get(Class<T> targetType, CacheType cacheType, String... keyParts) {
        try {
            String key = generateKey(cacheType, keyParts);
            String cacheValue = stringRedisTemplate.opsForValue().get(key);
            if (Objects.nonNull(cacheValue)) {
                return Optional.of(jsonUtil.fromJson(cacheValue, targetType));
            }
        } catch (Exception e) {
            log.error("Error occurred while fetching value for key: {}", generateKey(cacheType, keyParts), e);
        }
        return Optional.empty();
    }

    @Override
    public <T> T set(T value, CacheType cacheType, String... keyParts) {
        if (Objects.isNull(value)) {
            return null;
        }
        try {
            String newJsonValue = jsonUtil.toJson(value);
            String key = generateKey(cacheType, keyParts);
            Boolean isCached = stringRedisTemplate.opsForValue().setIfAbsent(key, newJsonValue, Duration.ofSeconds(cacheType.getDefaultAsTtlSeconds()));
            if (isCached) {
                log.info("Cached value for key: {}", key);
                return value;
            } else {
                log.info("Value already exists in cache for key: {}", key);
                return null;
            }
        } catch (Exception e) {
            log.error("Error occurred while caching value for key: {}", generateKey(cacheType, keyParts), e);
        }
        return value;
    }

    @Override
    public void evict(CacheType cacheType, String... keyParts) {
        String key = generateKey(cacheType, keyParts);
        try {
            stringRedisTemplate.delete(key);
            log.info("Evicted key: {}", key);
        } catch (Exception e) {
            log.error("Error occurred while evicting key: {}", key, e);
        }
    }

    private String generateKey(CacheType cacheType, String... keyParts) {
        StringBuilder keyBuilder = new StringBuilder(cacheType.name());
        for (String keyPart : keyParts) {
            keyBuilder.append(":").append(keyPart);
        }
        return keyBuilder.toString();
    }
}
