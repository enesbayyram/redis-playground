package com.enesbayram.redis_playground.service.impl;

import com.enesbayram.redis_playground.dto.DtoContractType;
import com.enesbayram.redis_playground.dto.iu.DtoContractTypeIU;
import com.enesbayram.redis_playground.enums.ContractEnumType;
import com.enesbayram.redis_playground.model.ContractType;
import com.enesbayram.redis_playground.repository.ContractTypeRepository;
import com.enesbayram.redis_playground.service.IContractTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ContractTypeServiceImpl implements IContractTypeService {

    private final ContractTypeRepository contractTypeRepository;

    private final ModelMapper modelMapper;

    private ContractType createContractTypeModel(DtoContractTypeIU dtoContractTypeIU) {
        ContractType contractType = new ContractType();
        contractType.setCreateTime(LocalDateTime.now());
        contractType.setCreateUser("ebayram");
        modelMapper.map(dtoContractTypeIU, contractType);
        return contractType;
    }

    @Override
    public DtoContractType saveContractType(DtoContractTypeIU dtoContractTypeIU) {
        ContractType savedContractType = contractTypeRepository.save(createContractTypeModel(dtoContractTypeIU));
        return modelMapper.map(savedContractType, DtoContractType.class);
    }

    @Override
    public DtoContractType getContractTypeById(String id) {
        ContractType contractType = contractTypeRepository.findById(id).orElse(null);
        return contractType != null ? modelMapper.map(contractType, DtoContractType.class) : null;
    }

    @Override
    public DtoContractType getContractTypeByName(ContractEnumType contractEnumType) {
        return contractTypeRepository.getContractTypeByName(contractEnumType)
                .map(contractType -> modelMapper.map(contractType, DtoContractType.class))
                .orElse(null);
    }

    @Override
    public List<DtoContractType> getAllContractTypes() {
        return contractTypeRepository.findAll()
                .stream()
                .map(contractType -> modelMapper.map(contractType, DtoContractType.class))
                .toList();
    }
}
