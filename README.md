# JobConnect Job Portal

**Developed by Pavithra Koduru**

## Live demo

**https://jobconnect-java-demo.onrender.com**

This is a no-cost demonstration deployment on Render Free. It may take about a minute to wake after 15 minutes without traffic. The demo uses an in-memory H2 database, so accounts and applications reset whenever the service sleeps or restarts. The full project, including MySQL support, is in [`JobConnect_New`](./JobConnect_New/). See its [README](./JobConnect_New/README.md) for local setup and database options.

## Current complete implementation

The complete Java 21 / Spring Boot job portal is in [`JobConnect_New`](./JobConnect_New/). It provides seeker registration and login with BCrypt password hashing, searchable listings, job details, applications, a seeker dashboard, and an admin dashboard for managing listings. It uses Thymeleaf and creates tables automatically with JPA.

## Project structure

- `JobConnect_New/` — current complete implementation, deployment Dockerfile, and setup instructions.
- Root-level source files — original project version.

## Author

**Pavithra Koduru**  
B.Tech – Artificial Intelligence and Data Science  
[GitHub profile](https://github.com/pavi15-koduru)
