
package com.jrtp.utils;

import com.jrtp.entity.CitizenPlan;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class ExcelGen {

    public void generate(HttpServletResponse response,
                         List<CitizenPlan> records) throws IOException {

        //List<CitizenPlan> records = citizenRepo.findAll();

        Workbook workbook = new HSSFWorkbook();

        Sheet sheet = workbook.createSheet("Citizen Plan Data");

        Row headerRow = sheet.createRow(0);

        headerRow.createCell(0).setCellValue("Citizen ID");
        headerRow.createCell(1).setCellValue("Citizen Name");
        headerRow.createCell(2).setCellValue("Gender");
        headerRow.createCell(3).setCellValue("Plan Name");
        headerRow.createCell(4).setCellValue("Start Date");
        headerRow.createCell(5).setCellValue("End Date");
        headerRow.createCell(6).setCellValue("Benefit Amount");

        int dataRowIndex = 1;

        for (CitizenPlan plan : records) {

            Row dataRow = sheet.createRow(dataRowIndex);

            dataRow.createCell(0).setCellValue(plan.getCitizenId());
            dataRow.createCell(1).setCellValue(plan.getCitizenName());
            dataRow.createCell(2).setCellValue(plan.getGender());
            dataRow.createCell(3).setCellValue(plan.getPlanName());

            if (plan.getPlanStartDate() != null) {
                dataRow.createCell(4)
                        .setCellValue(plan.getPlanStartDate().toString());
            } else {
                dataRow.createCell(4).setCellValue("N/A");
            }

            if (plan.getPlanEndDate() != null) {
                dataRow.createCell(5)
                        .setCellValue(plan.getPlanEndDate().toString());
            } else {
                dataRow.createCell(5).setCellValue("N/A");
            }

            if (plan.getBenefitAmount() != null) {
                dataRow.createCell(6)
                        .setCellValue(plan.getBenefitAmount());
            } else {
                dataRow.createCell(6).setCellValue("N/A");
            }

            dataRowIndex++;
        }

        ServletOutputStream outputStream = response.getOutputStream();

        workbook.write(outputStream);
        outputStream.flush();
        workbook.close();
    }
}
