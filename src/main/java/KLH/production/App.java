package KLH.production;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Production.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        /* ================= CREATE ================= */
        Transaction tx = session.beginTransaction();

        Production p1 = new Production("Laptop", "Gaming", 80000, 10);
        Production p2 = new Production("Mouse", "Wireless", 1500, 50);

        session.persist(p1);
        session.persist(p2);

        tx.commit();
        System.out.println("Inserted Records!");

        /* ================= READ ================= */
        session.beginTransaction();

        Production retrieved = session.get(Production.class, p1.getId());
        System.out.println("Retrieved: " + retrieved);

        session.getTransaction().commit();

        /* ================= UPDATE ================= */
        session.beginTransaction();

        Production updateProduct = session.get(Production.class, p1.getId());
        updateProduct.setPrice(90000);

        session.getTransaction().commit();
        System.out.println("Updated Price!");

        /* ================= DELETE ================= */
        session.beginTransaction();

        Production deleteProduct = session.get(Production.class, p2.getId());
        session.remove(deleteProduct);

        session.getTransaction().commit();
        System.out.println("Deleted Record!");

        session.close();
        factory.close();
    }
}
