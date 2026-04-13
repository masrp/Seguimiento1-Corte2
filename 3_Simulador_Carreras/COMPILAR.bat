@echo off
REM Batch para compilar el Simulador de Carreras
REM Requiere sqlite-jdbc-3.x.x.jar en la carpeta

echo.
echo ========================================
echo Compilando Simulador de Carreras
echo ========================================
echo.

cd /d "%~dp0src"

REM Verificar si existe el driver SQLite
if not exist "..\sqlite-jdbc*.jar" (
    echo.
    echo ADVERTENCIA: No se encontro sqlite-jdbc-*.jar
    echo Descargue desde: https://github.com/xerial/sqlite-jdbc/releases
    echo y coloque el archivo en la carpeta del proyecto
    echo.
    pause
    exit /b 1
)

REM Obtener el nombre del archivo JAR
for %%f in (..\sqlite-jdbc*.jar) do set "JDBC_JAR=%%f"

echo Usando driver: %JDBC_JAR%
echo.

REM Compilar todos los archivos
echo [1/5] Compilando Caballo.java...
javac -cp ".;%JDBC_JAR%" model/Caballo.java
if %ERRORLEVEL% NEQ 0 goto error

echo [2/5] Compilando CaballoRepository.java...
javac -cp ".;%JDBC_JAR%" repository/CaballoRepository.java
if %ERRORLEVEL% NEQ 0 goto error

echo [3/5] Compilando SimuladorCarrera.java...
javac -cp ".;%JDBC_JAR%" ui/SimuladorCarrera.java
if %ERRORLEVEL% NEQ 0 goto error

echo [4/5] Compilando CarreraFrame.java...
javac -cp ".;%JDBC_JAR%" ui/CarreraFrame.java
if %ERRORLEVEL% NEQ 0 goto error

echo [5/5] Compilando SimuladorMain.java...
javac -cp ".;%JDBC_JAR%" ui/SimuladorMain.java
if %ERRORLEVEL% NEQ 0 goto error

echo.
echo ========================================
echo ✓ Compilacion completada exitosamente
echo ========================================
echo.
pause
goto end

:error
echo.
echo ========================================
echo ✗ Error durante la compilacion
echo ========================================
echo.
pause

:end
