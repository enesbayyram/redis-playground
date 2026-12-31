package com.enesbayram.redis_playground.controller;

import com.enesbayram.redis_playground.dto.DtoContractType;
import com.enesbayram.redis_playground.enums.ContractEnumType;
import org.springframework.http.ResponseEntity;

public interface IRestRedisCacheProvider {

   ResponseEntity<DtoContractType> getOrFetch(ContractEnumType contractEnumType);

   void evict(ContractEnumType contractEnumType);
}
