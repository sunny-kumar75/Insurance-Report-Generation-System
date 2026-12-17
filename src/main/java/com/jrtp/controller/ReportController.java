
package com.jrtp.controller;

import com.jrtp.entity.CitizenPlan;
import com.jrtp.request.ServiceRequest;
import com.jrtp.service.ReportService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.util.List;

@Controller
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/excel")
    public void excelExport(HttpServletResponse response)
            throws IOException {

        response.setContentType("application/vnd.ms-excel");

        response.addHeader(
                "Content-Disposition",
                "attachment;filename=plans.xls"
        );

        reportService.exportExcel(response);
    }

    @GetMapping("/pdf")
    public void pdfExport(HttpServletResponse response)
            throws Exception {

        response.setContentType("application/pdf");

        response.addHeader(
                "Content-Disposition",
                "attachment;filename=plans.pdf"
        );

        reportService.exportPdf(response);
    }

    private void init(Model model) {

        model.addAttribute("search", new ServiceRequest());

        model.addAttribute("names",
                reportService.getPlanName());

        model.addAttribute("status",
                reportService.getPlaneStatus());
    }

    @PostMapping("/search")
    public String handleSearch(
            @ModelAttribute("search") ServiceRequest request,
            Model model) {

        System.out.println(request);

        List<CitizenPlan> plans =
                reportService.search(request);

        model.addAttribute("plans", plans);

        init(model);

        return "index";
    }

    @GetMapping("/")
    public String indexPage(Model model) {

        init(model);

        return "index";
    }
}
