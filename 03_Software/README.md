# Plataforma universitaria CUH

Consulta de estatus, materias y promedio. Requiere JDK 17.

## Ejecutar (desde esta carpeta)

    javac -encoding UTF-8 -d out src/cuh/*/*.java refactor/antes/*.java tests/*.java
    java -cp out cuh.presentacion.Aplicacion

## Pruebas

    java -cp out Pruebas antes    # versión previa a la refactorización
    java -cp out Pruebas          # versión actual

## Usuarios ficticios (contraseña: demo123)

A001 y A002 (alumnos), D001 (docente), E001 (administrativo).

## Versión 1.0.0

    cd release/cuh-1.0.0
    java -jar plataforma.jar
