package com.enesbayram.redis_playground.dto;

import com.enesbayram.redis_playground.enums.ContractEnumType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoContractType extends DtoEntityModel {

    private ContractEnumType name;

    private Boolean isActive;

}
