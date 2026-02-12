package KL.KLPRODUCTION;
import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(production.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        production p1 = new production();
        p1.setProductname("Gaming Laptop");
        p1.setDescription("16GB RAM, RTX 3060, 512GB SSD");
        p1.setPrice(74999.99);
        p1.setQuantity(2);

        production p2 = new production();
        p2.setProductname("Bluetooth Headphones");
        p2.setDescription("Noise Cancelling, 30hr Battery");
        p2.setPrice(2999.00);
        p2.setQuantity(15);

        production p3 = new production();
        p3.setProductname("USB-C Charger");
        p3.setDescription("65W Fast Charging, PD Compatible");
        p3.setPrice(1299.50);
        p3.setQuantity(8);

        session.persist(p1);
        session.persist(p2);
        session.persist(p3);

        tx.commit();

        System.out.println("Product records saved successfully!");

        session.close();
        factory.close();
    }
}
