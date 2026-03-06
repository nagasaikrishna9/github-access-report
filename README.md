# GitHub Access Report

A simple Spring Boot app that connects to GitHub and shows you 
who has access to which repositories in an organization.

---

## What Does This App Do?

Imagine you are a manager and you want to know:
"Which of my team members can access which repositories?"

This app answers that question.

You just call one API with your organization name and it gives 
you a clean report like:

- Alice has admin access to backend-service
- Bob has read access to frontend-app
- Carol has write access to backend-service

---

## What You Need Before Running

- Java 17 installed
- Maven installed
- A GitHub account
- A GitHub Personal Access Token

---

## How to Get GitHub Token

1. Go to https://github.com/settings/tokens
2. Click "Generate new token (classic)"
3. Give it these permissions: repo, read:org, read:user
4. Copy the token (you only see it once!)

---

## How to Run The App

Step 1 - Clone the project
   git clone https://github.com/nagasaikrishna9/github-access-report.git

Step 2 - Go into the project folder
   cd github-access-report

Step 3 - Open this file and add your token
   src/main/resources/application.properties
   
   Change this line:
   github.token=your_github_token_here

Step 4 - Run the app
   mvn spring-boot:run

Step 5 - App is now running on
   http://localhost:8081

---

## How to Call the API

Open your browser and go to:

   http://localhost:8081/api/v1/report/{organization-name}

Example:
   http://localhost:8081/api/v1/report/microsoft

This will return a JSON report showing all users and 
their repository access inside that organization.

---

## API Response Example

{
  "organization": "test-org",
  "generatedAt": "2026-03-07T01:00:00",
  "totalRepositories": 2,
  "totalUsers": 1,
  "userAccessMap": {
    "john-doe": [
      {
        "repositoryName": "backend-service",
        "repositoryUrl": "https://github.com/test-org/backend-service",
        "accessLevel": "admin",
        "visibility": "private"
      },
      {
        "repositoryName": "frontend-app",
        "repositoryUrl": "https://github.com/test-org/frontend-app",
        "accessLevel": "write",
        "visibility": "private"
      }
    ]
  }
}

---

## All Available Endpoints

| Endpoint | What it does |
|----------|-------------|
| GET /api/v1/report/{orgName} | Full report for an organization |
| GET /api/v1/report/health | Check if app is running |

---

## Swagger UI (API Documentation)

You can also see and test all APIs visually here:
   http://localhost:8081/swagger-ui/index.html

---

## How Authentication Works

- You provide a GitHub token in application.properties
- The app automatically adds this token to every GitHub API request
- This is how GitHub knows who you are and what you can access
- Never share your token with anyone

---

## How The App Handles Large Organizations

GitHub only returns 100 results per page.
So if an organization has 500 repos, we need 5 pages.

This app automatically handles that by:
- Fetching page 1, page 2, page 3... until all data is loaded
- Fetching collaborators for all repos at the same time 
  (not one by one which would be very slow)

---

## Assumptions I Made

- The GitHub token must have repo, read:org and read:user permissions
- Organization name must be spelled correctly
- If a repo is not accessible, the app skips it and continues
- Token should never be pushed to GitHub for security reasons

---

## Project Structure

src/
├── client/         → Talks to GitHub API
├── config/         → Sets up authentication
├── controller/     → api layer
├── model/          → model layer (data)
└── service/        → Business logic
