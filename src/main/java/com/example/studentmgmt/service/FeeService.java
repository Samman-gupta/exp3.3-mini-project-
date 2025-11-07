package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.FeeTransactionDAO;
import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.entity.FeeTransaction;
import com.example.studentmgmt.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeService {
    @Autowired
    private FeeTransactionDAO txDao;

    @Autowired
    private StudentDAO studentDAO;

    @Transactional
    public void payFees(int studentId, double amount) {
        Student s = studentDAO.get(studentId);
        if (s == null) throw new RuntimeException("Student not found");
        // update fees (simple model: subtract amount from fees)
        s.setFees(s.getFees() - amount);
        studentDAO.update(s);
        txDao.save(new FeeTransaction(studentId, "PAYMENT", amount));
    }

    @Transactional
    public void refundFees(int studentId, double amount) {
        Student s = studentDAO.get(studentId);
        if (s == null) throw new RuntimeException("Student not found");
        s.setFees(s.getFees() + amount);
        studentDAO.update(s);
        txDao.save(new FeeTransaction(studentId, "REFUND", amount));
    }
}
