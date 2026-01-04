package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.ShiftLog;
import com.klu.util.HibernateUtil;

public class ShiftLogDAO {

    public void save(ShiftLog shiftLog) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(shiftLog);
        tx.commit();
        session.close();
    }
}
