package org.baitap01_ss14.config;

import com.mysql.cj.xdevapi.SessionFactory;

import java.lang.module.Configuration;

public class HibernateUtils {
    private static final SessionFactory factory;

    static {
        try {
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Throwable e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static <SessionFactory> SessionFactory getSessionFactory() {
        return factory;
    }
}