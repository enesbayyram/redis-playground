package com.enesbayram.redis_playground.controller.impl;

import com.enesbayram.redis_playground.controller.IRestContractTypeController;
import com.enesbayram.redis_playground.dto.DtoContractType;
import com.enesbayram.redis_playground.dto.iu.DtoContractTypeIU;
import com.enesbayram.redis_playground.service.IContractTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/contract-types")
public class RestContractTypeControllerImpl implements IRestContractTypeController {

    private final IContractTypeService contractTypeService;

    @PostMapping("/save")
    @Override
    public ResponseEntity<DtoContractType> saveContractType(@Validated @RequestBody DtoContractTypeIU dtoContractTypeIU) {
        return ResponseEntity.ok(contractTypeService.saveContractType(dtoContractTypeIU));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<DtoContractType> getContractTypeById(@PathVariable String id) {
        return ResponseEntity.ok(contractTypeService.getContractTypeById(id));
    }

    @GetMapping("/all")
    @Override
    public ResponseEntity<List<DtoContractType>> getAllContractTypes() {
        return ResponseEntity.ok(contractTypeService.getAllContractTypes());
    }
}
