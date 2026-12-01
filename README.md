# Dockerized Spring Boot Microservice on AWS ECS

A hands-on cloud engineering project demonstrating how to build a Java Spring Boot REST microservice, containerize it using Docker, publish the Docker image to Amazon Elastic Container Registry (ECR), and deploy it using Amazon Elastic Container Service (ECS).

This project was completed as part of my **AWS Solutions Architect Associate (SAA-C03) learning roadmap**, gaining practical experience with containerization and AWS container services.

## Project Overview

The project implements an Employee REST API using Spring Boot. The application is packaged into a Docker image and stored in a private Amazon ECR repository before being deployed through Amazon ECS.

The deployed application was tested using Postman to verify that the containerized REST API was accessible and returning the expected JSON responses.

## Architecture

```mermaid
flowchart TD
    A[Spring Boot Employee API] --> B[Maven Build]
    B --> C[Executable JAR]
    C --> D[Docker Image]
    D --> E[Amazon ECR]
    E --> F[Amazon ECS]
    F --> G[ECS Cluster]
    G --> H[Task Definition]
    H --> I[ECS Service]
    I --> J[Running Container]
    K[Postman Client] --> L[Public IP : 8080]
    L --> J
    J --> M[JSON API Response]
```

## Technology Stack

| Category | Technology |
|---|---|
| Programming Language | Java 21 |
| Framework | Spring Boot |
| Build Tool | Apache Maven |
| Containerization | Docker |
| Container Registry | Amazon ECR |
| Container Orchestration | Amazon ECS |
| API Testing | Postman |
| Cloud Platform | Amazon Web Services |

## Application Structure

The application follows a layered architecture, separating REST API handling, service logic, and data representation.

```text
src/
├── main/
│   ├── java/
│   │   └── com/mizsaaecs/dockermicroservice/
│   │       ├── controller/
│   │       │   └── EmployeeController.java
│   │       ├── dto/
│   │       │   └── EmployeeDto.java
│   │       ├── dto/impl/
│   │       │   └── EmployeeServiceImpl.java
│   │       ├── service/
│   │       │   └── EmpolyeeService.java
│   │       └── DockerExampleMicroserviceApplication.java
│   └── resources/
│       └── application.properties
└── test/
```

## API Endpoint

The application exposes an employee retrieval endpoint.

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees/{emp-id}` | Retrieve employee details by ID |

Example request:

```http
GET /api/employees/1
```

Example response:

```json
{
  "id": 1,
  "name": "Example Employee",
  "email": "employee@example.com",
  "dept": "IT"
}
```

The application uses sample employee records stored in memory through an ArrayList. No persistent database is configured in this implementation.

## Implementation Workflow

### 1. Spring Boot Microservice Development

- Created a Spring Boot application using Java.
- Implemented an Employee REST controller.
- Separated service interfaces and implementation.
- Created an Employee DTO for API responses.
- Configured sample employee records.

### 2. Build and Local Testing

- Built the application using Apache Maven.
- Generated an executable JAR file.
- Started the Spring Boot application locally.
- Tested API endpoints using Postman.
- Verified successful HTTP 200 OK responses for employee records.

Build command:

```bash
./mvnw clean package
```

### 3. Docker Containerization

Created a Dockerfile to package the Spring Boot application into a Docker image.

The Dockerfile uses:

```dockerfile
FROM eclipse-temurin:21-jre-alpine
VOLUME /tmp
COPY target/docker-example-microservice-0.0.1-SNAPSHOT.jar docker-example-microservice.jar
ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/docker-example-microservice.jar"]
```

Build the Docker image:

```bash
docker build -t docker-example-ms .
```

The resulting image was approximately 95 MB.

### 4. Amazon ECR Integration

Created a private Amazon Elastic Container Registry repository named:

```text
docker-example-ms
```

The following steps were performed:

- Created the private ECR repository.
- Authenticated Docker with Amazon ECR.
- Tagged the locally built Docker image.
- Pushed the image to the ECR repository.
- Verified the uploaded image and its `latest` tag.

Authenticate Docker:

```bash
aws ecr get-login-password --region us-east-1 | \
docker login --username AWS \
--password-stdin <AWS_ACCOUNT_ID>.dkr.ecr.us-east-1.amazonaws.com
```

Tag the Docker image:

```bash
docker tag docker-example-ms:latest \
<AWS_ACCOUNT_ID>.dkr.ecr.us-east-1.amazonaws.com/docker-example-ms:latest
```

Push the image:

```bash
docker push \
<AWS_ACCOUNT_ID>.dkr.ecr.us-east-1.amazonaws.com/docker-example-ms:latest
```

Replace `<AWS_ACCOUNT_ID>` with your own AWS account ID when executing the commands. Never commit AWS credentials or sensitive configuration.

### 5. Amazon ECS Deployment

Deployed the containerized application using Amazon Elastic Container Service.

Implementation steps:

- Created an ECS cluster named `ProdCluster`.
- Created an ECS task definition named `docker-example-ms`.
- Configured the container image using the private ECR repository.
- Configured the container to use port `8080`.
- Created an ECS service named `docker-example-ms-service`.
- Launched the application as an ECS task.
- Verified that the task reached the `RUNNING` state.

### 6. Testing the Deployed Microservice

After deployment, the application was tested using Postman through the public IP address associated with the running ECS task.

Example request:

```http
GET http://<TASK_PUBLIC_IP>:8080/api/employees/1
```

Validation included:

- Successful connectivity to the deployed application.
- HTTP 200 OK responses.
- JSON employee data returned by the containerized application.
- Testing employee records using different employee IDs.

### 7. AWS Resource Cleanup

After completing the deployment and testing exercise, the ECS cluster was deleted as part of resource cleanup.

This helped avoid leaving unnecessary cloud resources running after the hands-on exercise.

## Project Results

| Component | Result |
|---|---|
| Spring Boot application | Successfully implemented |
| Local API testing | Successful |
| Docker image build | Successful |
| Amazon ECR repository | Created |
| Docker image push | Successful |
| ECS cluster | Created |
| ECS task definition | Created |
| ECS service | Created |
| Container deployment | Running |
| Remote API testing | HTTP 200 OK |
| ECS cleanup | Completed |

## Key Learnings

Through this hands-on project, I gained practical exposure to:

- Developing RESTful microservices using Spring Boot.
- Building Java applications with Apache Maven.
- Containerizing Java applications using Docker.
- Understanding Dockerfiles and container image workflows.
- Publishing container images to Amazon ECR.
- Understanding ECS clusters, task definitions, tasks, and services.
- Deploying containerized applications on AWS.
- Testing remotely deployed applications using Postman.
- Managing and cleaning up AWS cloud resources.

## Screenshots

Screenshots documenting the implementation and deployment process will be maintained in the `screenshots/` directory.

The evidence includes:

- Spring Boot application structure.
- Postman API testing.
- Docker image build.
- Amazon ECR repository and image details.
- ECS cluster and task definition.
- Running ECS task and deployed API testing.
- AWS resource cleanup.

## Learning Resource and Credits

This project was completed by following a hands-on tutorial covering Docker on AWS and deploying a Spring Boot microservice using Amazon ECS.

**Original YouTube Tutorial:**

[Docker on AWS – Building and Deploying a Spring Boot Microservice on Amazon ECS](https://www.youtube.com/watch?v=gsfKVa2-GtI)

The tutorial covers:

- Docker fundamentals and typical Docker workflows.
- AWS container services: ECS, ECR, Fargate and EKS.
- ECS tasks, task definitions and services.
- IAM roles for ECS.
- Spring Boot microservice development.
- Docker image creation and publishing to ECR.
- ECS deployment and application testing.
- Introduction to ELB integration and ECS service autoscaling.

This repository documents my hands-on implementation and the technical concepts learned through the exercise.

## Author

**Mizhab Mujeeb NP**

Aspiring Cloud Engineer | DevOps Engineer | Linux Engineer

- GitHub: [EmperorWhiteBeard](https://github.com/EmperorWhiteBeard)
- LinkedIn: [mizhabnp](https://linkedin.com/in/mizhabnp)

---

*This is an educational hands-on project completed as part of my AWS Solutions Architect Associate learning roadmap. The implementation uses sample in-memory employee data and is not intended to be a production-ready employee management system.*
