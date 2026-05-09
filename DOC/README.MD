# Ejercicio: Gestor de notas personales

Una Nota representa un apunte corto que un usuario guarda.


__ATRIBUTOS:__
 - id
 - titulo
 - contenido
 - archivada (boolean)
 - fechaCreacion

__ENDPOINTS__
 - POST /notas
    Crear una nota
    Regla: archivada = false y fechaCreacion = ahora

 - GET /notas
    Listar todas las notas

 - GET /notas/{id}
    Obtener una nota concreta

 - PUT /notas/{id}
    Actualizar solo titulo y contenido
    No se puede modificar fechaCreacion

 - PATCH /notas/{id}/archivar
    Marca la nota como archivada

 - DELETE /notas/{id}
    Eliminar nota

## Reglas tecnicas (importantes)

 - Usa Entity + Request + Response (no devuelvas la entity)
 - Usa Service con lógica (el controller solo delega)
 - Si no existe la nota → devuelve null (como has hecho en tareas)
 - Usa Enum NO, aquí es boolean para practicar diferencias
 - Repository con JpaRepository

## Objetivo didáctico:
 - Este ejercicio te entrena en:
 - PUT vs PATCH (muy importante)
 - Campos inmutables (fechaCreacion)
 - Lógica de negocio en el service
 - Mantener limpio el controller


Repetir el patrón que ya has aprendido (muscle memory)
Empieza solo creando la estructura de paquetes y la Entity.

---
### TareaPersonal:
    private Long id;
    private String titulo;
    private String contenido;
    private boolean archivada;
    private LocalDate fechaCreacion;

### Request:
    private String titulo;
    private String contenido;
    private boolean archivada;
    private LocalDate fechaCreacion;

### Response
    private Long id;
    private String titulo;
    private String contenido;
    private boolean archivada;
    private LocalDate fechaCreacion;



