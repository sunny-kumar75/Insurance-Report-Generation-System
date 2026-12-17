
package com.jrtp.utils;

import com.jrtp.entity.CitizenPlan;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

@Component
public class PdfGen {

    public void generate(List<CitizenPlan> plans, File file) throws Exception {

        Document document = new Document(PageSize.A4.rotate());

        PdfWriter.getInstance(document, new FileOutputStream(file));

        document.open();

        Font titleFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD,
                20
        );

        Font headerFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD,
                10
        );

        Font dataFont = FontFactory.getFont(
                FontFactory.HELVETICA,
                9
        );

        Paragraph paragraph = new Paragraph(
                "Citizen Plan Info",
                titleFont
        );

        paragraph.setAlignment(Element.ALIGN_CENTER);
        paragraph.setSpacingAfter(20);

        document.add(paragraph);

        PdfPTable table = new PdfPTable(8);

        table.setWidthPercentage(100);

        table.setWidths(new float[]{
                1.2f, 2.2f, 1.2f, 1.8f,
                1.8f, 2.0f, 1.8f, 1.8f
        });

        table.addCell(createHeaderCell("Citizen ID", headerFont));
        table.addCell(createHeaderCell("Citizen Name", headerFont));
        table.addCell(createHeaderCell("Gender", headerFont));
        table.addCell(createHeaderCell("Plan Name", headerFont));
        table.addCell(createHeaderCell("Plan Status", headerFont));
        table.addCell(createHeaderCell("Benefit Amount", headerFont));
        table.addCell(createHeaderCell("Start Date", headerFont));
        table.addCell(createHeaderCell("End Date", headerFont));

        for (CitizenPlan plan : plans) {

            table.addCell(createDataCell(
                    String.valueOf(plan.getCitizenId()), dataFont));

            table.addCell(createDataCell(
                    plan.getCitizenName(), dataFont));

            table.addCell(createDataCell(
                    plan.getGender(), dataFont));

            table.addCell(createDataCell(
                    plan.getPlanName(), dataFont));

            table.addCell(createDataCell(
                    plan.getPlanStatus(), dataFont));

            // Benefit Amount
            if (plan.getBenefitAmount() != null) {
                table.addCell(createDataCell(
                        String.valueOf(plan.getBenefitAmount()), dataFont));
            } else {
                table.addCell(createDataCell("N/A", dataFont));
            }

            // Start Date
            if (plan.getPlanStartDate() != null) {
                table.addCell(createDataCell(
                        plan.getPlanStartDate().toString(), dataFont));
            } else {
                table.addCell(createDataCell("N/A", dataFont));
            }

            // End Date
            if (plan.getPlanEndDate() != null) {
                table.addCell(createDataCell(
                        plan.getPlanEndDate().toString(), dataFont));
            } else {
                table.addCell(createDataCell("N/A", dataFont));
            }
        }

        document.add(table);

        document.close();
    }

    private PdfPCell createHeaderCell(String value, Font font) {

        PdfPCell cell = new PdfPCell(
                new Phrase(value, font)
        );

        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(8);

        return cell;
    }

    private PdfPCell createDataCell(String value, Font font) {

        PdfPCell cell = new PdfPCell(
                new Phrase(value != null ? value : "N/A", font)
        );

        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setPadding(7);

        return cell;
    }
}
