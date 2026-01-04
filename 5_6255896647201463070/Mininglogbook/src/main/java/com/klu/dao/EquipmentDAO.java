package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Equipment;
import com.klu.util.HibernateUtil;

public class EquipmentDAO {

    public void save(Equipment equipment) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(equipment);
        tx.commit();
        session.close();
    }
}
