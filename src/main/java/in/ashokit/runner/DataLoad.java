//
//package in.ashokit.runner;
//
//import in.ashokit.entity.CitizenEntity;
//import in.ashokit.repository.CitizenRepository;
//import jakarta.annotation.PostConstruct;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//@Component
//public class DataLoad {
//
//    @Autowired
//    private CitizenRepository repository;
//
//    @PostConstruct
//    public void loadData() {
//
//        // Delete all existing records
//        repository.deleteAll();
//
//        List<CitizenEntity> citizens = new ArrayList<>();
//        LocalDate today = LocalDate.now();
//
//        // ==========================================
//        // CASH PLAN - 4 RECORDS
//        // ==========================================
//
//        CitizenEntity c1 = new CitizenEntity();
//        c1.setCitizenName("Rahul");
//        c1.setGender("MALE");
//        c1.setPlanName("CASH");
//        c1.setPlanStatus("APPROVED");
//        c1.setStartDate(today);
//        c1.setEndDate(today.plusMonths(6));
//        c1.setBenefitAmount(5000.0);
//        citizens.add(c1);
//
//        CitizenEntity c2 = new CitizenEntity();
//        c2.setCitizenName("Sneha");
//        c2.setGender("FEMALE");
//        c2.setPlanName("CASH");
//        c2.setPlanStatus("TERMINATED");
//        c2.setStartDate(today.minusMonths(4));
//        c2.setEndDate(today.plusMonths(2));
//        c2.setBenefitAmount(4000.0);
//        c2.setTerminateDate(today.minusMonths(2));
//        c2.setTerminationReason("Citizen income increased");
//        citizens.add(c2);
//
//        CitizenEntity c3 = new CitizenEntity();
//        c3.setCitizenName("Rohit");
//        c3.setGender("MALE");
//        c3.setPlanName("CASH");
//        c3.setPlanStatus("DENIED");
//        c3.setStartDate(today.minusMonths(2));
//        c3.setEndDate(today.plusMonths(4));
//        c3.setDenialReason("Incomplete documents");
//        citizens.add(c3);
//
//        CitizenEntity c4 = new CitizenEntity();
//        c4.setCitizenName("Neha");
//        c4.setGender("FEMALE");
//        c4.setPlanName("CASH");
//        c4.setPlanStatus("APPROVED");
//        c4.setStartDate(today);
//        c4.setEndDate(today.plusMonths(6));
//        c4.setBenefitAmount(4500.0);
//        citizens.add(c4);
//
//        // ==========================================
//        // FOOD PLAN - 4 RECORDS
//        // ==========================================
//
//        CitizenEntity c5 = new CitizenEntity();
//        c5.setCitizenName("Priya");
//        c5.setGender("FEMALE");
//        c5.setPlanName("FOOD");
//        c5.setPlanStatus("APPROVED");
//        c5.setStartDate(today.minusMonths(2));
//        c5.setEndDate(today.plusMonths(4));
//        c5.setBenefitAmount(7500.0);
//        citizens.add(c5);
//
//        CitizenEntity c6 = new CitizenEntity();
//        c6.setCitizenName("Vikram");
//        c6.setGender("MALE");
//        c6.setPlanName("FOOD");
//        c6.setPlanStatus("APPROVED");
//        c6.setStartDate(today.minusMonths(3));
//        c6.setEndDate(today.plusMonths(3));
//        c6.setBenefitAmount(8500.0);
//        citizens.add(c6);
//
//        CitizenEntity c7 = new CitizenEntity();
//        c7.setCitizenName("Kavita");
//        c7.setGender("FEMALE");
//        c7.setPlanName("FOOD");
//        c7.setPlanStatus("TERMINATED");
//        c7.setStartDate(today.minusMonths(5));
//        c7.setEndDate(today.plusMonths(1));
//        c7.setBenefitAmount(7000.0);
//        c7.setTerminateDate(today.minusMonths(3));
//        c7.setTerminationReason("Child no longer eligible");
//        citizens.add(c7);
//
//        CitizenEntity c8 = new CitizenEntity();
//        c8.setCitizenName("Suresh");
//        c8.setGender("MALE");
//        c8.setPlanName("FOOD");
//        c8.setPlanStatus("DENIED");
//        c8.setStartDate(today.minusMonths(3));
//        c8.setEndDate(today.plusMonths(3));
//        c8.setDenialReason("Invalid application details");
//        citizens.add(c8);
//
//        // ==========================================
//        // MEDICAL PLAN - 4 RECORDS
//        // ==========================================
//
//        CitizenEntity c9 = new CitizenEntity();
//        c9.setCitizenName("Amit");
//        c9.setGender("MALE");
//        c9.setPlanName("MEDICAL");
//        c9.setPlanStatus("DENIED");
//        c9.setStartDate(today.minusMonths(1));
//        c9.setEndDate(today.plusMonths(5));
//        c9.setDenialReason("Income exceeds eligibility limit");
//        citizens.add(c9);
//
//        CitizenEntity c10 = new CitizenEntity();
//        c10.setCitizenName("Anjali");
//        c10.setGender("FEMALE");
//        c10.setPlanName("MEDICAL");
//        c10.setPlanStatus("APPROVED");
//        c10.setStartDate(today);
//        c10.setEndDate(today.plusMonths(6));
//        c10.setBenefitAmount(6000.0);
//        citizens.add(c10);
//
//        CitizenEntity c11 = new CitizenEntity();
//        c11.setCitizenName("Arjun");
//        c11.setGender("MALE");
//        c11.setPlanName("MEDICAL");
//        c11.setPlanStatus("APPROVED");
//        c11.setStartDate(today.minusMonths(1));
//        c11.setEndDate(today.plusMonths(5));
//        c11.setBenefitAmount(9500.0);
//        citizens.add(c11);
//
//        CitizenEntity c12 = new CitizenEntity();
//        c12.setCitizenName("Pooja");
//        c12.setGender("FEMALE");
//        c12.setPlanName("MEDICAL");
//        c12.setPlanStatus("TERMINATED");
//        c12.setStartDate(today.minusMonths(6));
//        c12.setEndDate(today);
//        c12.setBenefitAmount(8000.0);
//        c12.setTerminateDate(today.minusMonths(2));
//        c12.setTerminationReason("Duplicate enrollment");
//        citizens.add(c12);
//
//        // ==========================================
//        // EMPLOYMENT PLAN - 4 RECORDS
//        // ==========================================
//
//        CitizenEntity c13 = new CitizenEntity();
//        c13.setCitizenName("Nitin");
//        c13.setGender("MALE");
//        c13.setPlanName("EMPLOYMENT");
//        c13.setPlanStatus("APPROVED");
//        c13.setStartDate(today.minusMonths(1));
//        c13.setEndDate(today.plusMonths(5));
//        c13.setBenefitAmount(11000.0);
//        citizens.add(c13);
//
//        CitizenEntity c14 = new CitizenEntity();
//        c14.setCitizenName("Ayesha");
//        c14.setGender("FEMALE");
//        c14.setPlanName("EMPLOYMENT");
//        c14.setPlanStatus("APPROVED");
//        c14.setStartDate(today);
//        c14.setEndDate(today.plusMonths(6));
//        c14.setBenefitAmount(4800.0);
//        citizens.add(c14);
//
//        CitizenEntity c15 = new CitizenEntity();
//        c15.setCitizenName("Varun");
//        c15.setGender("MALE");
//        c15.setPlanName("EMPLOYMENT");
//        c15.setPlanStatus("DENIED");
//        c15.setStartDate(today.minusMonths(4));
//        c15.setEndDate(today.plusMonths(2));
//        c15.setDenialReason("Household income exceeds limit");
//        citizens.add(c15);
//
//        CitizenEntity c16 = new CitizenEntity();
//        c16.setCitizenName("Shreya");
//        c16.setGender("FEMALE");
//        c16.setPlanName("EMPLOYMENT");
//        c16.setPlanStatus("TERMINATED");
//        c16.setStartDate(today.minusMonths(8));
//        c16.setEndDate(today.minusMonths(2));
//        c16.setBenefitAmount(9200.0);
//        c16.setTerminateDate(today.minusMonths(3));
//        c16.setTerminationReason("Citizen requested termination");
//        citizens.add(c16);
//
//        // ==========================================
//        // SAVE ALL 16 RECORDS
//        // ==========================================
//
//        repository.saveAll(citizens);
//
//        System.out.println("====================================");
//        System.out.println("16 Citizen records inserted successfully");
//        System.out.println("====================================");
//    }
//}
