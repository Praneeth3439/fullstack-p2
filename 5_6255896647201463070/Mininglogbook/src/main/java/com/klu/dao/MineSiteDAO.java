package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.entity.MineSite;
import com.klu.util.HibernateUtil;

public class MineSiteDAO {

    public void save(MineSite mine) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(mine);
        tx.commit();
        session.close();
    }
}
