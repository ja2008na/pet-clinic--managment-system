\## 📁 Project Structure

```text

pet-clinic--managment-system/

├── src/

│   └── main/

│       ├── java/com/mycompany/pet\_clinic\_managment\_system/

│       │   ├── HibernateUtil.java                   # Singleton SessionFactory configuration

│       │   └── Pet\_Clinic\_Managment\_System.java     # Main entry point (Flyway + Hibernate init)

│       └── resources/

│           ├── hibernate.cfg.xml                    # Hibernate \& PostgreSQL connection settings

│           └── db/migration/

│               └── V1\_\_init\_pet\_clinic\_schema.sql   # Initial database schema migration

├── .gitignore

├── pom.xml

└── README.md

