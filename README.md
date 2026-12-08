# Research Paper Recommendation & Citation Management Platform

A full-stack research paper recommendation and citation management platform built using **Java, Spring Boot, React, and PostgreSQL**.

The project demonstrates Object-Oriented Analysis and Design (OOAD), MVC architecture, SOLID principles, RESTful APIs, design patterns, JWT authentication, and Docker-based containerization.

## Technology Stack

| Layer | Technologies |
|---|---|
| Backend | Java 17, Spring Boot 3, Spring MVC |
| Security | Spring Security, JWT |
| Frontend | React, JavaScript, Axios, Material UI |
| Database | PostgreSQL (default), MySQL (supported via configuration) |
| ORM | Hibernate, Spring Data JPA |
| API | REST APIs, Swagger/OpenAPI |
| Containerization | Docker, Docker Compose |
| Web Server | Nginx |
| Build Tools | Maven, npm |
| Version Control | Git, GitHub |

## Key Features

- **Research Paper Management:** Search and filter research papers by domain, year, author, and keywords.
- **Content-Based Recommendations:** Recommend research papers using user interaction history and paper metadata.
- **Citation Management:** Generate citations in APA and IEEE formats.
- **Personal Library:** Save papers and manage personal research collections.
- **Reading Progress Tracking:** Track paper reading status from NOT_STARTED to IN_PROGRESS and COMPLETED.
- **Feedback and Ratings:** Submit feedback and ratings for research papers.
- **Role-Based Access Control:** Support for Researcher, Curator, and Admin roles.
- **Authentication and Authorization:** Secure user authentication using Spring Security and JWT.
- **Admin Dashboard:** User listing and basic usage reports.

## Repository Structure

```text
Research-Paper-Recommendation-and-Citation-Platform/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── Dockerfile
│   ├── .dockerignore
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── Dockerfile
│   ├── .dockerignore
│   ├── nginx.conf
│   ├── package.json
│   └── package-lock.json
│
├── docs/
│   ├── DATABASE_SCHEMA.md
│   ├── API_SAMPLES.md
│   └── UML_DIAGRAMS.md
│
├── docker-compose.yml
└── README.md
```

## Application Architecture

The application follows a three-tier architecture:

1. **Presentation Layer:** React frontend served through Nginx.
2. **Application Layer:** Spring Boot backend exposing REST APIs.
3. **Data Layer:** PostgreSQL database managed through Hibernate/JPA.

### Dockerized Architecture

The application runs using three independent Docker containers connected through a Docker network.

| Service | Technology | Container Port | Host Port |
|---|---|---:|---:|
| Frontend | React + Nginx | 80 | 3000 |
| Backend | Spring Boot | 8080 | 8080 |
| Database | PostgreSQL 16 | 5432 | 5433 |

Nginx serves the production React build and acts as a reverse proxy, forwarding `/api/` requests to the Spring Boot backend.

PostgreSQL data is persisted using a Docker named volume.

## Running the Application Using Docker (Recommended)

The application is containerized using Docker and Docker Compose. This allows the frontend, backend, and database to run together without requiring separate manual installation and configuration of each service.

### Prerequisites

- Docker Desktop installed and running
- Git

### 1. Clone the repository

```bash
git clone https://github.com/KavanaSH/Research-Paper-Recommendation-and-Citation-Platform.git

cd Research-Paper-Recommendation-and-Citation-Platform
```

### 2. Build and start the containers

```bash
docker compose up --build -d
```

This command:

- Builds the Spring Boot backend Docker image.
- Builds the React frontend Docker image.
- Pulls the PostgreSQL image if it is not already available locally.
- Creates a Docker network for inter-container communication.
- Creates a persistent PostgreSQL volume.
- Starts all three application containers.

### 3. Verify running containers

```bash
docker compose ps
```

Expected services:

- `ooad-frontend`
- `ooad-backend`
- `ooad-postgres`

The PostgreSQL container should show a healthy status after its health check succeeds.

### 4. Access the application

| Component | URL |
|---|---|
| Frontend | http://localhost:3000 |
| Backend | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI Specification | http://localhost:8080/v3/api-docs |

### 5. View container logs

View all service logs:

```bash
docker compose logs -f
```

View individual service logs:

```bash
docker compose logs -f backend
docker compose logs -f frontend
docker compose logs -f db
```

### 6. Stop the application

```bash
docker compose down
```

This removes the containers and Docker network while retaining the PostgreSQL named volume.

To start the application again:

```bash
docker compose up -d
```

**Important:** Avoid using `docker compose down -v` unless you intentionally want to delete the PostgreSQL volume and its stored data.

### Dockerization Features Implemented

- Multi-stage Docker builds for the Spring Boot backend.
- Multi-stage Docker builds for the React frontend.
- Separate containers for frontend, backend, and PostgreSQL.
- Docker Compose for multi-container orchestration.
- Nginx for serving the React production build.
- Nginx reverse proxy for backend API communication.
- Docker networking for inter-container communication.
- Persistent PostgreSQL storage using Docker volumes.
- PostgreSQL health checks and service startup dependencies.
- Port mapping to access services from the host machine.

## Running the Application Locally (Without Docker)

Developers can also run the backend and frontend separately for development.

### Prerequisites

- Java 17
- Maven
- Node.js and npm
- PostgreSQL or MySQL

### 1. Database Setup

For PostgreSQL, create the database and user:

```sql
CREATE DATABASE rag_platform;

CREATE USER rag_user WITH PASSWORD 'rag_pass';

GRANT ALL PRIVILEGES ON DATABASE rag_platform TO rag_user;
```

Configure the database connection in:

`backend/src/main/resources/application.yml`

### 2. Run the Backend

```bash
cd backend

mvn clean spring-boot:run
```

Backend runs at:

http://localhost:8080

### 3. Run the Frontend

Open another terminal:

```bash
cd frontend

npm install

npm run dev
```

Frontend runs at:

http://localhost:5173

## Default Roles and Demo Accounts

### Supported Roles

- `ROLE_RESEARCHER`
- `ROLE_CURATOR`
- `ROLE_ADMIN`

### Demo Accounts

The application initializes demo users through its database seeding mechanism.

| Role | Email | Password |
|---|---|---|
| Admin | admin@demo.com | Admin@123 |
| Curator | curator@demo.com | Curator@123 |
| Researcher | user@demo.com | User@123 |

**Security note:** These are development/demo credentials only. Change them before any public or production deployment. Never store real passwords or JWT secrets in a public repository.

## Design Patterns Implemented

The project applies several object-oriented design patterns to improve modularity, extensibility, and maintainability.

| Design Pattern | Implementation | Purpose |
|---|---|---|
| Factory | `CitationFormatterFactory` | Creates APA and IEEE citation formatters |
| Strategy | `RecommendationStrategy`, `ContentBasedRecommendationStrategy` | Encapsulates recommendation algorithms |
| Observer | `UserInteractionRecordedEvent` and listener | Updates recommendations in response to user interactions |
| Proxy | `CachingRecommendationServiceProxy` | Wraps the recommendation service to provide caching |
| Adapter | `ExternalMetadataAdapter`, `CrossrefMetadataAdapter` | Integrates external research metadata sources |

## OOAD and UML Mapping

The project demonstrates Object-Oriented Analysis and Design through the following components:

- **Use Case Diagrams:** Represent interactions between Researchers, Curators, and Administrators.
- **Class Diagrams:** Represent entities, models, service abstractions, and relationships.
- **MVC Architecture:** REST controllers handle incoming requests, services implement business logic, and repositories manage persistence.
- **Activity Flows:** Search → View Details → Save Paper → Track Reading Progress → Receive Recommendations.
- **State Transitions:** Library item reading status follows `NOT_STARTED → IN_PROGRESS → COMPLETED`.

### Documentation

- `docs/DATABASE_SCHEMA.md` – Database schema documentation.
- `docs/API_SAMPLES.md` – REST API examples.
- `docs/UML_DIAGRAMS.md` – UML diagrams.
- `backend/src/main/resources/schema.sql` – Database schema SQL.

## API Documentation

Swagger/OpenAPI documentation is available at:

```text
http://localhost:8080/swagger-ui.html
```

The OpenAPI specification is available at:

```text
http://localhost:8080/v3/api-docs
```

For protected endpoints:

1. Register or log in through the authentication API.
2. Obtain the JWT access token from `/api/login`.
3. Use the Swagger **Authorize** option.
4. Enter the token using the `Bearer <token>` format.

## Future Improvements

- Deploy the application to a cloud platform.
- Publish Docker images to Docker Hub.
- Implement CI/CD pipelines using GitHub Actions.
- Add automated backend and frontend testing.
- Introduce monitoring and centralized logging.
- Improve production secret management and database security.
- Explore Kubernetes for container orchestration and scaling.

## Learning Outcomes

This project demonstrates practical implementation of:

- Object-Oriented Programming and OOAD.
- SOLID design principles.
- MVC architecture and layered application design.
- Java and Spring Boot backend development.
- React frontend development.
- REST API development and integration.
- JWT authentication and role-based authorization.
- PostgreSQL database management and Hibernate/JPA.
- Design patterns including Factory, Strategy, Observer, Proxy, and Adapter.
- Docker images, containers, and multi-stage builds.
- Docker Compose, networking, volumes, and health checks.
- Nginx reverse proxy configuration.

---

**Project:** Research Paper Recommendation & Citation Management Platform

**Repository:** https://github.com/KavanaSH/Research-Paper-Recommendation-and-Citation-Platform
