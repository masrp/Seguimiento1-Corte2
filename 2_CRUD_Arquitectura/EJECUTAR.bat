@echo off
REM Batch para ejecutar el CRUD
REM Requiere archivo compilado primero

echo.
echo ========================================
echo CRUD con Arquitectura de Capas
echo ========================================
echo.

cd /d "%~dp0src"

REM Obtener el nombre del archivo JAR
for %%f in (..\sqlite-jdbc*.jar) do set "JDBC_JAR=%%f"

if not defined JDBC_JAR (
    echo ERROR: No se encontro sqlite-jdbc-*.jar
    pause
    exit /b 1
)

echo Iniciando aplicacion...
echo.

java -cp ".;%JDBC_JAR%" ui.CRUDMain

pause
