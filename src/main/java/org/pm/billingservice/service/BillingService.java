package org.pm.billingservice.service;

import feign.FeignException;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.pm.billingservice.client.ConsultationClient;
import org.pm.billingservice.dto.BillingRequestDto;
import org.pm.billingservice.dto.BillingResponseDto;
import org.pm.billingservice.dto.ConsultationResponseDto;
import org.pm.billingservice.exception.BillNotFountException;
import org.pm.billingservice.exception.ConsultationNotFoundException;
import org.pm.billingservice.model.Billing;
import org.pm.billingservice.repository.BillingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillingRepository billingRepository;
    private final ConsultationClient consultationClient;

    public BillingResponseDto createBill(BillingRequestDto request){

        ConsultationResponseDto consultation = validateConsultation(request.getConsultationId());

        billingRepository.findByConsultationId(request.getConsultationId())
                .ifPresent(billing-> {
                    throw new RuntimeException("Bill already exists");
                });

        Long sequence = billingRepository.getNextBillSequence();

        double totalAmount = request.getConsultationFee() + request.getMedicineFee() + request.getLabFee();

        Billing bill = Billing.builder()
                .billCode("BILL-"
                                + LocalDate.now().getYear()
                                + "-"
                                +String.format("%05d",sequence))
                .patientId(consultation.getPatientId())
                .consultationId(request.getConsultationId())
                .consultationFee(request.getConsultationFee())
                .medicineFee(request.getMedicineFee())
                .labFee(request.getLabFee())
                .totalAmount(totalAmount)
                .paymentStatus("PENDING")
                .billDate(LocalDateTime.now())
                .build();

        Billing saved = billingRepository.save(bill);
        return map(saved);
    }

    public BillingResponseDto getBill(Long id){
        return map(billingRepository.findById(id)
                .orElseThrow(()-> new BillNotFountException("Bill not found")));
    }

    public List<BillingResponseDto> getPatientBills(Long patientId){
        return billingRepository
                .findByPatientId(patientId)
                .stream()
                .map(this::map)
                .toList();
    }

    public void payBill(Long id){
        Billing bill = billingRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Bill not found"));

        bill.setPaymentStatus("PAID");
        billingRepository.save(bill);
    }

    private BillingResponseDto map(Billing bill) {

        return BillingResponseDto.builder()
                .id(bill.getId())
                .billCode(bill.getBillCode())
                .patientId(bill.getPatientId())
                .consultationId(bill.getConsultationId())
                .consultationFee(bill.getConsultationFee())
                .medicineFee(bill.getMedicineFee())
                .labFee(bill.getLabFee())
                .totalAmount(bill.getTotalAmount())
                .paymentStatus(bill.getPaymentStatus())
                .billDate(bill.getBillDate())
                .build();
    }


    private ConsultationResponseDto validateConsultation(@NotNull(message = "Consultation id must be required") Long consultationId) {

        try {
            return consultationClient.getConsultation(consultationId);
        }catch (FeignException.NotFound ex){
            throw new ConsultationNotFoundException("Consultation not fount with id: [] ", consultationId);
        }catch (FeignException ex){
            throw  new ConsultationNotFoundException("Consultation service unavailable");
        }

    }

}
