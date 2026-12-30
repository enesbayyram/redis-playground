package com.enesbayram.redis_playground.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoContractType extends DtoEntityModel {

    private String name;

    private Boolean isActive;

}
