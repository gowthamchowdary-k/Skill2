package com.inventory.hql;


import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDataLoader {

    public static void loadProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 90000, 10));
        session.save(new Product("Mouse", "Electronics", 1500, 50));
        session.save(new Product("Keyboard", "Electronics", 2500, 40));
        session.save(new Product("Monitor", "Electronics", 12000, 20));
        session.save(new Product("Desk Chair", "Furniture", 6000, 15));
        session.save(new Product("Desk Lamp", "Furniture", 1200, 30));
        session.save(new Product("Notebook", "Stationery", 100, 100));
        session.save(new Product("Pen Set", "Stationery", 250, 70));

        tx.commit();
        session.close();

        System.out.println("Sample products inserted successfully.");
    }
}