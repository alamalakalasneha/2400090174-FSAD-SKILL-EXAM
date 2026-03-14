package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    static SessionFactory factory = new Configuration()
            .configure("hibernate.cfg.xml")
            .buildSessionFactory();

    // Insert records using persistent object
    public static void insertRecords() {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Delivery d1 = new Delivery("Package A", LocalDate.of(2025, 1, 10), "Delivered",  "12 MG Road, Bangalore",   "Sneha");
        Delivery d2 = new Delivery("Package B", LocalDate.of(2025, 2, 15), "Pending",    "45 Anna Nagar, Chennai",  "Ravi");
        Delivery d3 = new Delivery("Package C", LocalDate.of(2025, 3, 20), "In Transit", "78 Park Street, Kolkata", "Priya");
        Delivery d4 = new Delivery("Package D", LocalDate.of(2025, 4, 5),  "Delivered",  "22 Banjara Hills, Hyd",   "Arjun");
        Delivery d5 = new Delivery("Package E", LocalDate.of(2025, 5, 18), "Cancelled",  "9 Connaught Place, Delhi","Divya");

        session.persist(d1);
        session.persist(d2);
        session.persist(d3);
        session.persist(d4);
        session.persist(d5);

        tx.commit();
        session.close();
        System.out.println("✅ 5 records inserted successfully.");
    }

    // Display all records using HQL
    public static void displayAllRecords() {
        Session session = factory.openSession();

        Query<Delivery> query = session.createQuery("FROM Delivery", Delivery.class);
        List<Delivery> list = query.list();

        System.out.println("\n--- All Delivery Records ---");
        list.forEach(System.out::println);

        session.close();
    }

    // Delete record by ID using HQL with positional parameter
    public static void deleteById(int id) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Query<?> query = session.createQuery("DELETE FROM Delivery WHERE id = ?1");
        query.setParameter(1, id);
        int rows = query.executeUpdate();

        tx.commit();
        session.close();

        if (rows > 0)
            System.out.println("✅ Delivery with ID " + id + " deleted successfully.");
        else
            System.out.println("⚠️  No record found with ID " + id);
    }

    public static void main(String[] args) {
        // Insert 5 records
        insertRecords();

        // Display all records
        displayAllRecords();

        // Delete record with ID = 3 using HQL positional parameter
        deleteById(3);

        // Display after deletion
        displayAllRecords();

        factory.close();
    }
}
