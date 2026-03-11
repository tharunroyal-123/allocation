package com.jsp.allocationjsp.entity;



import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Entity
@Data
@Table(name="Allocation_Entity")
public class AllocationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="alt_key")
    private BigInteger altKet;
    @Column(name ="grant_id")
    private BigInteger grantId;
    @Column(name ="allocation_number")
    private Double allocationNumber;
    @Column(name ="planned_allocation_date")
    private Date plannedAllocationDate;
    @Column(name= "allocation_year")
    private Integer allocationYear;
    @Column(name ="status" )
    private String status;
    @Column(name ="create_date")
    private Date createDate=new Date();
    @Column(name ="modified_date")
    private Date modifiedDate;



}
