package com.jspiders.dao;

import config.DBConfig;
import com.jspiders.entity.AuditoriumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AuditoriumDaoImpl implements AuditoriumDao {

    @Override
    public void addAuditorium(AuditoriumEntity auditoriumEntity) {
       System.out.println("Adding Auditorium");

        Session session= DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        session.persist(auditoriumEntity);
        transaction.commit();
        session.close();

    }

    @Override
    public AuditoriumEntity getAuditorium(Long audiId) {

        return null;
    }

    @Override
    public void deleteAuditorium(Long audiId) {

    }

    @Override
    public void updateAuditorium(Long audiId) {

    }
}
