package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;

        while (true) {
            System.out.println("\n1 Insert");
            System.out.println("2 Update");
            System.out.println("3 Delete");
            System.out.println("4 View");
            System.out.println("5 Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    tx = session.beginTransaction();
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    Product p = new Product(name, price);
                    session.save(p);
                    tx.commit();
                    System.out.println("Inserted Successfully");
                    break;

                case 2:
                    tx = session.beginTransaction();
                    System.out.print("Enter product id to update: ");
                    int uid = sc.nextInt();

                    Product up = session.get(Product.class, uid);
                    if (up != null) {
                        System.out.print("Enter new name: ");
                        up.setName(sc.next());
                        System.out.print("Enter new price: ");
                        up.setPrice(sc.nextDouble());
                        session.update(up);
                        tx.commit();
                        System.out.println("Updated Successfully");
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 3:
                    tx = session.beginTransaction();
                    System.out.print("Enter product id to delete: ");
                    int did = sc.nextInt();

                    Product dp = session.get(Product.class, did);
                    if (dp != null) {
                        session.delete(dp);
                        tx.commit();
                        System.out.println("Deleted Successfully");
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    List<Product> products = session.createQuery("from Product", Product.class).list();
                    for (Product pr : products) {
                        System.out.println(pr.getId() + " " + pr.getName() + " " + pr.getPrice());
                    }
                    break;

                case 5:
                    session.close();
                    System.exit(0);
            }
        }
    }
}