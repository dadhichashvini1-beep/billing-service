package org.pm.billingservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.pm.billingservice.dto.BillingRequestDto;
import org.pm.billingservice.dto.BillingResponseDto;
import org.pm.billingservice.service.BillingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Bills")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping("/create-bill")
    public ResponseEntity<BillingResponseDto> createBill(@Valid @RequestBody BillingRequestDto request){

        BillingResponseDto billingResponseDto = billingService.createBill(request);
        return ResponseEntity.ok().body(billingResponseDto);
    }

    @GetMapping("/get-bill-detail/{id}")
    public ResponseEntity<BillingResponseDto> getBill(@PathVariable Long id){
        return ResponseEntity.ok().body(billingService.getBill(id));
    }

    @GetMapping("/patient-bill-details/{id}")
    public ResponseEntity<List<BillingResponseDto>> getPatientBills(@PathVariable(name = "id") Long patientId){
        List<BillingResponseDto> patientBills = billingService.getPatientBills(patientId);
        return ResponseEntity.ok().body(patientBills);
    }

    @PutMapping("/pay-bills/{id}")
    public void payBill(@PathVariable Long id){
        billingService.payBill(id);
    }

}
