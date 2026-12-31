package com.enesbayram.redis_playground.model;

import com.enesbayram.redis_playground.enums.ContractEnumType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "contract_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContractType extends BaseEntity {

    @Column(name = "name", nullable = false)
    @Enumerated(EnumType.STRING)
    private ContractEnumType name;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;
}
