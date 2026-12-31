package com.enesbayram.redis_playground.controller.impl;

import com.enesbayram.redis_playground.cache.IRedisCacheProvider;
import com.enesbayram.redis_playground.controller.IRestRedisCacheProvider;
import com.enesbayram.redis_playground.dto.DtoContractType;
import com.enesbayram.redis_playground.enums.CacheType;
import com.enesbayram.redis_playground.enums.ContractEnumType;
import com.enesbayram.redis_playground.service.IContractTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/redis-cache")
public class RestRedisCacheProviderImpl implements IRestRedisCacheProvider {

    private final IRedisCacheProvider redisCacheProvider;

    private final IContractTypeService contractTypeService;

    @GetMapping("/get-or-fetch/{contractEnumType}")
    @Override
    public ResponseEntity<DtoContractType> getOrFetch(@PathVariable("contractEnumType") ContractEnumType contractEnumType) {
        DtoContractType result = redisCacheProvider.getOrFetch(
                () -> contractTypeService.getContractTypeByName(contractEnumType),
                DtoContractType.class,
                CacheType.CONTRACT_TYPE,
                contractEnumType.name()
        );
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/evict/{contractEnumType}")
    @Override
    public void evict(@PathVariable("contractEnumType") ContractEnumType contractEnumType) {
        redisCacheProvider.evict(CacheType.CONTRACT_TYPE, contractEnumType.name());
    }
}
