package com.example.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private String type; // PAYMENT or REFUND

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt = new Date();

    public Payment() { }

    public Payment(Student student, double amount, String type) {
        this.student = student;
        this.amount = amount;
        this.type = type;
    }

    public int getId() { return id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Date getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Payment{id=" + id + ", student=" + (student != null ? student.getId() : null) +
               ", amount=" + amount + ", type='" + type + "', createdAt=" + createdAt + "}";
    }
}
