# Library Management System
Java 17 + Spring Boot + Thymeleaf + MySQL.

## Features
- Add, edit, delete and search books
- Register library members
- Issue books and record returns
- Automatically update available copy count
- Dashboard showing books, members and active loans
- MySQL relational schema with primary keys, foreign keys, unique constraints and indexes

## Run
1. Install Java 17+, Maven and MySQL 8+.
2. Run `database/schema.sql` in MySQL (optional; Hibernate creates tables).
3. Configure `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` environment variables, or edit `application.properties`.
4. Run `mvn spring-boot:run`.
5. Open `http://localhost:8080`.

For Replit, import this ZIP into a Java/Maven Repl, connect a reachable MySQL database, add DB_URL/DB_USERNAME/DB_PASSWORD in Secrets, and run `mvn spring-boot:run`. The app listens on the PORT environment variable.

## SQL practice queries
```sql
SELECT title,author,available_copies FROM books WHERE available_copies>0;
SELECT l.id,b.title,m.name,l.issue_date,l.due_date,l.status FROM loans l JOIN books b ON l.book_id=b.id JOIN members m ON l.member_id=m.id;
SELECT category,COUNT(*) AS book_count FROM books GROUP BY category;
SELECT b.title,m.name,l.due_date FROM loans l JOIN books b ON l.book_id=b.id JOIN members m ON l.member_id=m.id WHERE l.status='ISSUED' AND l.due_date<CURRENT_DATE;
SELECT b.title,COUNT(*) AS issue_count FROM loans l JOIN books b ON l.book_id=b.id GROUP BY b.id,b.title ORDER BY issue_count DESC;
```

Educational project. For production, add authentication, transactional issue/return operations, pagination and audit logging.
