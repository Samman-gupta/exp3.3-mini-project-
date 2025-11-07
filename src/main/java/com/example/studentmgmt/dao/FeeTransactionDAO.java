package com.example.studentmgmt.dao;

import com.example.studentmgmt.entity.FeeTransaction;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class FeeTransactionDAO {
    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public int save(FeeTransaction t) {
        return (Integer) sessionFactory.getCurrentSession().save(t);
    }
}
