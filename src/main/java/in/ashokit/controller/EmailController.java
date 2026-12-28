// Testing Email Functionality only


//package in.ashokit.controller;
//
//import in.ashokit.service.EmailService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//public class EmailController {
//
//    private final EmailService emailService;
//
//    public EmailController(EmailService emailService) {
//        this.emailService = emailService;
//    }
//
//    @GetMapping("/test-email")
//    public String testEmail(@RequestParam String to) {
//
//        emailService.sendEmail(
//                to,
//                "Citizen Management Portal",
//                "Hello! Your email configuration is working successfully."
//        );
//
//        return "Email sent successfully to " + to;
//    }
//}
//
