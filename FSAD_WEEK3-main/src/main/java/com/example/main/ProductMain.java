package com.example.main;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.example.entity.Product;
import com.example.util.HibernateUtil;

public class ProductMain {

 public static void main(String[] args) {

  Session session = HibernateUtil.getSessionFactory().openSession();
  Transaction tx = session.beginTransaction();

  session.save(new Product("Laptop", "Electronics", 60000, 10));
  session.save(new Product("Mouse", "Electronics", 500, 50));
  session.save(new Product("Keyboard", "Electronics", 1500, 20));
  session.save(new Product("Chair", "Furniture", 3500, 15));
  session.save(new Product("Table", "Furniture", 8000, 5));

  tx.commit();

  System.out.println("\n--- Price Ascending ---");
  Query<Product> q1 =
   session.createQuery("FROM Product p ORDER BY p.price ASC", Product.class);
  q1.list().forEach(p ->
   System.out.println(p.getName() + " " + p.getPrice()));

  System.out.println("\n--- Price Descending ---");
  Query<Product> q2 =
   session.createQuery("FROM Product p ORDER BY p.price DESC", Product.class);
  q2.list().forEach(p ->
   System.out.println(p.getName() + " " + p.getPrice()));

  System.out.println("\n--- Quantity High to Low ---");
  Query<Product> q3 =
   session.createQuery("FROM Product p ORDER BY p.quantity DESC", Product.class);
  q3.list().forEach(p ->
   System.out.println(p.getName() + " " + p.getQuantity()));

  System.out.println("\n--- First 3 Products ---");
  Query<Product> q4 =
   session.createQuery("FROM Product", Product.class);
  q4.setFirstResult(0);
  q4.setMaxResults(3);
  q4.list().forEach(p -> System.out.println(p.getName()));

  System.out.println("\n--- Next 3 Products ---");
  Query<Product> q5 =
   session.createQuery("FROM Product", Product.class);
  q5.setFirstResult(3);
  q5.setMaxResults(3);
  q5.list().forEach(p -> System.out.println(p.getName()));

  Long total =
   session.createQuery("SELECT COUNT(p) FROM Product p", Long.class)
   .uniqueResult();
  System.out.println("\nTotal Products: " + total);

  Object[] minMax =
   session.createQuery(
    "SELECT MIN(p.price), MAX(p.price) FROM Product p",
    Object[].class).uniqueResult();
  System.out.println("Min Price: " + minMax[0] +
                     ", Max Price: " + minMax[1]);

  System.out.println("\n--- Group By Description ---");
  List<Object[]> groupList =
   session.createQuery(
    "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
    Object[].class).list();

  for (Object[] row : groupList) {
   System.out.println(row[0] + " -> " + row[1]);
  }

  session.close();
  System.out.println("\nSUCCESS");
 }
}
