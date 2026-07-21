# GymManager — Roadmap Spring Boot

Proyecto de aprendizaje progresivo para convertirme en backend developer Java,
usando como excusa un sistema de gestión de turnos de gimnasio (socios,
profesores, clases, reservas).

No es un CRUD plano: incluye reglas de negocio reales (control de cupo,
prevención de reservas duplicadas, cancelaciones con antelación mínima) que
dan sentido a cada capa técnica que se va incorporando.

## 🎯 Objetivo

Pasar de un manejo sólido de Java "core" a ser un backend developer completo:
Spring Boot + testing + Clean/Hexagonal Architecture + SOLID — construyendo
todo sobre el mismo proyecto para que cada fase se apoye en la anterior.

## 🗺️ Fases

| Fase | Contenido | Estado |
|---|---|---|
| 0 | Repaso de programación funcional (streams, Optional, records) | ✅ |
| 1 | Spring Boot clásico — entidades JPA, repos, controllers | ⬜ |
| 2 | Reglas de negocio, DTOs, validación, manejo de errores | ⬜ |
| 3 | Testing con JUnit 5 y Mockito | ⬜ |
| 4 | SOLID aplicado (refactor guiado) | ⬜ |
| 5 | Arquitectura Hexagonal / Clean Architecture | ⬜ |
| 6 | Pulido de backend (seguridad, scheduler, Testcontainers) | ⬜ |

## 🛠️ Stack

- Java
- Spring Boot / Spring Data JPA
- JUnit 5 + Mockito
- H2 (dev/test) — [agregar la que uses en prod]

## 📁 Estructura

Cada fase vive en su propia carpeta/branch (ajustar según cómo lo organices):