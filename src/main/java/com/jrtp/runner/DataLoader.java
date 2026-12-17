package com.jrtp.runner;

import com.jrtp.entity.CitizenPlan;
import com.jrtp.repo.CitizenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements ApplicationRunner {

    @Autowired
    private CitizenRepo repo;

    @Override
    public void run(ApplicationArguments args) throws Exception {


        // Delete all old records
        repo.deleteAll();

        // For Cash
        CitizenPlan c1 = new CitizenPlan();
        c1.setCitizenName("Animesh");
        c1.setGender("Male");
        c1.setPlanName("Cash");
        c1.setPlanStatus("Approved");
        c1.setPlanStartDate(LocalDate.now());
        c1.setPlanEndDate(LocalDate.now().plusMonths(6));
        c1.setBenefitAmount(5000.00);

        CitizenPlan c2 = new CitizenPlan();
        c2.setCitizenName("Sunny");
        c2.setGender("Male");
        c2.setPlanName("Cash");
        c2.setPlanStatus("Denied");
        c2.setDenialReason("Rental Income");

        CitizenPlan c3 = new CitizenPlan();
        c3.setCitizenName("Smith");
        c3.setGender("Male");
        c3.setPlanName("Cash");
        c3.setPlanStatus("Terminate");
        c3.setPlanStartDate(LocalDate.now().minusMonths(4));
        c3.setPlanEndDate(LocalDate.now().plusMonths(6));
        c3.setBenefitAmount(5000.00);
        c3.setTerminateDate(LocalDate.now());
        c3.setTerminationReason("Gov. Job");


        // For Food

        CitizenPlan c4 = new CitizenPlan();
        c4.setCitizenName("David");
        c4.setGender("Male");
        c4.setPlanName("Food");
        c4.setPlanStatus("Approved");
        c4.setPlanStartDate(LocalDate.now());
        c4.setPlanEndDate(LocalDate.now().plusMonths(6));
        c4.setBenefitAmount(3000.00);

        CitizenPlan c5 = new CitizenPlan();
        c5.setCitizenName("Mike");
        c5.setGender("Male");
        c5.setPlanName("Food");
        c5.setPlanStatus("Denied");
        c5.setDenialReason("Property Income");

        CitizenPlan c6 = new CitizenPlan();
        c6.setCitizenName("neha");
        c6.setGender("Fe-male");
        c6.setPlanName("Food");
        c6.setPlanStatus("Terminate");
        c6.setPlanStartDate(LocalDate.now().minusMonths(4));
        c6.setPlanEndDate(LocalDate.now().plusMonths(6));
        c6.setBenefitAmount(5000.00);
        c6.setTerminateDate(LocalDate.now());
        c6.setTerminationReason("Gov. Job");

        //Medical Plan Data

        CitizenPlan c7 = new CitizenPlan();
        c7.setCitizenName("Nitin");
        c7.setGender("Male");
        c7.setPlanName("Medical");
        c7.setPlanStatus("Approved");
        c7.setPlanStartDate(LocalDate.now());
        c7.setPlanEndDate(LocalDate.now().plusMonths(6));
        c7.setBenefitAmount(9000.00);

        CitizenPlan c8 = new CitizenPlan();
        c8.setCitizenName("Ekansh");
        c8.setGender("Male");
        c8.setPlanName("Medical");
        c8.setPlanStatus("Denied");
        c8.setDenialReason("Rental Income");

        CitizenPlan c9 = new CitizenPlan();
        c9.setCitizenName("Neha");
        c9.setGender("Fe-male");
        c9.setPlanName("Cash");
        c9.setPlanStatus("Terminate");
        c9.setPlanStartDate(LocalDate.now().minusMonths(4));
        c9.setPlanEndDate(LocalDate.now().plusMonths(6));
        c9.setBenefitAmount(5000.00);
        c9.setTerminateDate(LocalDate.now());
        c9.setTerminationReason("Private. Job");


        //Employment Plan Data

        CitizenPlan c10 = new CitizenPlan();
        c10.setCitizenName("Pankaj");
        c10.setGender("Male");
        c10.setPlanName("Employment");
        c10.setPlanStatus("Approved");
        c10.setPlanStartDate(LocalDate.now());
        c10.setPlanEndDate(LocalDate.now().plusMonths(6));
        c10.setBenefitAmount(5000.00);

        CitizenPlan c11 = new CitizenPlan();
        c11.setCitizenName("Sejal");
        c11.setGender("Fe-male");
        c11.setPlanName("Employmnet");
        c11.setPlanStatus("Denied");
        c11.setDenialReason("House Income");

        CitizenPlan c12 = new CitizenPlan();
        c12.setCitizenName("Kritika");
        c12.setGender("Fe-Male");
        c12.setPlanName("Cash");
        c12.setPlanStatus("Terminate");
        c12.setPlanStartDate(LocalDate.now().minusMonths(4));
        c12.setPlanEndDate(LocalDate.now().plusMonths(6));
        c12.setBenefitAmount(5000.00);
        c12.setTerminateDate(LocalDate.now());
        c12.setTerminationReason("Gov. Job");


        // Additional Cash Plan Data

        CitizenPlan c13 = new CitizenPlan();
        c13.setCitizenName("Amit");
        c13.setGender("Male");
        c13.setPlanName("Cash");
        c13.setPlanStatus("Approved");
        c13.setPlanStartDate(LocalDate.now());
        c13.setPlanEndDate(LocalDate.now().plusMonths(6));
        c13.setBenefitAmount(6000.00);

        CitizenPlan c14 = new CitizenPlan();
        c14.setCitizenName("Priya");
        c14.setGender("Female");
        c14.setPlanName("Cash");
        c14.setPlanStatus("Denied");
        c14.setDenialReason("Income Criteria");

        CitizenPlan c15 = new CitizenPlan();
        c15.setCitizenName("Rohit");
        c15.setGender("Male");
        c15.setPlanName("Cash");
        c15.setPlanStatus("Terminate");
        c15.setPlanStartDate(LocalDate.now().minusMonths(3));
        c15.setPlanEndDate(LocalDate.now().plusMonths(6));
        c15.setBenefitAmount(5500.00);
        c15.setTerminateDate(LocalDate.now());
        c15.setTerminationReason("Private Job");

        CitizenPlan c16 = new CitizenPlan();
        c16.setCitizenName("Pooja");
        c16.setGender("Female");
        c16.setPlanName("Cash");
        c16.setPlanStatus("Approved");
        c16.setPlanStartDate(LocalDate.now());
        c16.setPlanEndDate(LocalDate.now().plusMonths(6));
        c16.setBenefitAmount(4500.00);

        CitizenPlan c17 = new CitizenPlan();
        c17.setCitizenName("Vikash");
        c17.setGender("Male");
        c17.setPlanName("Cash");
        c17.setPlanStatus("Denied");
        c17.setDenialReason("Property Income");

        CitizenPlan c18 = new CitizenPlan();
        c18.setCitizenName("Anjali");
        c18.setGender("Female");
        c18.setPlanName("Cash");
        c18.setPlanStatus("Terminate");
        c18.setPlanStartDate(LocalDate.now().minusMonths(2));
        c18.setPlanEndDate(LocalDate.now().plusMonths(6));
        c18.setBenefitAmount(5000.00);
        c18.setTerminateDate(LocalDate.now());
        c18.setTerminationReason("Government Job");


        // Additional Food Plan Data

        CitizenPlan c19 = new CitizenPlan();
        c19.setCitizenName("Karan");
        c19.setGender("Male");
        c19.setPlanName("Food");
        c19.setPlanStatus("Approved");
        c19.setPlanStartDate(LocalDate.now());
        c19.setPlanEndDate(LocalDate.now().plusMonths(6));
        c19.setBenefitAmount(3500.00);

        CitizenPlan c20 = new CitizenPlan();
        c20.setCitizenName("Riya");
        c20.setGender("Female");
        c20.setPlanName("Food");
        c20.setPlanStatus("Denied");
        c20.setDenialReason("Family Income");

        CitizenPlan c21 = new CitizenPlan();
        c21.setCitizenName("Sandeep");
        c21.setGender("Male");
        c21.setPlanName("Food");
        c21.setPlanStatus("Terminate");
        c21.setPlanStartDate(LocalDate.now().minusMonths(4));
        c21.setPlanEndDate(LocalDate.now().plusMonths(6));
        c21.setBenefitAmount(3000.00);
        c21.setTerminateDate(LocalDate.now());
        c21.setTerminationReason("Private Job");

        CitizenPlan c22 = new CitizenPlan();
        c22.setCitizenName("Kavita");
        c22.setGender("Female");
        c22.setPlanName("Food");
        c22.setPlanStatus("Approved");
        c22.setPlanStartDate(LocalDate.now());
        c22.setPlanEndDate(LocalDate.now().plusMonths(6));
        c22.setBenefitAmount(4000.00);

        CitizenPlan c23 = new CitizenPlan();
        c23.setCitizenName("Manish");
        c23.setGender("Male");
        c23.setPlanName("Food");
        c23.setPlanStatus("Denied");
        c23.setDenialReason("Rental Income");

        CitizenPlan c24 = new CitizenPlan();
        c24.setCitizenName("Shreya");
        c24.setGender("Female");
        c24.setPlanName("Food");
        c24.setPlanStatus("Terminate");
        c24.setPlanStartDate(LocalDate.now().minusMonths(3));
        c24.setPlanEndDate(LocalDate.now().plusMonths(6));
        c24.setBenefitAmount(3500.00);
        c24.setTerminateDate(LocalDate.now());
        c24.setTerminationReason("Government Job");


        // Additional Medical Plan Data

        CitizenPlan c25 = new CitizenPlan();
        c25.setCitizenName("Arjun");
        c25.setGender("Male");
        c25.setPlanName("Medical");
        c25.setPlanStatus("Approved");
        c25.setPlanStartDate(LocalDate.now());
        c25.setPlanEndDate(LocalDate.now().plusMonths(6));
        c25.setBenefitAmount(10000.00);

        CitizenPlan c26 = new CitizenPlan();
        c26.setCitizenName("Divya");
        c26.setGender("Female");
        c26.setPlanName("Medical");
        c26.setPlanStatus("Denied");
        c26.setDenialReason("Income Criteria");

        CitizenPlan c27 = new CitizenPlan();
        c27.setCitizenName("Varun");
        c27.setGender("Male");
        c27.setPlanName("Medical");
        c27.setPlanStatus("Terminate");
        c27.setPlanStartDate(LocalDate.now().minusMonths(4));
        c27.setPlanEndDate(LocalDate.now().plusMonths(6));
        c27.setBenefitAmount(8500.00);
        c27.setTerminateDate(LocalDate.now());
        c27.setTerminationReason("Government Job");

        CitizenPlan c28 = new CitizenPlan();
        c28.setCitizenName("Meera");
        c28.setGender("Female");
        c28.setPlanName("Medical");
        c28.setPlanStatus("Approved");
        c28.setPlanStartDate(LocalDate.now());
        c28.setPlanEndDate(LocalDate.now().plusMonths(6));
        c28.setBenefitAmount(9500.00);

        CitizenPlan c29 = new CitizenPlan();
        c29.setCitizenName("Akash");
        c29.setGender("Male");
        c29.setPlanName("Medical");
        c29.setPlanStatus("Denied");
        c29.setDenialReason("Property Income");

        CitizenPlan c30 = new CitizenPlan();
        c30.setCitizenName("Sneha");
        c30.setGender("Female");
        c30.setPlanName("Medical");
        c30.setPlanStatus("Terminate");
        c30.setPlanStartDate(LocalDate.now().minusMonths(2));
        c30.setPlanEndDate(LocalDate.now().plusMonths(6));
        c30.setBenefitAmount(9000.00);
        c30.setTerminateDate(LocalDate.now());
        c30.setTerminationReason("Private Job");


        // Additional Employment Plan Data

        CitizenPlan c31 = new CitizenPlan();
        c31.setCitizenName("Varsha");
        c31.setGender("Female");
        c31.setPlanName("Employment");
        c31.setPlanStatus("Approved");
        c31.setPlanStartDate(LocalDate.now());
        c31.setPlanEndDate(LocalDate.now().plusMonths(6));
        c31.setBenefitAmount(7000.00);

        CitizenPlan c32 = new CitizenPlan();
        c32.setCitizenName("Deepak");
        c32.setGender("Male");
        c32.setPlanName("Employment");
        c32.setPlanStatus("Denied");
        c32.setDenialReason("House Income");

        CitizenPlan c33 = new CitizenPlan();
        c33.setCitizenName("Nisha");
        c33.setGender("Female");
        c33.setPlanName("Employment");
        c33.setPlanStatus("Terminate");
        c33.setPlanStartDate(LocalDate.now().minusMonths(3));
        c33.setPlanEndDate(LocalDate.now().plusMonths(6));
        c33.setBenefitAmount(6500.00);
        c33.setTerminateDate(LocalDate.now());
        c33.setTerminationReason("Government Job");

        CitizenPlan c34 = new CitizenPlan();
        c34.setCitizenName("Rahul Sharma");
        c34.setGender("Male");
        c34.setPlanName("Employment");
        c34.setPlanStatus("Approved");
        c34.setPlanStartDate(LocalDate.now());
        c34.setPlanEndDate(LocalDate.now().plusMonths(6));
        c34.setBenefitAmount(7500.00);

        CitizenPlan c35 = new CitizenPlan();
        c35.setCitizenName("Swati");
        c35.setGender("Female");
        c35.setPlanName("Employment");
        c35.setPlanStatus("Denied");
        c35.setDenialReason("Rental Income");

        CitizenPlan c36 = new CitizenPlan();
        c36.setCitizenName("Mohit");
        c36.setGender("Male");
        c36.setPlanName("Employment");
        c36.setPlanStatus("Terminate");
        c36.setPlanStartDate(LocalDate.now().minusMonths(4));
        c36.setPlanEndDate(LocalDate.now().plusMonths(6));
        c36.setBenefitAmount(7000.00);
        c36.setTerminateDate(LocalDate.now());
        c36.setTerminationReason("Private Job");


        List<CitizenPlan> list = Arrays.asList(
                c1,c2,c3,c4,c5,c6,c7,c7,c8,c9,c10,c11,c12,
                c13, c14, c15, c16, c17, c18,
                c19, c20, c21, c22, c23, c24,
                c25, c26, c27, c28, c29, c30,
                c31, c32, c33, c34, c35, c36
        );

        repo.saveAll(list);




    }
}
