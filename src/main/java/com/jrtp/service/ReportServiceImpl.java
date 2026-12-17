
package com.jrtp.service;

import com.jrtp.entity.CitizenPlan;
import com.jrtp.repo.CitizenRepo;
import com.jrtp.request.ServiceRequest;
import com.jrtp.utils.EmailUtils;
import com.jrtp.utils.ExcelGen;
import com.jrtp.utils.PdfGen;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private CitizenRepo citizenRepo;

    @Autowired
    private ExcelGen excelGen;

    @Autowired
    private PdfGen pdfGen;

    @Autowired
    private EmailUtils emailUtils;

    @Override
    public List<String> getPlanName() {
        return citizenRepo.getPlanName();
    }

    @Override
    public List<String> getPlaneStatus() {
        return citizenRepo.getPlanStatus();
    }

    @Override
    public List<CitizenPlan> search(ServiceRequest request) {

        CitizenPlan entity = new CitizenPlan();

        if (request.getPlanName() != null &&
                !request.getPlanName().isEmpty()) {
            entity.setPlanName(request.getPlanName());
        }

        if (request.getPlaneStatus() != null &&
                !request.getPlaneStatus().isEmpty()) {
            entity.setPlanStatus(request.getPlaneStatus());
        }

        if (request.getGender() != null &&
                !request.getGender().isEmpty()) {
            entity.setGender(request.getGender());
        }

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreNullValues()
                .withIgnoreCase();

        Example<CitizenPlan> example = Example.of(entity, matcher);

        List<CitizenPlan> plans = citizenRepo.findAll(example);

        if (request.getStartDate() != null) {
            plans = plans.stream()
                    .filter(plan -> plan.getPlanStartDate() != null &&
                            !plan.getPlanStartDate()
                                    .isBefore(request.getStartDate()))
                    .collect(Collectors.toList());
        }

        if (request.getEndDate() != null) {
            plans = plans.stream()
                    .filter(plan -> plan.getPlanEndDate() != null &&
                            !plan.getPlanEndDate()
                                    .isAfter(request.getEndDate()))
                    .collect(Collectors.toList());
        }

        return plans;
    }

    @Override
    public boolean exportExcel(HttpServletResponse response) throws IOException {

        List<CitizenPlan> plans = citizenRepo.findAll();

        excelGen.generate(response, plans);

        return true;
    }

    @Override
    public boolean exportPdf(HttpServletResponse response) throws Exception {

        List<CitizenPlan> plans = citizenRepo.findAll();

        File file = File.createTempFile("CitizenPlans-", ".pdf");

        try {


            pdfGen.generate(plans, file);


            String subject = "Citizen Plan Report";

            String body = "<h1>Citizen Plan Report</h1>" + "<p>Please find the attached Citizen Plan PDF Report.</p>";
            String to = "sunnykrcpr619@gmail.com";


            boolean status = emailUtils.sendEmail(subject, body, to, file);


            response.setContentType("application/pdf");

            response.addHeader("Content-Disposition", "attachment;filename=Plans.pdf"
            );

            Files.copy(file.toPath(), response.getOutputStream());

            response.getOutputStream().flush();

            return status;

        } finally {
            Files.deleteIfExists(file.toPath());
        }
    }
}
