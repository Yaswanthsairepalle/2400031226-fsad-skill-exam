# FSAD Exam Hibernate Project

This Maven project demonstrates basic Hibernate operations using HQL on a `Booking` entity.

## Structure

- `com.klef.fsad.exam.Booking` – entity class with ID, name, date and status.
- `com.klef.fsad.exam.ClientDemo` – client class performing HQL insert and select operations.
- `hibernate.cfg.xml` – Hibernate configuration (database `fsadexam`).

## Prerequisites

- MySQL server running locally.
- A database named `fsadexam` (create manually or allow Hibernate to create via `hbm2ddl.auto`).
- Update connection credentials in `src/main/resources/hibernate.cfg.xml`.
- Maven 3.x and JDK 1.8+ installed.

## Build & Run

```sh
mvn clean compile
mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
```

The program will insert three `Booking` records and then print all rows using an HQL `from Booking` query.

> **Note:** the HQL query shown does not use a `WHERE` clause. Positional parameters can be applied
> to HQL queries when conditions are needed (e.g. `from Booking b where b.status = ?0`).
