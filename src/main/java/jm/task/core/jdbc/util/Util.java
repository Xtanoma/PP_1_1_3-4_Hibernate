package jm.task.core.jdbc.util;


import jm.task.core.jdbc.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Util {

    private static final SessionFactory SESSION_FACTORY;

    static {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml"); // Сначала грузим XML что бы не перезаписались остальныые настройки

        cfg.setProperty("hibernate.connection.url", PropertiesUtil.get("db.url"));
        cfg.setProperty("hibernate.connection.username", PropertiesUtil.get("db.username"));
        cfg.setProperty("hibernate.configuration.password", PropertiesUtil.get("db.password"));

        cfg.addAnnotatedClass(User.class);

        SESSION_FACTORY = cfg.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory(){
        return SESSION_FACTORY;
    }

}
