# 🏢 Enterprise Asset Tracker

A full-stack, enterprise-grade web application built to manage, search, and track organizational hardware assets in real time. Features a dynamic frontend dashboard powered by a robust Spring Boot RESTful API backend and a MySQL relational database.

---

## 🚀 Features

* **Real-time Asset Management:** Create, view, update, and delete hardware assets seamlessly.
* **Dynamic Search & Filtering:** Instant client-side filtering by asset name, category, or status (`AVAILABLE`, `ASSIGNED`, `REPAIR`).
* **Input Validation:** Strict backend validation ensuring non-blank fields and state integrity.
* **RESTful Architecture:** Clean separation of concerns following standard REST principles and HTTP status codes.
* **Persisted Database:** MySQL integration via Spring Data JPA and Hibernate ORM.

---

## 🛠️ Tech Stack

* **Backend:** Java 25, Spring Boot 3.2, Spring Data JPA, Jakarta Validation
* **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)
* **Database:** MySQL
* **Build Tool:** Maven

---

## 📂 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── assettracker/
│   │           ├── controller/
│   │           │   └── AssetController.java
│   │           ├── entity/
│   │           │   └── Asset.java
│   │           ├── repository/
│   │           │   └── AssetRepository.java
│   │           └── EnterpriseAssetTrackerApplication.java
│   └── resources/
│       ├── static/
│       │   └── index.html
│       └── application.properties
└── test/