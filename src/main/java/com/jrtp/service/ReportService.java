
package com.jrtp.service;

import com.jrtp.entity.CitizenPlan;
import com.jrtp.request.ServiceRequest;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public interface ReportService {

    List<String> getPlanName();

    List<String> getPlaneStatus();

    List<CitizenPlan> search(ServiceRequest request);

    boolean exportExcel(HttpServletResponse response) throws IOException;

    boolean exportPdf(HttpServletResponse response) throws Exception;
}
