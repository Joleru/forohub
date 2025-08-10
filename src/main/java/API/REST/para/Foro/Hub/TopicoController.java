package com.forohub.forohub.topico;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

// Anotación para indicar que esta clase es un controlador REST
@RestController
@RequestMapping("/topicos") // Define la ruta base para todos los endpoints de este controlador
public class TopicoController {

    @Autowired // Inyección de dependencia del TopicoService
    private TopicoService topicoService;

    // Endpoint para crear un nuevo tópico (POST /topicos)
    @PostMapping
    // @Valid para activar las validaciones definidas en DatosCrearTopico
    // UriComponentsBuilder para construir la URI de respuesta (buenas prácticas REST)
    public ResponseEntity<DatosRespuestaTopico> crearTopico(@RequestBody @Valid DatosCrearTopico datos,
                                                            UriComponentsBuilder uriBuilder) {
        // Obtener el ID del usuario autenticado
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // Asume que el principal es el objeto Usuario de tu dominio
        Long autorId = ((com.forohub.forohub.usuario.Usuario) authentication.getPrincipal()).getId();

        DatosRespuestaTopico topicoCreado = topicoService.crearTopico(datos, autorId);
        // Construye la URI del nuevo recurso creado (ej. /topicos/1)
        URI url = uriBuilder.path("/topicos/{id}").buildAndExpand(topicoCreado.id()).toUri();
        // Retorna una respuesta 201 Created con la ubicación del nuevo recurso y los datos del tópico
        return ResponseEntity.created(url).body(topicoCreado);
    }

    // Endpoint para listar todos los tópicos (GET /topicos)
    // @PageableDefault permite configurar la paginación por defecto
    public ResponseEntity<Page<DatosListadoTopico>> listarTopicos(@PageableDefault(size = 10, sort = "fechaCreacion") Pageable paginacion) {
        // Retorna una respuesta 200 OK con la página de tópicos
        return ResponseEntity.ok(topicoService.listarTopicos(paginacion));
    }

    // Endpoint para mostrar un tópico específico por ID (GET /topicos/{id})
    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaTopico> mostrarTopico(@PathVariable Long id) {
        // Retorna una respuesta 200 OK con los datos del tópico
        return ResponseEntity.ok(topicoService.mostrarTopico(id));
    }

    // Endpoint para actualizar un tópico existente (PUT /topicos)
    @PutMapping
    public ResponseEntity<DatosRespuestaTopico> actualizarTopico(@RequestBody @Valid DatosActualizarTopico datos) {
        // Retorna una respuesta 200 OK con los datos del tópico actualizado
        return ResponseEntity.ok(topicoService.actualizarTopico(datos));
    }

    // Endpoint para "eliminar" lógicamente un tópico (DELETE /topicos/{id})
    @DeleteMapping("/{id}")
    // @Transactional para asegurar que la operación se realice en una transacción
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        // Retorna una respuesta 204 No Content (sin cuerpo)
        return ResponseEntity.noContent().build();
    }
}