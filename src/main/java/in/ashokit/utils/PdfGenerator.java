package in.ashokit.utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import in.ashokit.entity.CitizenEntity;
import in.ashokit.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class PdfGenerator {
    @Autowired
    private EmailService emailService;

    private static final BaseColor NAVY =
            new BaseColor(24, 52, 92);

    private static final BaseColor BLUE =
            new BaseColor(42, 100, 170);

    private static final BaseColor LIGHT_BLUE =
            new BaseColor(235, 243, 252);

    private static final BaseColor LIGHT_GRAY =
            new BaseColor(245, 247, 250);

    private static final Font TITLE_FONT =
            new Font(Font.FontFamily.HELVETICA, 20,
                    Font.BOLD, BaseColor.WHITE);

    private static final Font HEADER_FONT =
            new Font(Font.FontFamily.HELVETICA, 9,
                    Font.BOLD, BaseColor.WHITE);

    private static final Font NORMAL_FONT =
            new Font(Font.FontFamily.HELVETICA, 8,
                    Font.NORMAL, BaseColor.DARK_GRAY);

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public byte[] generatePdf(List<CitizenEntity> citizens) {

        try {
            ByteArrayOutputStream output =
                    new ByteArrayOutputStream();

            Document document = new Document(
                    PageSize.A4.rotate(), 25, 25, 35, 35);

            PdfWriter writer =
                    PdfWriter.getInstance(document, output);

            writer.setPageEvent(new PdfPageEventHelper() {
                @Override
                public void onEndPage(PdfWriter writer,
                                      Document document) {

                    PdfContentByte canvas =
                            writer.getDirectContent();

                    ColumnText.showTextAligned(
                            canvas,
                            Element.ALIGN_LEFT,
                            new Phrase("CITIZEN MANAGEMENT PORTAL",
                                    new Font(Font.FontFamily.HELVETICA,
                                            8, Font.BOLD, BLUE)),
                            document.left(),
                            20,
                            0
                    );

                    ColumnText.showTextAligned(
                            canvas,
                            Element.ALIGN_RIGHT,
                            new Phrase("Page " + writer.getPageNumber(),
                                    new Font(Font.FontFamily.HELVETICA,
                                            8, Font.NORMAL, BaseColor.GRAY)),
                            document.right(),
                            20,
                            0
                    );
                }
            });

            document.open();

            // TITLE HEADER
            PdfPTable header = new PdfPTable(1);
            header.setWidthPercentage(100);

            PdfPCell titleCell = new PdfPCell(
                    new Phrase("CITIZEN MANAGEMENT REPORT",
                            TITLE_FONT));

            titleCell.setBackgroundColor(NAVY);
            titleCell.setPadding(18);
            titleCell.setBorder(Rectangle.NO_BORDER);
            titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);

            header.addCell(titleCell);
            document.add(header);

            document.add(new Paragraph(" "));

            // REPORT DATE
            Paragraph reportDate = new Paragraph(
                    "Generated On: " + LocalDate.now().format(DATE_FORMAT),
                    new Font(Font.FontFamily.HELVETICA, 9,
                            Font.NORMAL, BaseColor.GRAY));

            reportDate.setAlignment(Element.ALIGN_RIGHT);
            document.add(reportDate);

            document.add(new Paragraph(" "));

            // SUMMARY
            int total = citizens.size();

            long approved = citizens.stream()
                    .filter(c -> "APPROVED".equalsIgnoreCase(c.getPlanStatus()))
                    .count();

            long denied = citizens.stream()
                    .filter(c -> "DENIED".equalsIgnoreCase(c.getPlanStatus()))
                    .count();

            long terminated = citizens.stream()
                    .filter(c -> "TERMINATED".equalsIgnoreCase(c.getPlanStatus()))
                    .count();

            PdfPTable summary = new PdfPTable(4);
            summary.setWidthPercentage(100);
            summary.setWidths(new float[]{1, 1, 1, 1});

            addSummaryCell(summary, "TOTAL CITIZENS", total);
            addSummaryCell(summary, "APPROVED", approved);
            addSummaryCell(summary, "DENIED", denied);
            addSummaryCell(summary, "TERMINATED", terminated);

            document.add(summary);

            document.add(new Paragraph(" "));

            // TABLE TITLE
            Paragraph tableTitle = new Paragraph(
                    "Citizen Details",
                    new Font(Font.FontFamily.HELVETICA, 13,
                            Font.BOLD, NAVY));

            tableTitle.setSpacingAfter(10);
            document.add(tableTitle);

            // CITIZEN TABLE
            PdfPTable table = new PdfPTable(8);
            table.setWidthPercentage(100);

            table.setWidths(new float[]{
                    0.6f, 1.5f, 1.2f, 1.2f,
                    0.9f, 1.1f, 1.1f, 1.2f
            });

            table.setHeaderRows(1);

            String[] columns = {
                    "ID", "Citizen Name", "Plan Name",
                    "Plan Status", "Gender", "Start Date",
                    "End Date", "Benefit Amount"
            };

            for (String column : columns) {
                PdfPCell cell = new PdfPCell(
                        new Phrase(column, HEADER_FONT));

                cell.setBackgroundColor(BLUE);
                cell.setPadding(8);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);

                table.addCell(cell);
            }

            // TABLE DATA
            boolean alternate = false;

            for (CitizenEntity citizen : citizens) {

                BaseColor rowColor =
                        alternate ? LIGHT_BLUE : LIGHT_GRAY;

                addDataCell(table, citizen.getCitizenId(), rowColor);
                addDataCell(table, citizen.getCitizenName(), rowColor);
                addDataCell(table, citizen.getPlanName(), rowColor);
                addDataCell(table, citizen.getPlanStatus(), rowColor);
                addDataCell(table, citizen.getGender(), rowColor);

                addDataCell(table, formatDate(citizen.getStartDate()), rowColor);
                addDataCell(table, formatDate(citizen.getEndDate()), rowColor);

                String amount = citizen.getBenefitAmount() == null
                        ? "-"
                        : String.format("Rs. %,.2f",
                        citizen.getBenefitAmount());

                addDataCell(table, amount, rowColor);

                alternate = !alternate;
            }

            document.add(table);

            document.add(new Paragraph(" "));
            Paragraph footerText = new Paragraph(
                    "This is a system-generated citizen report.",
                    new Font(Font.FontFamily.HELVETICA, 8,
                            Font.ITALIC, BaseColor.GRAY));

            footerText.setAlignment(Element.ALIGN_CENTER);
            document.add(footerText);

            document.close();

            return output.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("PDF generation failed", e);
        }
    }

    private void addSummaryCell(PdfPTable table,
                                String title, long value) {

        PdfPCell cell = new PdfPCell();

        cell.setBackgroundColor(LIGHT_BLUE);
        cell.setPadding(12);
        cell.setBorderColor(BaseColor.WHITE);

        Paragraph heading = new Paragraph(title,
                new Font(Font.FontFamily.HELVETICA, 8,
                        Font.BOLD, BLUE));

        Paragraph count = new Paragraph(String.valueOf(value),
                new Font(Font.FontFamily.HELVETICA, 18,
                        Font.BOLD, NAVY));

        heading.setAlignment(Element.ALIGN_CENTER);
        count.setAlignment(Element.ALIGN_CENTER);

        cell.addElement(heading);
        cell.addElement(count);

        table.addCell(cell);
    }

    private void addDataCell(PdfPTable table,
                             Object value, BaseColor color) {

        PdfPCell cell = new PdfPCell(
                new Phrase(value == null ? "-" : value.toString(),
                        NORMAL_FONT));

        cell.setBackgroundColor(color);
        cell.setPadding(7);
        cell.setBorderColor(BaseColor.WHITE);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);

        table.addCell(cell);
    }

    private String formatDate(LocalDate date) {
        return date == null ? "-" : date.format(DATE_FORMAT);
    }
    /////////////////////////
    // generateAndSendPdf
    public void generateAndSendPdf(List<CitizenEntity> citizens, String email)
            throws Exception {

        byte[] pdf = generatePdf(citizens);

        emailService.sendAttachment(
                email,
                "Citizen Report PDF",
                "Please find the citizen report attached.",
                pdf,
                "CitizenReport.pdf"
        );
    }
}
