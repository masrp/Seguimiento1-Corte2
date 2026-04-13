@echo off
REM Batch para compilar los Ejercicios de Threads
REM No requiere dependencias externas

echo.
echo ========================================
echo Compilando Ejercicios de Threads
echo ========================================
echo.

cd /d "%~dp0"

REM Compilar todos los ejercicios
echo [1/5] Compilando Ejercicio1_ThreadSimple.java...
javac Ejercicio1_ThreadSimple.java
if %ERRORLEVEL% NEQ 0 goto error

echo [2/5] Compilando Ejercicio2_MultipleThreads.java...
javac Ejercicio2_MultipleThreads.java
if %ERRORLEVEL% NEQ 0 goto error

echo [3/5] Compilando Ejercicio3_SincronizacionObjeto.java...
javac Ejercicio3_SincronizacionObjeto.java
if %ERRORLEVEL% NEQ 0 goto error

echo [4/5] Compilando Ejercicio4_ProductorConsumidor.java...
javac Ejercicio4_ProductorConsumidor.java
if %ERRORLEVEL% NEQ 0 goto error

echo [5/5] Compilando Ejercicio5_PoolThreads.java...
javac Ejercicio5_PoolThreads.java
if %ERRORLEVEL% NEQ 0 goto error

echo.
echo ========================================
echo ✓ Compilacion completada exitosamente
echo ========================================
echo.
echo Archivos compilados:
dir /b *.class
echo.
pause
goto end

:error
echo.
echo ========================================
echo ✗ Error durante la compilacion
echo ========================================
pause

:end
