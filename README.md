# Java DevOps Demo Project

A simple Spring Boot web app set up with a full CI/CD deployment pipeline,
mirroring a typical MLOps-style setup but for a Java application.

## Structure

```
java-devops-project/
├── src/main/java/com/example/demo/
│   ├── DemoApplication.java   # Spring Boot entrypoint
│   └── HomeController.java    # Web + health endpoints
├── src/main/resources/
│   ├── application.properties
│   ├── templates/index.html
│   └── static/style.css
├── pom.xml                    # Maven build file
├── Dockerfile                 # Multi-stage build for the app
├── custom_jenkins/Dockerfile  # Custom Jenkins agent image
├── Jenkinsfile                # CI/CD pipeline (build -> Docker -> GKE)
├── deployment.yaml            # Kubernetes Deployment + Service
├── .dockerignore
└── .gitignore
```

## Run locally

```bash
mvn spring-boot:run
```
App serves on `http://localhost:5000`.

## Build and run with Docker

```bash
docker build -t java-app .
docker run -p 5000:5000 java-app
```

## CI/CD Pipeline

The `Jenkinsfile` does the following on every push to `main`:
1. Clones the repo from GitHub
2. Builds and tests with Maven
3. Builds a Docker image and pushes it to GCP Artifact Registry
4. Deploys the image to a GKE cluster using `deployment.yaml`

Update `GCP_PROJECT`, the Artifact Registry path, and the cluster name/region
in the `Jenkinsfile` and `deployment.yaml` to match your own GCP setup.
