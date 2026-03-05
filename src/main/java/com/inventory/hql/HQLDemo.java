package com.inventory.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    // SORT PRICE ASC
    public static void sortByPriceAsc(Session session) {

        String hql = "FROM Product p ORDER BY p.price ASC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts Sorted by Price ASC");

        for(Product p : list)
            System.out.println(p.getName() + " - " + p.getPrice());
    }


    // SORT PRICE DESC
    public static void sortByPriceDesc(Session session) {

        String hql = "FROM Product p ORDER BY p.price DESC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts Sorted by Price DESC");

        for(Product p : list)
            System.out.println(p.getName() + " - " + p.getPrice());
    }


    // SORT BY QUANTITY
    public static void sortByQuantity(Session session) {

        String hql = "FROM Product p ORDER BY p.quantity DESC";

        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> list = query.list();

        System.out.println("\nProducts Sorted by Quantity");

        for(Product p : list)
            System.out.println(p.getName() + " - " + p.getQuantity());
    }


    // PAGINATION
    public static void firstThreeProducts(Session session) {

        String hql = "FROM Product";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> list = query.list();

        System.out.println("\nFirst 3 Products");

        for(Product p : list)
            System.out.println(p.getName());
    }


    // COUNT PRODUCTS
    public static void countProducts(Session session) {

        String hql = "SELECT COUNT(p) FROM Product p";

        Query<Long> query = session.createQuery(hql, Long.class);

        Long count = query.uniqueResult();

        System.out.println("\nTotal Products: " + count);
    }


    // MIN MAX PRICE
    public static void minMaxPrice(Session session) {

        String hql = "SELECT MIN(p.price), MAX(p.price) FROM Product p";

        Query<Object[]> query = session.createQuery(hql, Object[].class);

        Object[] result = query.uniqueResult();

        System.out.println("\nMin Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);
    }


    // FILTER PRICE RANGE
    public static void priceRange(Session session) {

        String hql = "FROM Product p WHERE p.price BETWEEN :min AND :max";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("min", 1000);
        query.setParameter("max", 10000);

        List<Product> list = query.list();

        System.out.println("\nProducts between 1000 and 10000");

        for(Product p : list)
            System.out.println(p.getName() + " - " + p.getPrice());
    }


    // LIKE QUERY
    public static void findStartingWith(Session session) {

        String hql = "FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> query = session.createQuery(hql, Product.class);

        query.setParameter("pattern", "D%");

        List<Product> list = query.list();

        System.out.println("\nProducts starting with D");

        for(Product p : list)
            System.out.println(p.getName());
    }


    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        sortByPriceAsc(session);
        sortByPriceDesc(session);
        sortByQuantity(session);
        firstThreeProducts(session);
        countProducts(session);
        minMaxPrice(session);
        priceRange(session);
        findStartingWith(session);

        session.close();
    }
}