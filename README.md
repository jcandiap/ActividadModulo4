# 📡 Gestión de Servicios de Telecomunicaciones - Actividad Modular 4

![Status](https://img.shields.io/badge/status-Active-success.svg)
![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)

> Proyecto de aplicación de consola en Java para la gestión y cálculo de costos de servicios de telecomunicaciones, aplicando fuertemente los principios de la Programación Orientada a Objetos (POO).

---

## 📋 Descripción

Este proyecto pone en práctica los conocimientos adquiridos durante el Módulo 4, enfocándose en el diseño e implementación de un modelo de clases robusto en Java para simular un sistema de gestión para una empresa de telecomunicaciones.

El objetivo principal es administrar la información de **clientes** y los **servicios contratados** (Internet, Telefonía y Televisión), permitiendo registrar planes, asignar servicios y calcular los costos totales a pagar mediante el uso de herencia, polimorfismo e interfaces.

### ✨ Características Principales

*   **🧩 Modelo Orientado a Objetos:** Diseño eficiente con jerarquía de clases para representar los servicios (`Service` como base, derivando en `Internet`, `Telephony`, `Television`).
*   **💻 Menú Interactivo por Consola:** Interfaz CLI intuitiva que permite interactuar con la lógica de negocio en tiempo real.
*   **🔄 Desacoplamiento con Interfaces:** Uso de la interface `Notificator` para la emisión de mensajes, lo que permite cambiar la salida (ej: imprimir en consola, enviar un correo) sin afectar la lógica principal de cálculo.
*   **🧮 Cálculo Dinámico:** Cada tipo de servicio encapsula su propia información y lógica para reportar su costo mensual, simplificando la operación del sistema central.
*   **☕ Estándares de Java:** Código limpio utilizando buenas prácticas de POO y características de Java moderno.

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Descripción |
| :--- | :--- |
| **Java 17** | Lenguaje de programación orientado a objetos principal del desarrollo. |
| **Maven** | Herramienta de automatización, compilación y gestión de dependencias. |
| **JUnit** | Framework utilizado para el desarrollo y ejecución de pruebas unitarias. |
| **Git** | Control de versiones. |

---

## 📂 Estructura del Proyecto

```text
ActividadModulo4/
├── src/
│   ├── main/java/cl/sense/
│   │   ├── model/         # 📦 Clases de modelo y dominio de negocio
│   │   ├── service/       # ⚙️ Lógica de aplicación y gestión central
│   │   └── Main.java      # 🚀 Clase principal con menú CLI interactivo
│   └── test/java/cl/sense/# 🧪 Pruebas unitarias para validar la lógica
├── pom.xml                # 📄 Archivo de configuración de Maven
└── README.md              # 📖 Documentación del proyecto
```

---

## 🔧 Instalación y Uso

Para desplegar y probar la aplicación en tu entorno local, asegúrate de tener instalado Java (JDK 17+) y Maven. Sigue estos pasos:

1.  **Compilar el proyecto:**
    Limpia y compila el proyecto usando Maven para asegurar que todas las dependencias y clases estén al día.
    ```bash
    mvn clean compile
    ```

2.  **Ejecutar la aplicación:**
    Puedes ejecutar la clase principal directamente usando el plugin `exec` de Maven:
    ```bash
    mvn exec:java -Dexec.mainClass="cl.sense.Main"
    ```

3.  **Interactuar con el Menú:**
    Una vez en ejecución, utiliza los números del teclado para navegar por las opciones: crear un cliente, asignarle planes de internet, televisión o telefonía, y calcular su total a pagar mensual.

---

## 👨‍💻 Autor

**José Candia**
*   🔗 **LinkedIn:** [linkedin.com/in/jcandiap](https://www.linkedin.com/in/jcandiap/)
*   🐙 **GitHub:** [github.com/jcandiap](https://github.com/jcandiap)
*   📧 **Email:** [joescandia@gmail.com](mailto:joescandia@gmail.com)
