package com.klef.hibernatecrud;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klef.hibernatecrud.entity.Product;
import com.klef.hibernatecrud.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "HP i5", 52000, 15);
        Product p2 = new Product("Keyboard", "Mechanical", 2500, 40);

        session.persist(p1);
        session.persist(p2);

        tx.commit();
        session.close();

        // RETRIEVE
        session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, 1L);
        System.out.println("Retrieved: " + product);
        session.close();

        // UPDATE
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        Product updateProduct = session.get(Product.class, 1L);
        if (updateProduct != null) {
            updateProduct.setPrice(55000);
            updateProduct.setQuantity(10);
        }

        tx.commit();
        session.close();

        // DELETE
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        Product deleteProduct = session.get(Product.class, 2L);
        if (deleteProduct != null) {
            session.remove(deleteProduct);
            System.out.println("Product deleted");
        }

        tx.commit();
        session.close();

        HibernateUtil.getSessionFactory().close();
    }
}
