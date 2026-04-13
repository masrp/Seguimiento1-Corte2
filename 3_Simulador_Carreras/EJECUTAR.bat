@echo off
REM Batch para ejecutar el Simulador de Carreras
REM Requiere archivo compilado primero

echo.
echo ========================================
echo Simulador de Carrera de Caballos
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

echo Iniciando simulador...
echo.

java -cp ".;%JDBC_JAR%" ui.SimuladorMain

pause
