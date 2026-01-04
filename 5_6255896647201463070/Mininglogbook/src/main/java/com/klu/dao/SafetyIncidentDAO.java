package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.SafetyIncident;
import com.klu.util.HibernateUtil;

public class SafetyIncidentDAO {

    public void save(SafetyIncident incident) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(incident);
        tx.commit();
        session.close();
    }
}
