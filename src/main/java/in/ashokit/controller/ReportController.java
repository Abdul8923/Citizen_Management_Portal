
package in.ashokit.controller;

import in.ashokit.binding.SearchRequest;
import in.ashokit.entity.CitizenEntity;
import in.ashokit.service.ReportServiceImpl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Controller
public class ReportController {
    // Contructor Injection
    private final ReportServiceImpl service;


    public ReportController(ReportServiceImpl service) {
        this.service = service;}


    // Load Index Search Page
    //@param model
    //@return String
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("searchRequest", new SearchRequest());
        loadDropdowns(model);

        return "index";
    }

    // Search Citizens
    @GetMapping("/search")
    public String search(SearchRequest req, Model model) {
        List<CitizenEntity> citizens = service.search(req);
        model.addAttribute("searchRequest", req);
        model.addAttribute("citizens",citizens );
        model.addAttribute("planNames", service.getPlanNames());
        model.addAttribute("planStatuses", service.getPlanStatuses());

        if (citizens.isEmpty()) {
            model.addAttribute("msg", "No Records Found!");
        }

        loadDropdowns(model);

        return "index";
    }

    // Send PDF Email
    @PostMapping("/send-pdf")
    public String sendPdf(
            SearchRequest req,
            @RequestParam("email") String email,
            Model model) {

        boolean status = service.exportPdf(req, email);

        if (status) {
            model.addAttribute("msg", "PDF sent successfully!");
        } else {
            model.addAttribute("err", "PDF sending failed!");
        }

        model.addAttribute("searchRequest", req);
        model.addAttribute("citizens", service.search(req));
        model.addAttribute("email", email);

        loadDropdowns(model);

        return "index";
    }

    // Send Excel Email
    @PostMapping("/send-excel")
    public String sendExcel(
            SearchRequest req,
            @RequestParam("email") String email,
            Model model) {

        boolean status = service.exportExcel(req, email);

        if (status) {
            model.addAttribute("msg", "Excel sent successfully!");
        } else {
            model.addAttribute("err", "Excel sending failed!");
        }

        model.addAttribute("searchRequest", req);
        model.addAttribute("citizens", service.search(req));
        model.addAttribute("email", email);

        loadDropdowns(model);

        return "index";
    }
    // Downlaad pdf
    @PostMapping("/download-pdf")
    public ResponseEntity<byte[]> downloadPdf(SearchRequest req) {

        byte[] pdf = service.downloadPdf(req);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=CitizenReport.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    //Download Excel
    @PostMapping("/download-excel")
    public ResponseEntity<byte[]> downloadExcel(SearchRequest req) {

        byte[] excel = service.downloadExcel(req);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=CitizenReport.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excel);
    }

    // Load Dropdown Values
    public void loadDropdowns(Model model) {
        model.addAttribute("planNames", service.getPlanNames());
        model.addAttribute("planStatuses", service.getPlanStatuses());
    }
}
