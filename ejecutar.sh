#!/bin/bash

echo "========================================"
echo "TPV PROFESIONAL - Sistema de Punto de Venta"
echo "========================================"
echo ""

echo "Compilando proyecto..."
mvn clean package

if [ $? -eq 0 ]; then
    echo ""
    echo "Compilación exitosa!"
    echo "Iniciando TPV..."
    echo ""
    java -jar target/TPV-Profesional.jar
else
    echo ""
    echo "Error en la compilación."
    read -p "Presiona Enter para continuar..."
fi
