@echo off
REM Batch para ejecutar los Ejercicios de Threads

echo.
echo ========================================
echo Ejecutor de Ejercicios de Threads
echo ========================================
echo.
echo Seleccione el ejercicio a ejecutar:
echo.
echo [1] Ejercicio1_ThreadSimple
echo [2] Ejercicio2_MultipleThreads
echo [3] Ejercicio3_SincronizacionObjeto
echo [4] Ejercicio4_ProductorConsumidor
echo [5] Ejercicio5_PoolThreads
echo [0] Salir
echo.

cd /d "%~dp0"

set /p opcion="Ingrese su opcion (0-5): "

if "%opcion%"=="1" (
    echo.
    echo Ejecutando Ejercicio1_ThreadSimple...
    echo ---
    java Ejercicio1_ThreadSimple
    pause
) else if "%opcion%"=="2" (
    echo.
    echo Ejecutando Ejercicio2_MultipleThreads...
    echo ---
    java Ejercicio2_MultipleThreads
    pause
) else if "%opcion%"=="3" (
    echo.
    echo Ejecutando Ejercicio3_SincronizacionObjeto...
    echo ---
    java Ejercicio3_SincronizacionObjeto
    pause
) else if "%opcion%"=="4" (
    echo.
    echo Ejecutando Ejercicio4_ProductorConsumidor...
    echo ---
    java Ejercicio4_ProductorConsumidor
    pause
) else if "%opcion%"=="5" (
    echo.
    echo Ejecutando Ejercicio5_PoolThreads...
    echo ---
    java Ejercicio5_PoolThreads
    pause
) else if "%opcion%"=="0" (
    echo Saliendo...
) else (
    echo Opcion invalida
    pause
)
