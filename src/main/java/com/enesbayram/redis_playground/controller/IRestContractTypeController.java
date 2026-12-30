package com.enesbayram.redis_playground.controller;

import com.enesbayram.redis_playground.dto.DtoContractType;
import com.enesbayram.redis_playground.dto.iu.DtoContractTypeIU;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IRestContractTypeController {

    ResponseEntity<DtoContractType> saveContractType(DtoContractTypeIU dtoContractTypeIU);

    ResponseEntity<DtoContractType> getContractTypeById(String id);

    ResponseEntity<List<DtoContractType>> getAllContractTypes();
}
