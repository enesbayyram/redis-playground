package com.enesbayram.redis_playground.dto.iu;

import com.enesbayram.redis_playground.enums.ContractEnumType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoContractTypeIU {

    private ContractEnumType name;

    private Boolean isActive;
}
