package com.jsp.allocationjsp.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Entity
@Data
@Table(name= "Grant_Master")
public class GrantMaster {

    @Id
@GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "alt_key")
    private BigInteger altKey;
    @Column(name = "emp_id")
    private BigInteger empId;
    @Column(name = "frequency")
    private BigInteger frequency;
    @Column(name = "grant_number")
    private BigInteger grantNumber;
    @Column(name = "grant_date")
    private Date grantDate;


}
