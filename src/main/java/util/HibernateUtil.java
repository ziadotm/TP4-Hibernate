package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.net.URL;

public class HibernateUtil {
    private static final SessionFactory sessionFactory;

    static {
        try {
            // Cherche le fichier sur le classpath
            URL cfgUrl = Thread.currentThread()
                    .getContextClassLoader()
                    .getResource("hibernate.cfg.xml");

            if (cfgUrl == null) {
                throw new IllegalStateException(
                        "hibernate.cfg.xml introuvable sur le classpath. " +
                                "Vérifie que src/main/resources est marqué Resources Root " +
                                "et que le fichier est copié dans target/classes.");
            }

            System.out.println("➡ Loading Hibernate config from: " + cfgUrl);

            sessionFactory = new Configuration()
                    .configure(cfgUrl)   // charge via l’URL trouvée
                    .buildSessionFactory();

            System.out.println("✅ SessionFactory created");
        } catch (Throwable ex) {
            System.err.println("❌ Failed to create SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
