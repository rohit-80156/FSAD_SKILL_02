package com.retail.dao;

import com.retail.entity.Product;
import com.retail.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

    public void addProduct(Product product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(product);
            tx.commit();
            System.out.println("Added: " + product.getName() + " (ID: " + product.getId() + ")");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Add failed: " + e.getMessage());
        }
    }

    public Product getProductById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product p = session.get(Product.class, id);
            if (p != null) System.out.println("Found: " + p);
            else System.out.println("No product with ID: " + id);
            return p;
        } catch (Exception e) {
            System.err.println("Get failed: " + e.getMessage());
            return null;
        }
    }

    public void updatePrice(int id, double newPrice) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product p = session.get(Product.class, id);
            if (p != null) {
                p.setPrice(newPrice);
                session.merge(p);
                tx.commit();
                System.out.println("Price updated for ID " + id + " to " + newPrice);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Update failed: " + e.getMessage());
        }
    }

    public void updateQuantity(int id, int newQty) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product p = session.get(Product.class, id);
            if (p != null) {
                p.setQuantity(newQty);
                session.merge(p);
                tx.commit();
                System.out.println("Quantity updated for ID " + id + " to " + newQty);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Update failed: " + e.getMessage());
        }
    }

    public void deleteProduct(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Product p = session.get(Product.class, id);
            if (p != null) {
                session.remove(p);
                tx.commit();
                System.out.println("Deleted product ID: " + id);
            } else {
                System.out.println("No product found with ID: " + id);
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Delete failed: " + e.getMessage());
        }
    }
}