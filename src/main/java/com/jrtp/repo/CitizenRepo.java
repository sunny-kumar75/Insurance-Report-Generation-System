package com.jrtp.repo;

import com.jrtp.entity.CitizenPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CitizenRepo
        extends JpaRepository<CitizenPlan,Integer> {

    @Query("select distinct (PlanName) from CitizenPlan")
    public List<String> getPlanName();

    @Query("select distinct (PlanStatus) from CitizenPlan")
    public List<String> getPlanStatus();




}
