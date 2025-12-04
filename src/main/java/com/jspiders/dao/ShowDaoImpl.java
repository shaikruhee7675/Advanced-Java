package com.jspiders.dao;

import config.DBConfig;
import com.jspiders.entity.ShowEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ShowDaoImpl implements ShowDao {

        public void addShow(ShowEntity showEntity) {
            System.out.println("Adding Show");

            Session session = DBConfig.getSession();

            Transaction transaction = session.beginTransaction();

            session.persist(showEntity);

            transaction.commit();

            session.close();

        }


    public ShowEntity getShow(long showId) {
            System.out.println("Finding Show");

            Session session = DBConfig.getSession();

            Transaction transaction = session.beginTransaction();

            ShowEntity showEntity = session.find(ShowEntity.class,showId);

            transaction.commit();

            session.close();

            return showEntity;
        }


        public void updateShow(long audiId) {

        }


        public void deleteShow(long audiId) {

        }
    }

