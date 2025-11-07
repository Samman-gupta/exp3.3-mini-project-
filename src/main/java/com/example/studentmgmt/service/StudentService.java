package com.example.studentmgmt.service;

import com.example.studentmgmt.dao.StudentDAO;
import com.example.studentmgmt.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentDAO studentDAO;

    public List<Student> getAllStudents() { return studentDAO.listAll(); }

    @Transactional
    public int addStudent(Student s) { return studentDAO.save(s); }

    public Student getStudent(int id) { return studentDAO.get(id); }

    @Transactional
    public void updateStudent(Student s) { studentDAO.update(s); }

    @Transactional
    public void removeStudent(int id) { studentDAO.delete(id); }
}
