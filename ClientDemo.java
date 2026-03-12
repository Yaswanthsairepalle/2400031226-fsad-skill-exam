package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        // build session factory from configuration file
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Booking.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = null;

        try {
            // I. Insert records using persistent objects
            tx = session.beginTransaction();

            Booking b1 = new Booking("Alice", new Date(), "CONFIRMED");
            Booking b2 = new Booking("Bob", new Date(), "PENDING");
            Booking b3 = new Booking("Carol", new Date(), "CANCELLED");

            session.persist(b1);
            session.persist(b2);
            session.persist(b3);

            tx.commit();

            // II. View all records without a WHERE clause using HQL
            session.beginTransaction();
            Query<Booking> query = session.createQuery("from Booking", Booking.class);

            // positional parameters are not needed when no WHERE clause is used,
            // but the query object supports them if needed:
            // query.setParameter(0, someValue);

            List<Booking> bookings = query.getResultList();
            System.out.println("All bookings:");
            bookings.forEach(System.out::println);

            session.getTransaction().commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}