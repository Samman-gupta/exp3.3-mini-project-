package com.example.studentmgmt;

import com.example.studentmgmt.config.AppConfig;
import com.example.studentmgmt.entity.Student;
import com.example.studentmgmt.service.FeeService;
import com.example.studentmgmt.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        StudentService studentService = ctx.getBean(StudentService.class);
        FeeService feeService = ctx.getBean(FeeService.class);

        // create student
        Student s = new Student("Ravi Kumar", "B.Tech CS", 50000.0);
        int id = studentService.addStudent(s);
        System.out.println("Created Student with id=" + id);

        // payment
        feeService.payFees(id, 10000.0);
        System.out.println("Payment done for student id=" + id);

        // refund (to demonstrate transaction)
        feeService.refundFees(id, 2000.0);
        System.out.println("Refund done for student id=" + id);

        ctx.close();
    }
}
