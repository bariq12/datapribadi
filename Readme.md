# Aplikasi Data Pribadi

Aplikasi Data Pribadi adalah aplikasi CRUD sederhana berbasis **Java Spring Boot (JDK 8)** yang digunakan untuk mengelola data pribadi/karyawan seperti **NIK, Nama Lengkap, Jenis Kelamin, Tanggal Lahir, Alamat, dan Negara**.

Aplikasi ini dibuat sebagai contoh implementasi **Spring Boot + JPA (Hibernate) + MySQL** dengan frontend **HTML, Bootstrap, dan jQuery**.

---

## ✨ Fitur Aplikasi
- CRUD Data (Create, Read, Update, Delete)
- Pencarian data berdasarkan **NIK atau Nama**
- Validasi field wajib (NIK & Nama)
- REST API Backend
- Tampilan sederhana & responsif

---

## 🖼️ Tampilan Aplikasi

![Screenshot Aplikasi](ss.jpg)

---

## 🛠️ Teknologi yang Digunakan
- Java JDK 8
- Spring Boot 2.5.14
- Spring Data JPA (Hibernate)
- Maven
- MySQL (XAMPP)
- Bootstrap 5
- jQuery

---

## 📂 Struktur Project

datapribadi
├── src
│ └── main
│ ├── java
│ │ └── com.example.datapribadi
│ │ ├── controller
│ │ ├── model
│ │ ├── repository
│ │ └── DatapribadiApplication.java
│ └── resources
│ ├── static
│ │ └── index.html
│ └── application.properties
├── pom.xml
├── README.md
└── ss.jpg

---

## 🗄️ Struktur Database MySQL

```sql
CREATE DATABASE datapribadi;

USE datapribadi;

CREATE TABLE data_pribadi (
    nik BIGINT PRIMARY KEY,
    nama_lengkap VARCHAR(100) NOT NULL,
    jenis_kelamin VARCHAR(10),
    tanggal_lahir DATE,
    alamat TEXT,
    negara VARCHAR(50)
);
