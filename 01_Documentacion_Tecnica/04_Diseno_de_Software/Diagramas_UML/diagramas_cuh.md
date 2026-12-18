---
title: "Diagramas UML y modelos de diseño"
subtitle: "Plataforma universitaria CUH · Diseño implementado"
lang: es
---

# Casos de uso
**Descripción:** Actores, funciones y límite del sistema.

**Propósito:** Delimitar qué hace cada rol.

**Relación:** RF-01 a RF-07; CU-01 a CU-06

![](01_casos_uso.png)

# Clases
**Descripción:** Entidades, servicios e interfaces principales.

**Propósito:** Guiar la implementación en Java.

**Relación:** Paquetes dominio, servicios, seguridad y persistencia

![](02_clases.png)

# Actividades: consulta
**Descripción:** Flujo de inicio de sesión y consulta.

**Propósito:** Mostrar decisiones y caminos alternativos.

**Relación:** RF-01 a RF-05

![](03_actividades.png)

# Secuencia: consultar promedio
**Descripción:** Orden de los mensajes de la consulta.

**Propósito:** Detallar la colaboración y el control de acceso.

**Relación:** RF-02, RF-05; CU-04

![](04_secuencia.png)

# Comunicación: consultar promedio
**Descripción:** Participantes y mensajes numerados.

**Propósito:** Mostrar quién se relaciona con quién.

**Relación:** RF-05; CU-04

![](05_comunicacion.png)

# Máquina de estados: estatus del alumno
**Descripción:** Estados y transiciones propuestos.

**Propósito:** Definir cambios de estatus válidos (por validar con las reglas del CUH).

**Relación:** RF-03, RF-07

![](06_estados.png)

# Componentes
**Descripción:** Módulos, interfaces y dependencias.

**Propósito:** Separar responsabilidades.

**Relación:** RF-01 a RF-07

![](07_componentes.png)

# Despliegue
**Descripción:** Nodo local, entorno y artefactos.

**Propósito:** Indicar dónde se ejecuta.

**Relación:** RES-01, RNF-01

![](08_despliegue.png)

# Paquetes
**Descripción:** Organización lógica del código.

**Propósito:** Controlar dependencias.

**Relación:** Arquitectura en capas

![](09_paquetes.png)

# Arquitectura general
**Descripción:** Capas del sistema.

**Propósito:** Dar la visión de conjunto.

**Relación:** RF-01 a RF-07, RNF-04

![](10_arquitectura.png)

# Entidad-relación
**Descripción:** Entidades y cardinalidades.

**Propósito:** Modelar la información.

**Relación:** RF-03 a RF-07

![](11_entidad_relacion.png)

# Prototipos de interfaz
**Descripción:** Pantallas de acceso y menú del alumno.

**Propósito:** Validar el recorrido con usuarios.

**Relación:** RF-01, RF-03 a RF-05, RNF-03

![](12_prototipos.png)

# Modelo lógico de datos
Relaciones y llaves (en negritas, la primaria).

- USUARIO(**id**, nombre, rol, sal, hash)
- ALUMNO(**matricula**→USUARIO, estatus)
- MATERIA(**clave**, nombre, periodo, docente→USUARIO)
- INSCRIPCION(**matricula→ALUMNO, clave→MATERIA**, calificacion)

# Modelo físico de datos
CSV en UTF-8 con encabezado, separado por comas.

|Archivo|Columnas en orden|
|:---|:---|
|usuarios.csv|id,nombre,rol,sal,hash|
|alumnos.csv|matricula,estatus|
|materias.csv|clave,nombre,periodo,docente|
|inscripciones.csv|matricula,clave,calificacion|

# Diccionario de datos

|Campo|Tipo|Regla|Descripción|
|:---|:---|:---|:---|
|id|Texto|Único, obligatorio|Identificador de usuario|
|nombre (usuario)|Texto|Obligatorio|Nombre ficticio|
|rol|Enumeración|ALUMNO, DOCENTE, ADMINISTRATIVO|Permisos|
|hash, sal|Texto Base64|Obligatorios|Contraseña protegida|
|matricula|Texto|Única|Alumno|
|estatus|Enumeración|ACTIVO, BAJA_TEMPORAL, BAJA_DEFINITIVA, EGRESADO|Situación académica|
|docente|Texto|id de un usuario docente|Responsable de la materia|
|clave|Texto|Única|Materia|
|nombre (materia)|Texto|Obligatorio|Nombre de la materia|
|periodo|Texto|Obligatorio|Periodo escolar|
|calificacion|Decimal|0 a 10 o vacío|Calificación final|

# Exclusiones
Se incluyen los nueve diagramas UML solicitados. No se añaden diagramas de red ni de integración externa porque el sistema es local y no consume servicios.
