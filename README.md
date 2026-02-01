# 🧱 Hexagonal Architecture – Spring Boot OAuth2 Resource Server

Ce projet est une **POC (Proof of Concept)** d’une API REST Spring Boot implémentant :

- 🧩 **Architecture Hexagonale (Ports & Adapters)**
- 🔐 **Sécurité OAuth2 / OpenID Connect**
- 🪪 **Keycloak comme Identity Provider**
- 🧪 **API sécurisée via JWT (Resource Server)**
- 🗄️ **PostgreSQL**
- 📄 **OpenAPI / Swagger**

L’objectif est de **découpler totalement le métier de la sécurité et de l’infrastructure**, tout en utilisant des standards **enterprise-grade**.

---

## 🏛️ Architecture Hexagonale (Ports & Adapters)

### 🎯 Principe clé

> Le cœur métier ne dépend d’aucune technologie externe.

L’application est structurée autour de **ports (interfaces)** et **adapters (implémentations)**.

### 📦 Couches
┌──────────────────────────────┐
│ Infrastructure │
│ (REST, DB, Security, OAuth) │
└──────────────┬───────────────┘
│
┌──────────────▼───────────────┐
│ Application │
│ (Input / Output Ports) │
└──────────────┬───────────────┘
│
┌──────────────▼───────────────┐
│ Domain │
│ (Business Logic Core) │
└──────────────────────────────┘

---

### 🧠 Domain Layer
- Contient la logique métier
- Totalement indépendante de Spring, DB, Security
- Implémente les **Input Ports**

### 🔁 Application Layer
- Définit les **Use Cases**
- Déclare les **Input Ports** et **Output Ports**
- Orchestre le métier

### 🔌 Infrastructure Layer
- Adapters REST (controllers)
- Adapters JPA (PostgreSQL)
- Sécurité OAuth2 / Keycloak
- Mapping DTO ↔ Domain

---

## 🔐 Sécurité – OAuth2 & Keycloak

### 🧩 Pourquoi OAuth2 ?

Contrairement à un JWT “fait maison” :
- ❌ pas de génération de token côté backend
- ❌ pas de clé secrète stockée dans l’API
- ✅ tokens signés par un serveur d’identité externe
- ✅ standards OpenID Connect
- ✅ sécurité robuste et scalable

---

### 🪪 Rôle de Keycloak

Keycloak agit comme :
- **Identity Provider**
- **Authorization Server**
- **User & Role Manager**

Il émet :
- `access_token` (JWT)
- `refresh_token`

---

## 🔑 Flux d’authentification

1️⃣ L’utilisateur s’authentifie auprès de **Keycloak**  
2️⃣ Keycloak retourne un **JWT signé (RS256)**  
3️⃣ Le client appelle l’API avec :

```http
Authorization: Bearer <access_token>
```
4️⃣ Spring Security :

- vérifie la signature

- vérifie l’expiration

- vérifie l’issuer

- extrait les rôles

- autorise ou refuse l’accès

⚙️ Configuration Spring Security:
application.yml
spring.security.oauth2.resourceserver.jwt.issuer-uri: http://localhost:8081/realms/hexagonal-realm


👉 Cette configuration permet à Spring de :

- vérifier l’origine du token (iss)

- récupérer automatiquement les clés publiques

- valider la signature JWT


▶️ Lancer et tester le projet en local
---
🧩 Prérequis

Assure-toi d’avoir installé :

Java 21

Maven 3.9+

Docker & Docker Compose

PostgreSQL (local ou via Docker)

Keycloak (via Docker)

Git

⚙️ Configuration des variables d’environnement

Le projet utilise des variables d’environnement pour éviter de stocker des secrets dans le code.

Variables requises

Dans IntelliJ (Run → Edit Configurations → Environment variables) ou dans ton OS :

DB_HOST=localhost:5432
DB_NAME=hexagonal_project_oauth
DB_USERNAME=postgres
DB_PASSWORD=****


💡 Ces variables sont utilisées dans application.yml :

spring:
datasource:
url: jdbc:postgresql://${DB_HOST}/${DB_NAME}
username: ${DB_USERNAME}
password: ${DB_PASSWORD}

🐘 Lancer PostgreSQL en local (option Docker)

Si tu n’as pas PostgreSQL installé localement, tu peux le lancer avec Docker :

docker run -d \
--name postgres-hexagonal \
-p 5432:5432 \
-e POSTGRES_DB=hexagonal_project_oauth \
-e POSTGRES_USER=postgres \
-e POSTGRES_PASSWORD=**** \
postgres:15

🔐 Lancer Keycloak (OAuth2 Provider)

Keycloak est utilisé comme Authorization Server OAuth2 / OpenID Connect.

Démarrage via Docker compose:
docker compose up -d


➡️ Console Keycloak :
👉 http://localhost:8081

👉 Login : admin / admin

🔧 Configuration Keycloak (résumé)

Dans Keycloak :

1️⃣ Créer un Realm : hexagonal-realm
2️⃣ Créer un Client :

Client ID : hexagonal-api

Access Type : confidential

Direct Access Grants : ✅ enabled

Redirect URIs : *

3️⃣ Créer les rôles :

ROLE_USER

ROLE_ADMIN

4️⃣ Créer un utilisateur :

Email : yosra.sk@gmail.com

Password : mypassword

Assigner les rôles ROLE_USER et ROLE_ADMIN

🚀 Lancer l’application Spring Boot

Depuis la racine du projet :

mvn clean install
mvn spring-boot:run


Ou directement depuis IntelliJ (Run Application).

➡️ L’API démarre sur :
👉 http://localhost:8080

🔑 Tester l’authentification OAuth2
Récupérer un token Keycloak
curl --location --request POST \
'http://localhost:8081/realms/hexagonal-realm/protocol/openid-connect/token' \
--header 'Content-Type: application/x-www-form-urlencoded' \
--data-urlencode 'client_id=hexagonal-api' \
--data-urlencode 'username=yosra.sk@gmail.com' \
--data-urlencode 'password=mypassword' \
--data-urlencode 'grant_type=password'


📥 Réponse :

access_token → à utiliser pour appeler l’API

expires_in → durée de validité (en secondes)

refresh_token

🔒 Appeler une API sécurisée
curl --location --request GET 'http://localhost:8080/v1/products' \
--header 'Authorization: Bearer <ACCESS_TOKEN>'


📌 Sans token → 401 Unauthorized
📌 Avec token valide → 200 OK

📚 Documentation OpenAPI / Swagger

Une fois l’application lancée :

👉 http://localhost:8080/swagger-ui.html