package com.example.studentmgmt.dao;

import com.example.studentmgmt.entity.Student;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAO {
    @Autowired
    private SessionFactory sessionFactory;

    @Transactional(readOnly = true)
    public List<Student> listAll() {
        return sessionFactory.getCurrentSession().createQuery("from Student", Student.class).list();
    }

    @Transactional
    public int save(Student s) {
        return (Integer) sessionFactory.getCurrentSession().save(s);
    }

    @Transactional(readOnly = true)
    public Student get(int id) {
        return sessionFactory.getCurrentSession().get(Student.class, id);
    }

    @Transactional
    public void update(Student s) {
        sessionFactory.getCurrentSession().update(s);
    }

    @Transactional
    public void delete(int id) {
        Student s = get(id);
        if (s != null) sessionFactory.getCurrentSession().delete(s);
    }
}
