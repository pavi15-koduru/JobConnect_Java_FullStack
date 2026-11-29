# JobConnect — Java full-stack job portal

JobConnect is a fresh Java 21 / Spring Boot job portal using Thymeleaf, Spring Security, JPA, HTML, CSS, JavaScript, and MySQL. A built-in H2 development profile lets you run a full demo without setting up MySQL.

## Included features

- Responsive homepage with role and location search, seeded sample listings, and job detail pages.
- Job-seeker registration and login with server-side validation, BCrypt password hashing, CSRF protection, and logout.
- Apply once per role with an optional cover letter; see all submitted applications on the seeker dashboard.
- Admin dashboard for creating, editing, and deleting roles. Applications for a deleted listing are removed with it.
- JPA creates and updates all tables automatically. MySQL is the default database; the `dev` profile uses an in-memory H2 database.
- The first four sample roles load automatically. An admin is created only when credentials are provided in environment variables.

## Requirements and tools

- JDK 21 recommended (JDK 21 bytecode is configured in Maven). This computer currently has JDK 25, which can compile and run the Java 21-targeted project.
- MySQL 8 for the MySQL setup. MySQL is optional for the quick H2 demo.
- Use the included `mvnw.cmd` to build or run without a separate Maven installation. On a GitHub clone, it downloads Maven 3.9.9 on first use; an internet connection is needed for this and the first dependency download.

## Quick demo without MySQL (recommended)

This profile uses a fresh in-memory database each time you start the app, automatically creates the tables, and seeds four sample jobs. From PowerShell in the `JobConnect_New` directory:

```powershell
java -version
$env:SPRING_PROFILES_ACTIVE = "dev"
$env:JOBCONNECT_ADMIN_EMAIL = "admin@jobconnect.local"
$env:JOBCONNECT_ADMIN_PASSWORD = "Choose-A-Strong-Admin-Password-123!"
.\mvnw.cmd spring-boot:run
```

Open **http://localhost:8080**. Register a seeker account to try applications and the dashboard. Sign in with the admin email and password above to add, edit, or delete listings. Keep the terminal open; press `Ctrl+C` to stop the server. Use your own admin password for a real demo.

## MySQL setup

1. Install MySQL Server 8.0 and start its Windows service (`MySQL80`) if it is stopped.
2. Open MySQL Command Line Client or PowerShell and sign in as a MySQL administrator:

   ```powershell
   mysql -u root -p
   ```

3. Create the database and a dedicated local application account in the MySQL prompt. Replace the example password with one you choose:

   ```sql
   CREATE DATABASE IF NOT EXISTS jobconnect CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   CREATE USER IF NOT EXISTS 'jobconnect_app'@'localhost' IDENTIFIED BY 'choose-a-local-password';
   GRANT ALL PRIVILEGES ON jobconnect.* TO 'jobconnect_app'@'localhost';
   FLUSH PRIVILEGES;
   ```

4. In a new PowerShell window, go to `JobConnect_New`, set local environment variables, and start:

   ```powershell
   $env:DB_USERNAME = "jobconnect_app"
   $env:DB_PASSWORD = "choose-a-local-password"
   $env:JOBCONNECT_ADMIN_EMAIL = "admin@jobconnect.local"
   $env:JOBCONNECT_ADMIN_PASSWORD = "Choose-A-Strong-Admin-Password-123!"
   .\mvnw.cmd spring-boot:run
   ```

The MySQL database name is `jobconnect`. JPA creates and updates the `app_users`, `jobs`, and `job_applications` tables at startup. The user and admin passwords are environment variables; no credentials are stored in source files. The admin account is provisioned on the first start when the admin email and a password of at least 12 characters are set.

## Free public demo (Render)

`Dockerfile` is ready for Render. For a no-cost demo deployment, choose **Free** and set `SPRING_PROFILES_ACTIVE=dev`; this uses H2 so there is no database bill or MySQL account to set up. Add `JOBCONNECT_ADMIN_EMAIL` and a unique `JOBCONNECT_ADMIN_PASSWORD` of at least 12 characters in Render's environment settings.

Render free web services sleep after 15 minutes without traffic and may take about a minute to wake. The H2 demo database is in memory, so accounts and applications reset whenever the service sleeps or restarts. The MySQL profile remains available for persistent database hosting.

Steps: create a Render Web Service from this GitHub repository, set **Root Directory** to `JobConnect_New`, choose the Docker runtime and Free instance, add the environment variables above, and deploy. Render provides a public `onrender.com` link after deployment.

For a free MySQL-compatible database instead of H2, TiDB Cloud Starter currently provides a monthly free quota (5 GiB row storage and 50 million request units for eligible instances). Create the `jobconnect` database, then set `DB_URL` to `jdbc:mysql://<host>:4000/jobconnect?sslMode=VERIFY_IDENTITY&serverTimezone=UTC`, `DB_USERNAME` to the generated `<prefix>.root` username, and `DB_PASSWORD` to the generated password. Stay within its free quotas; over-quota requests are restricted unless billing is enabled.

For a MySQL server on a different host or port, set `DB_URL`, for example:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3307/jobconnect?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
```

## Build and test

```powershell
.\mvnw.cmd clean verify
```

This compiles the application for Java 21 and runs the automated tests. The password-hashing test checks that passwords are encoded and verified correctly. The H2 development profile is available for manual web-flow verification without MySQL.

To produce an executable jar:

```powershell
.\mvnw.cmd package
java -jar target\jobconnect-new-1.0.0.jar
```

For H2 with the jar, set `$env:SPRING_PROFILES_ACTIVE = "dev"` before the `java -jar` command.

## Troubleshooting

- **Port 8080 is in use:** set `$env:PORT = "8081"`, restart, and open `http://localhost:8081`.
- **Cannot connect to MySQL:** verify the `MySQL80` service is running and the environment username/password match the local MySQL account. For an immediate demonstration, use the H2 dev profile above.
- **Maven or dependency download problem:** use the included `mvnw.cmd`; the project-local Maven cache is kept under `.tools/repository`.
