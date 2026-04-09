# Bisutería Hechos con Amor

Aplicación Android para la gestión de una tienda de bisutería.

## Descripción

App móvil desarrollada en Android que permite gestionar el inventario de productos y el registro de ventas de una tienda de bisutería.

## Características

- **Autenticación**: Inicio de sesión y registro de usuarios
- **Gestión de Productos**: Agregar, visualizar y administrar productos de bisutería
- **Registro de Ventas**: Control y registro de ventas realizadas
- **Panel Principal**: Vista general del negocio

## Estructura del Proyecto

```
app/src/main/java/com/evidencia/bisuteriahechosconamor/
├── LoginActivity.java        # Pantalla de inicio de sesión
├── RegisterActivity.java    # Pantalla de registro
├── MainActivity.java        # Activity principal con navegación
├── HomeFragment.java        # Fragmento del panel principal
├── ProductsFragment.java    # Fragmento de gestión de productos
├── SalesFragment.java       # Fragmento de ventas
├── ProductAdapter.java      # Adaptador para lista de productos
├── SaleAdapter.java         # Adaptador para lista de ventas
└── data/
    ├── model/
    │   ├── Product.java     # Modelo de producto
    │   ├── Sale.java        # Modelo de venta
    │   └── User.java        # Modelo de usuario
    └── repository/
        ├── LoginRepository.java
        ├── ProductRepository.java
        └── SaleRepository.java
```

## Requisitos

- Android Studio
- JDK 17+
- Gradle 8.x

## Instalación

1. Clonar el repositorio
2. Abrir el proyecto en Android Studio
3. Ejecutar en un emulador o dispositivo Android

## Tecnologías

- Java
- Android SDK
- Material Design

## Licencia

Proyecto académico - EVidencia