package jm.task.core.jdbc.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Util {

    private static final SessionFactory SESSION_FACTORY;

    static {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml"); // Сначала грузим основной конфиг

        // Затем через setProperty перезаписываем конфиг, с добавлением коннектов PropertiesUtil.get
        cfg.setProperty("hibernate.connection.url", PropertiesUtil.get("db.url"));
        cfg.setProperty("hibernate.connection.username", PropertiesUtil.get("db.username"));
        cfg.setProperty("hibernate.connection.password", PropertiesUtil.get("db.password"));

        SESSION_FACTORY = cfg.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory(){
        return SESSION_FACTORY;
    }

}
