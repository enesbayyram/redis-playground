package com.enesbayram.redis_playground.service;

import com.enesbayram.redis_playground.dto.DtoContractType;
import com.enesbayram.redis_playground.dto.iu.DtoContractTypeIU;
import com.enesbayram.redis_playground.enums.ContractEnumType;

import java.util.List;

public interface IContractTypeService {

    DtoContractType saveContractType(DtoContractTypeIU dtoContractTypeIU);

    DtoContractType getContractTypeById(String id);

    DtoContractType getContractTypeByName(ContractEnumType contractEnumType);

    List<DtoContractType> getAllContractTypes();

}
