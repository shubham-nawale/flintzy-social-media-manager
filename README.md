# Flintzy – Social Media Management Backend

## Overview

This project is a **Spring Boot backend application** that allows users to:

* Authenticate using **Google OAuth**
* Secure all APIs using **JWT (stateless authentication)**
* Link their **Facebook Pages** using Facebook Graph APIs
* Publish posts to linked Facebook Pages on behalf of the user

The application is designed with a **clean, scalable architecture**, focusing on security, separation of concerns, and real-world backend practices.

---

## Tech Stack

* **Java 17**
* **Spring Boot 3.x**
* Spring Security (JWT, stateless)
* Spring Data JPA (Hibernate)
* MySQL 8
* Facebook Graph API
* Google OAuth (ID Token verification)
* Maven
* Lombok

---

## Architecture Overview

```
Controller  →  Service  →  External Client / Repository
                  ↓
              Domain Entities
```

### Key Design Principles

* Stateless authentication (JWT only, no sessions)
* External API calls isolated in client classes
* Thin controllers, business logic in services
* Platform-agnostic social account model (Facebook today, extensible later)

---

## Authentication Flow (Google Login)

1. Client authenticates with Google and receives a **Google ID Token**
2. Client sends ID Token to backend:

   ```
   POST /auth/google
   ```
3. Backend:

    * Verifies ID token with Google
    * Validates `aud` and `email_verified`
    * Creates or fetches user
    * Issues **JWT**
4. Client uses JWT to access all secured APIs

> No passwords are stored.
> Backend does not redirect to Google.

---

## Facebook Integration Flow

1. User generates a **Facebook User Access Token** (via Facebook Login / Graph Explorer)
2. Client sends token to backend:

   ```
   POST /facebook/pages/link
   ```
3. Backend:

    * Calls `GET /me/accounts`
    * Retrieves managed pages
    * Stores **Page Access Tokens**
4. When publishing a post:

    * Backend uses **Page Access Token**
    * Calls `POST /{page-id}/feed`

> Posts are **never published using user access tokens**

---

## API Endpoints

### Authentication

```
POST /auth/google
```

### Facebook

```
POST /facebook/pages/link
POST /facebook/pages/{pageId}/posts
```

All endpoints except `/auth/**` require a valid JWT.

---

## CURL Examples

### 1️⃣ Google Login

```bash
curl -X POST http://localhost:8080/auth/google \
-H "Content-Type: application/json" \
-d '{"idToken":"GOOGLE_ID_TOKEN"}'
```

Response:

```json
{
  "token": "JWT_TOKEN"
}
```

---

### 2️⃣ Link Facebook Pages

```bash
curl -X POST http://localhost:8080/facebook/pages/link \
-H "Authorization: Bearer JWT_TOKEN" \
-H "Content-Type: application/json" \
-d '{"userAccessToken":"FACEBOOK_USER_ACCESS_TOKEN"}'
```

Response:

```json
[
  {
    "pageId": "968057239717005",
    "pageName": "Flintzy Test Page"
  }
]
```

---

### 3️⃣ Publish Post to Facebook Page

```bash
curl -X POST http://localhost:8080/facebook/pages/968057239717005/posts \
-H "Authorization: Bearer JWT_TOKEN" \
-H "Content-Type: application/json" \
-d '{"message":"Hello from Flintzy Backend"}'
```

If successful, the post appears on the Facebook Page timeline.

---

## Database Setup

### Create Database

```sql
CREATE DATABASE flintzy_db;
```

### Tables Used

* `users`
* `social_accounts`
* `facebook_pages`

A sample schema and data are provided in:

```
db_dump.sql
```

---

## Security Notes

* All APIs are secured using **JWT**
* No session or cookies are used
* Page ownership is validated before publishing posts
* Unauthorized access returns proper HTTP status codes

---

## Assumptions & Limitations

* Facebook access tokens are stored **in plaintext** for assignment simplicity
  (In production, tokens should be encrypted or stored in a vault)
* Token refresh flows are **not implemented**
* Facebook permissions are assumed to be pre-granted in development mode
* No UI or frontend is included
* Error handling is implemented at API level, not UI level

---

## How to Run the Application

1. Set environment variables:

```
DB_USERNAME=your_db_user
DB_PASSWORD=your_db_password
jwt.secret=your_32_char_secret
google.client-id=your_google_client_id
```

2. Start MySQL and create database
3. Run application:

```bash
mvn spring-boot:run
```

4. Test APIs using CURL or Postman

---

## Final Notes

This project focuses on **backend correctness, security, and scalability**, rather than UI or excessive features.
The architecture is intentionally extensible for future platforms like Instagram or YouTube.


