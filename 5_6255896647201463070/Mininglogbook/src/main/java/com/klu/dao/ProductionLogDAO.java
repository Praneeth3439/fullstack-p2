package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.ProductionLog;
import com.klu.util.HibernateUtil;

public class ProductionLogDAO {

    public void save(ProductionLog log) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(log);
        tx.commit();
        session.close();
    }
}
