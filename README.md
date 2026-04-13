# Proyectos Java - Corte 2 Semestre 2

Este repositorio contiene 3 proyectos Java completos que cubren temas críticos de programación concurrente, arquitectura de software y desarrollo de interfaces gráficas.

---

## 📋 Proyecto 1: Ejercicios de Threads (Hilos)

Ubicación: `1_Ejercicios_Threads/`

### Descripción
5 ejercicios progresivos que enseñan desde conceptos básicos hasta patrones avanzados de multi-threading.

### Ejercicios Incluidos

1. **Ejercicio1_ThreadSimple.java**
   - Concepto básico de Thread
   - Crear y ejecutar un thread simple
   - Uso de `start()` y `sleep()`

2. **Ejercicio2_MultipleThreads.java**
   - Múltiples threads ejecutándose en paralelo
   - Sincronización básica con `join()`
   - Simulación de tareas concurrentes

3. **Ejercicio3_SincronizacionObjeto.java**
   - Sincronización con métodos `synchronized`
   - Acceso seguro a recursos compartidos
   - Caso de uso: Operaciones bancarias

4. **Ejercicio4_ProductorConsumidor.java**
   - Patrón Productor-Consumidor
   - Uso de `wait()` y `notifyAll()`
   - Sincronización con cola compartida

5. **Ejercicio5_PoolThreads.java**
   - ExecutorService y ThreadPool
   - Gestión eficiente de threads
   - Best practices modernas

### ¿Cómo ejecutar?
```bash
cd 1_Ejercicios_Threads

# Compile
javac Ejercicio1_ThreadSimple.java
javac Ejercicio2_MultipleThreads.java
javac Ejercicio3_SincronizacionObjeto.java
javac Ejercicio4_ProductorConsumidor.java
javac Ejercicio5_PoolThreads.java

# Ejecutar
java Ejercicio1_ThreadSimple
java Ejercicio2_MultipleThreads
java Ejercicio3_SincronizacionObjeto
java Ejercicio4_ProductorConsumidor
java Ejercicio5_PoolThreads
```

---

## 🏗️ Proyecto 2: CRUD con Arquitectura de Capas

Ubicación: `2_CRUD_Arquitectura/`

### Descripción
Aplicación CRUD completa de Usuarios con arquitectura de capas, principios SOLID y GUI con Swing.

### Características
- **Arquitectura de Capas:**
  - `model/` - Entidades (Usuario)
  - `repository/` - Acceso a datos (interfaces e implementación)
  - `service/` - Lógica de negocio
  - `ui/` - Interfaz gráfica

- **Principios SOLID:**
  - **S**ingle Responsibility: Cada clase tiene una responsabilidad única
  - **O**pen/Closed: Abierto para extensión, cerrado para modificación
  - **L**iskov Substitution: Implementación de interfaces consistentes
  - **I**nterface Segregation: Interfaces específicas
  - **D**ependency Inversion: Inyección de dependencias

- **Base de Datos:**
  - SQLite con persistencia automática
  - Validación de restricciones (Email único)
  - Esquema con tablas estructuradas

- **GUI con Swing:**
  - Interfaz intuitiva con tabla interactiva
  - Operaciones CRUD completas (Create, Read, Update, Delete)
  - Validaciones de entrada
  - Mensajes de confirmación

### Estructura de Archivos
```
2_CRUD_Arquitectura/
├── src/
│   ├── model/
│   │   └── Usuario.java
│   ├── repository/
│   │   ├── UsuarioRepository.java (interfaz)
│   │   └── UsuarioRepositoryImpl.java
│   ├── service/
│   │   └── UsuarioService.java
│   └── ui/
│       ├── UsuarioFrame.java
│       └── CRUDMain.java
└── usuarios.db (generado automáticamente)
```

### ¿Cómo compilar y ejecutar?

**Necesita: sqlite-jdbc-3.x.x.jar**

```bash
cd 2_CRUD_Arquitectura/src

# Descargar SQLite JDBC (si no lo tiene)
# Desde: https://github.com/xerial/sqlite-jdbc

# Compile todos los archivos
javac -cp ".;sqlite-jdbc-3.x.x.jar" model/Usuario.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" repository/UsuarioRepository.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" repository/UsuarioRepositoryImpl.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" service/UsuarioService.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" ui/UsuarioFrame.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" ui/CRUDMain.java

# Ejecutar
java -cp ".;sqlite-jdbc-3.x.x.jar" ui.CRUDMain
```

### Operaciones disponibles
- ✅ **Crear**: Agregar nuevo usuario con validaciones
- 👁️ **Leer**: Ver todos los usuarios en tabla
- 🖊️ **Actualizar**: Seleccionar usuario y modificar datos
- 🗑️ **Eliminar**: Eliminar usuario con confirmación

---

## 🏇 Proyecto 3: Simulador de Carrera de Caballos

Ubicación: `3_Simulador_Carreras/`

### Descripción
Simulador visual de carrera de caballos que utiliza Threads para simular múltiples caballos corriendo en paralelo, con persistencia de resultados en base de datos.

### Características
- **Concurrencia:**
  - Cada caballo corre en su propio Thread
  - Sincronización segura de posiciones
  - Simulación realista de velocidades variables

- **Persistencia:**
  - SQLite almacena cada carrera
  - Historial completo de resultados
  - Posiciones y tiempos de llegada

- **GUI Interactiva:**
  - Visualización en tiempo real de la carrera
  - Barras de progreso para cada caballo
  - Panel de resultados actualizado
  - Historial de carreras anteriores

### Estructura de Archivos
```
3_Simulador_Carreras/
├── src/
│   ├── model/
│   │   └── Caballo.java
│   ├── repository/
│   │   └── CaballoRepository.java
│   └── ui/
│       ├── SimuladorCarrera.java
│       ├── CarreraFrame.java
│       └── SimuladorMain.java
├── db/
└── carreras.db (generado automáticamente)
```

### ¿Cómo compilar y ejecutar?

```bash
cd 3_Simulador_Carreras/src

# Compile tous les fichiers
javac -cp ".;sqlite-jdbc-3.x.x.jar" model/Caballo.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" repository/CaballoRepository.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" ui/SimuladorCarrera.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" ui/CarreraFrame.java
javac -cp ".;sqlite-jdbc-3.x.x.jar" ui/SimuladorMain.java

# Ejecutar
java -cp ".;sqlite-jdbc-3.x.x.jar" ui.SimuladorMain
```

### Funcionalidades
1. **▶️ Iniciar Carrera**
   - Crea 5 caballos con velocidades aleatorias
   - Inicia la simulación
   - Visual en tiempo real

2. **⏹️ Detener**
   - Pausa la carrera
   - Permite reiniciar

3. **📋 Ver Historial**
   - Muestra últimas 10 carreras
   - Información de fechas

### Detalles Técnicos
- Distancia total: 1000 metros
- 5 caballos por carrera
- Velocidades: 3-9 metros por iteración
- Actualización UI: 200ms
- Persistencia automática de resultados

---

## 🛠️ Requisitos Comunes

### Java
- JDK 8 o superior
- Compilador javac

### Librerías necesarias
- SQLite JDBC Driver: https://github.com/xerial/sqlite-jdbc
  - Descargar: `sqlite-jdbc-3.x.x.jar`

### Instalación de dependencias (Windows)
```bash
# Descargar sqlite-jdbc desde GitHub
# Colocar el JAR en la carpeta del proyecto

# Ejemplo de ruta
2_CRUD_Arquitectura/sqlite-jdbc-3.46.0.jar
3_Simulador_Carreras/sqlite-jdbc-3.46.0.jar
```

---

## 📚 Conceptos Aprendidos

### Threads (Ejercicios 1-5)
- ✅ Creación de threads
- ✅ Sincronización
- ✅ Comunicación entre threads
- ✅ Patrones de concurrencia
- ✅ ThreadPool y ExecutorService

### Arquitectura (CRUD)
- ✅ Separación de responsabilidades
- ✅ Principios SOLID
- ✅ Inyección de dependencias
- ✅ Patrones de diseño

### Base de Datos
- ✅ Conexiones JDBC
- ✅ Operaciones CRUD
- ✅ Transacciones
- ✅ Persistencia de datos

### GUI
- ✅ Swing components
- ✅ Event handling
- ✅ Layout managers
- ✅ Threading en UI

---

## 🎯 Objetivos Educativos

1. **Proyecto 1 (Threads)**
   - Entender programación concurrente
   - Aprender sincronización
   - Prácticar diferentes patrones

2. **Proyecto 2 (CRUD)**
   - Aplicar arquitectura profesional
   - Entender capas de software
   - Implementar SOLID

3. **Proyecto 3 (Simulador)**
   - Combinar Threads con UI
   - Persistencia de datos
   - Tiempo real y performance

---

## 📝 Notas

- Todos los proyectos están listos para compilar y ejecutar
- Las bases de datos se crean automáticamente
- No se requiere configuración adicional
- Compatible con Windows, Linux y macOS

---

**Autor:** Curso de Programación Java  
**Fecha:** Corte 2 - Semestre 2  
**Nivel:** Intermedio-Avanzado
