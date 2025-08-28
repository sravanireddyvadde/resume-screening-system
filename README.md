# AI-Powered Resume Screening System (Java + Spring Boot)

**Overview**
A demo project that parses resumes (PDF/DOCX) using Apache Tika, stores them in MongoDB, and ranks candidates for job descriptions using TF-IDF cosine similarity.

## Tech Stack
- Java 17
- Spring Boot
- MongoDB
- Apache Tika (for resume parsing)

## Run
1. Ensure MongoDB is running locally or update `application.properties` to point to your MongoDB.
2. Build and run:
```bash
mvn clean package
mvn spring-boot:run
```
API base: http://localhost:8080/api/v1

## Endpoints
- `POST /api/v1/resume/upload` - multipart file upload (resume) with param `candidateId`
- `POST /api/v1/job/add` - add job description JSON: `{ "jobId":"j1", "title":"Java Dev", "description":"Java Spring Boot AWS" }`
- `GET /api/v1/rank?jobId=j1` - returns ranked candidates with score
