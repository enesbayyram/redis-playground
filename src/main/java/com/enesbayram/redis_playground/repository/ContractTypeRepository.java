package com.enesbayram.redis_playground.repository;

import com.enesbayram.redis_playground.model.ContractType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractTypeRepository extends JpaRepository<ContractType, String> {

}
