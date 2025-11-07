package com.example.studentmgmt.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fee_transaction")
public class FeeTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int studentId;
    private String type; // PAYMENT or REFUND
    private double amount;
    private LocalDateTime timestamp;

    public FeeTransaction() {}

    public FeeTransaction(int studentId, String type, double amount) {
        this.studentId = studentId;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
