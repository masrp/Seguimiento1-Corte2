# 📖 Instrucciones Detalladas - Configuración Inicial

## ⚡ Quick Start (Los Ejercicios de Threads)

Los ejercicios de threads **NO requieren configuración adicional**. Solo compile y ejecute:

```bash
cd 1_Ejercicios_Threads
COMPILAR.bat     # Compila todos
EJECUTAR.bat     # Selecciona cuál ejecutar
```

---

## 🗄️ Configuración de SQLite JDBC (Para CRUD y Simulador)

Los proyectos 2 y 3 requieren SQLite JDBC para persistencia de datos.

### Paso 1: Descargar SQLite JDBC

**Opción A: Desde GitHub (Recomendado)**

1. Ir a: https://github.com/xerial/sqlite-jdbc/releases
2. Descargar la última versión (ej: `sqlite-jdbc-3.46.0.jar`)
3. Copiar el archivo `.jar` a ambas carpetas:
   - `2_CRUD_Arquitectura/`
   - `3_Simulador_Carreras/`

**Opción B: Desde Maven Central**

```bash
# Usar curl o descargar manualmente
# https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.46.0/sqlite-jdbc-3.46.0.jar
```

### Paso 2: Verificar la instalación

```bash
# En 2_CRUD_Arquitectura/
dir sqlite-jdbc*.jar
# Debe mostrar: sqlite-jdbc-3.46.0.jar (o similar)

# En 3_Simulador_Carreras/
dir sqlite-jdbc*.jar
# Debe mostrar: sqlite-jdbc-3.46.0.jar (o similar)
```

---

## 🎯 Usar las Batch (Windows)

### Proyecto 1: Ejercicios de Threads

```bash
cd 1_Ejercicios_Threads

# Compilar todos los ejercicios
COMPILAR.bat

# Ejecutar interactivamente
EJECUTAR.bat
# Elegir opción (1-5)
```

### Proyecto 2: CRUD

```bash
cd 2_CRUD_Arquitectura

# Compilar
COMPILAR.bat
# Se conectará automáticamente al sqlite-jdbc

# Ejecutar (abre interfaz gráfica)
EJECUTAR.bat
```

### Proyecto 3: Simulador

```bash
cd 3_Simulador_Carreras

# Compilar
COMPILAR.bat

# Ejecutar (abre interfaz gráfica)
EJECUTAR.bat
```

---

## 🛠️ Compilar Manualmente (Línea de Comandos)

### Ejercicio 1 - Sin dependencias
```bash
cd 1_Ejercicios_Threads
javac Ejercicio1_ThreadSimple.java
java Ejercicio1_ThreadSimple
```

### CRUD - Con SQLite
```bash
cd 2_CRUD_Arquitectura/src

# Compilar
javac -cp ".;../sqlite-jdbc-3.46.0.jar" model/Usuario.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" repository/UsuarioRepository.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" repository/UsuarioRepositoryImpl.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" service/UsuarioService.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" ui/UsuarioFrame.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" ui/CRUDMain.java

# Ejecutar
java -cp ".;../sqlite-jdbc-3.46.0.jar" ui.CRUDMain
```

### Simulador - Con SQLite
```bash
cd 3_Simulador_Carreras/src

# Compilar
javac -cp ".;../sqlite-jdbc-3.46.0.jar" model/Caballo.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" repository/CaballoRepository.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" ui/SimuladorCarrera.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" ui/CarreraFrame.java
javac -cp ".;../sqlite-jdbc-3.46.0.jar" ui/SimuladorMain.java

# Ejecutar
java -cp ".;../sqlite-jdbc-3.46.0.jar" ui.SimuladorMain
```

---

## 🐧 Linux/Mac (Terminal)

### Ejercicios de Threads
```bash
cd 1_Ejercicios_Threads
javac *.java
java Ejercicio1_ThreadSimple
```

### CRUD (Linux/Mac)
```bash
cd 2_CRUD_Arquitectura/src
javac -cp ".:../sqlite-jdbc-3.46.0.jar" model/*.java
javac -cp ".:../sqlite-jdbc-3.46.0.jar" repository/*.java
javac -cp ".:../sqlite-jdbc-3.46.0.jar" service/*.java
javac -cp ".:../sqlite-jdbc-3.46.0.jar" ui/*.java

java -cp ".:../sqlite-jdbc-3.46.0.jar" ui.CRUDMain
```

**Nota:** Use `:` en lugar de `;` para el separador de classpath

---

## ❌ Solución de Problemas

### Error: "Cannot find symbol"
```
Solución: Falta compilar alguna clase.
Ejecute nuevamente COMPILAR.bat o compile todos los archivos.
```

### Error: "ClassNotFoundException: org.sqlite.JDBC"
```
Solución: SQLite JDBC no está en el classpath.
1. Verifique que sqlite-jdbc-*.jar existe en la carpeta
2. Asegúrese que el classpath incluye el JAR: -cp ".;sqlite-jdbc-*.jar"
```

### Error: "Access denied"
```
Solución: Es posible que la base de datos esté siendo usada.
1. Cierre la aplicación completamente
2. Elimine los archivos .db si es necesario
3. Intente de nuevo
```

### Error: "No suitable driver found"
```
Solución: JVM no puede encontrar el driver SQLite.
1. Verifique que sqlite-jdbc-*.jar está en el classpath (-cp)
2. Use rutas completas si es necesario
```

---

## 📂 Estructura Final Esperada

```
Corte2/
├── 1_Ejercicios_Threads/
│   ├── Ejercicio1_ThreadSimple.java
│   ├── Ejercicio2_MultipleThreads.java
│   ├── Ejercicio3_SincronizacionObjeto.java
│   ├── Ejercicio4_ProductorConsumidor.java
│   ├── Ejercicio5_PoolThreads.java
│   ├── *.class (generados después de compilar)
│   ├── COMPILAR.bat
│   └── EJECUTAR.bat
│
├── 2_CRUD_Arquitectura/
│   ├── sqlite-jdbc-3.46.0.jar ⭐ (REQUERIDO)
│   ├── src/
│   │   ├── model/Usuario.java
│   │   ├── repository/
│   │   ├── service/
│   │   └── ui/
│   ├── usuarios.db (creado automáticamente)
│   ├── COMPILAR.bat
│   └── EJECUTAR.bat
│
├── 3_Simulador_Carreras/
│   ├── sqlite-jdbc-3.46.0.jar ⭐ (REQUERIDO)
│   ├── src/
│   │   ├── model/Caballo.java
│   │   ├── repository/
│   │   └── ui/
│   ├── db/
│   ├── carreras.db (creado automáticamente)
│   ├── COMPILAR.bat
│   └── EJECUTAR.bat
│
└── README.md
```

---

## ✅ Checklist de Verificación

- [ ] JDK 8+ instalado (`java -version`)
- [ ] SQLite JDBC descargado
- [ ] SQLite JDBC copiado a carpetas 2 y 3
- [ ] Archivos `.java` presentes
- [ ] Puede ejecutar `COMPILAR.bat`
- [ ] Puede ejecutar `EJECUTAR.bat`

---

## 🎓 Próximos Pasos

1. **Ejecutar Ejercicios 1-5** para entender Threads
2. **Estudiar la arquitectura del CRUD** y principios SOLID
3. **Explorar la persistencia** en bases de datos
4. **Analizar el Simulador** y concurrencia avanzada
5. **Modificar código** y experimentar con cambios

---

¡Listo para comenzar! 🚀
