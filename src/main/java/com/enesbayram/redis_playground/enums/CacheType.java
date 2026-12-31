package com.enesbayram.redis_playground.enums;

import lombok.Getter;

import java.util.concurrent.TimeUnit;

@Getter
public enum CacheType {

    CONTRACT_TYPE("contract-type", TimeUnit.DAYS.toSeconds(7));

    private final String cacheName;
    private final long defaultAsTtlSeconds;

    CacheType(String cacheName, long seconds) {
        this.cacheName = cacheName;
        this.defaultAsTtlSeconds = seconds;
    }
}
