package com.jrtp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@Table(name="citizen_plan_info")
public class CitizenPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer CitizenId;
    public String CitizenName;
    public String Gender;
    public String PlanName;
    public String PlanStatus;
    public LocalDate PlanStartDate;
    public LocalDate PlanEndDate;
    public Double BenefitAmount;
    public String DenialReason;
    public LocalDate TerminateDate;
    public String TerminationReason;

}
