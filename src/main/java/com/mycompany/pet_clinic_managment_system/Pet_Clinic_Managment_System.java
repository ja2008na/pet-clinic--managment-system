package com.mycompany.pet_clinic_managment_system;

import org.hibernate.Session;

public class Pet_Clinic_Managment_System {

    public static void main(String[] args) {
        System.out.println("Testing Hibernate connection to PostgreSQL...");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            if (session.isConnected()) {
                System.out.println("=====================================================");
                System.out.println("SUCCESS: Connected to Pet_Clinic_DB successfully!");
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