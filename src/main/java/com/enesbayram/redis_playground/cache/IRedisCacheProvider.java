package com.enesbayram.redis_playground.cache;

import com.enesbayram.redis_playground.enums.CacheType;

import java.util.Optional;
import java.util.function.Supplier;

public interface IRedisCacheProvider {

    <T> T getOrFetch(Supplier<T> supplier , Class<T> targetType , CacheType cacheType , String... keyParts);

    <T> Optional<T> get(Class<T> targetType , CacheType cacheType , String... keyParts);

    <T> T set(T value , CacheType cacheType , String... keyParts);

    void evict(CacheType cacheType , String... keyParts);
}
