package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Worker;
import com.klu.util.HibernateUtil;

public class WorkerDAO {

    public void save(Worker worker) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(worker);
        tx.commit();
        session.close();
    }
}
