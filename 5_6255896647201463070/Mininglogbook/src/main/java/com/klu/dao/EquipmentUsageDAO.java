package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.EquipmentUsage;
import com.klu.util.HibernateUtil;

public class EquipmentUsageDAO {

    public void save(EquipmentUsage usage) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(usage);
        tx.commit();
        session.close();
    }
}
