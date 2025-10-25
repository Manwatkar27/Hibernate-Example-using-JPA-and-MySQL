package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args){

        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Song.class);

        try (SessionFactory sessionFactory = configuration.buildSessionFactory()){

            Session session = sessionFactory.openSession();

            Song song1 = new Song();
            Song song2 = new Song();
            Song song3 = new Song();


            song1.setSongName("Broken Angel");
            song1.setArtist("Akon");


            song2.setSongName("Haseen");
            song2.setArtist("Talwinder");

            song3.setSongName("Tum Ho");
            song3.setArtist("Mohit Chauhan");

            session.beginTransaction();

            session.persist(song1);
            session.persist(song2);
            session.persist(song3);
            session.getTransaction().commit();
        }
    }
}
