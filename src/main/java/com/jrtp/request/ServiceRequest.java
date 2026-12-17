package com.jrtp.request;

import lombok.Data;

import java.time.LocalDate;


@Data
public class ServiceRequest {

    private String planName;
    private String planeStatus;
    private String gender;
    private LocalDate startDate;
    private LocalDate endDate;

}
