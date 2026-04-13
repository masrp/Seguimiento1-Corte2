@echo off
REM Batch para compilar el CRUD
REM Requiere sqlite-jdbc-3.x.x.jar en la carpeta

echo.
echo ========================================
echo Compilando CRUD con Arquitectura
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
echo [1/6] Compilando Usuario.java...
javac -cp ".;%JDBC_JAR%" model/Usuario.java
if %ERRORLEVEL% NEQ 0 goto error

echo [2/6] Compilando UsuarioRepository.java...
javac -cp ".;%JDBC_JAR%" repository/UsuarioRepository.java
if %ERRORLEVEL% NEQ 0 goto error

echo [3/6] Compilando UsuarioRepositoryImpl.java...
javac -cp ".;%JDBC_JAR%" repository/UsuarioRepositoryImpl.java
if %ERRORLEVEL% NEQ 0 goto error

echo [4/6] Compilando UsuarioService.java...
javac -cp ".;%JDBC_JAR%" service/UsuarioService.java
if %ERRORLEVEL% NEQ 0 goto error

echo [5/6] Compilando UsuarioFrame.java...
javac -cp ".;%JDBC_JAR%" ui/UsuarioFrame.java
if %ERRORLEVEL% NEQ 0 goto error

echo [6/6] Compilando CRUDMain.java...
javac -cp ".;%JDBC_JAR%" ui/CRUDMain.java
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
