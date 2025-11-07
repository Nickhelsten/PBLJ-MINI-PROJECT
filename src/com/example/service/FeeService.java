package com.example.service;

import com.example.dao.PaymentDAO;
import com.example.dao.StudentDAO;
import com.example.model.Payment;
import com.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeService {

    @Autowired
    private StudentDAO studentDAO;

    @Autowired
    private PaymentDAO paymentDAO;

    @Transactional
    public void payFees(int studentId, double amount) {
        if (amount <= 0) throw new RuntimeException("Amount must be positive");

        Student s = studentDAO.findById(studentId);
        if (s == null) throw new RuntimeException("Student not found: " + studentId);

        // Deduct from balance (student owes negative, or we can treat as wallet)
        s.setBalance(s.getBalance() - amount);
        studentDAO.update(s);

        Payment p = new Payment(s, amount, "PAYMENT");
        paymentDAO.save(p);
    }

    @Transactional
    public void refundFees(int studentId, double amount) {
        if (amount <= 0) throw new RuntimeException("Amount must be positive");

        Student s = studentDAO.findById(studentId);
        if (s == null) throw new RuntimeException("Student not found: " + studentId);

        // Add back to balance
        s.setBalance(s.getBalance() + amount);
        studentDAO.update(s);

        Payment p = new Payment(s, amount, "REFUND");
        paymentDAO.save(p);
    }
}
