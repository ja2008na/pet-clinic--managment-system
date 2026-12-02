package com.mycompany.pet_clinic_managment_system;

import org.flywaydb.core.Flyway;
import org.hibernate.Session;

public class Pet_Clinic_Managment_System {

    public static void main(String[] args) {
        System.out.println("1. Running Flyway Database Migration...");

        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/Pet_Clinic_DB", "postgres", "jojojojo")
                .load();
        flyway.migrate();

        System.out.println("2. Testing Hibernate connection to PostgreSQL...");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            if (session.isConnected()) {
                System.out.println("=====================================================");
                System.out.println("SUCCESS: Flyway migrated & Hibernate connected!");
                System.out.println("=====================================================");
            }
        } catch (Exception e) {
            System.err.println("FAILED: Connection error!");
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}