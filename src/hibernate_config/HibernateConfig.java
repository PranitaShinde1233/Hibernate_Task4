package hibernate_config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Book;


public class HibernateConfig{
	public static final SessionFactory getSessionFactory(){
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Book.class);
		SessionFactory factory = cfg.buildSessionFactory();
		return factory;	
		}

}
