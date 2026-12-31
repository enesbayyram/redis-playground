package com.enesbayram.redis_playground.repository;

import com.enesbayram.redis_playground.enums.ContractEnumType;
import com.enesbayram.redis_playground.model.ContractType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContractTypeRepository extends JpaRepository<ContractType, String> {

    @Query(value = "SELECT ct FROM ContractType ct WHERE ct.name = :contractEnumType")
    Optional<ContractType> getContractTypeByName(ContractEnumType contractEnumType);

}
