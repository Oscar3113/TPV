@echo off
echo ========================================
echo TPV PROFESIONAL - Sistema de Punto de Venta
echo ========================================
echo.

echo Compilando proyecto...
call mvn clean package

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilacion exitosa!
    echo Iniciando TPV...
    echo.
    java -jar target\TPV-Profesional.jar
) else (
    echo.
    echo Error en la compilacion.
    pause
)
