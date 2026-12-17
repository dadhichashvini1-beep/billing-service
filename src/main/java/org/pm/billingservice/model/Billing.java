package org.pm.billingservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "billing")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Billing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bill_code")
    private String billCode;

    @Column(name = "patient_id")
    private  Long patientId;

    @Column(name = "consultation_id")
    private Long consultationId;

    @Column(name = "consultation_fee")
    private double consultationFee;

    @Column(name = "medicine_fee")
    private double medicineFee;

    @Column(name = "lab_fee")
    private double labFee;

    @Column(name = "total_amount")
    private double totalAmount;

    @Column(name = "payment_status")
    private String paymentStatus;

    @Column(name = "bill_date")
    private LocalDateTime billDate;

}
