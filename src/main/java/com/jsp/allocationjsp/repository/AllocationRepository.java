package com.jsp.allocationjsp.repository;

import com.jsp.allocationjsp.entity.AllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface AllocationRepository extends JpaRepository<AllocationEntity, BigInteger> {
}
