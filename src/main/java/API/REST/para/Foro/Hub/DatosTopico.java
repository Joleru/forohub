package com.forohub.forohub.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

// DTO para la creación de un nuevo tópico
public record DatosCrearTopico(
        @NotBlank // No puede ser nulo ni vacío
        String titulo,
        @NotBlank
        String mensaje,
        @NotBlank
        String curso
        // El autor se manejará a través del usuario autenticado
) {}

        // DTO para la actualización de un tópico existente
        public record DatosActualizarTopico(
                @NotNull // El ID es obligatorio para identificar el tópico a actualizar
                Long id,
                String titulo,
                String mensaje,
                String curso
        ) {}

        // DTO para la respuesta de un tópico (lo que se envía al cliente)
        public record DatosRespuestaTopico(
                Long id,
                String titulo,
                String mensaje,
                LocalDateTime fechaCreacion,
                String status,
                String autorNombre, // Nombre del autor
                String curso
        ) {}

        // DTO para listar tópicos (similar a DatosRespuestaTopico pero sin todos los detalles si no son necesarios)
        public record DatosListadoTopico(
                Long id,
                String titulo,
                String mensaje,
                LocalDateTime fechaCreacion,
                String autorNombre,
                String curso
        ) {
            // Constructor para convertir un objeto Topico a DatosListadoTopico
    public DatosListadoTopico(Topico topico) {
                this(topico.getId(), topico.getTitulo(), topico.getMensaje(), topico.getFechaCreacion(),
                        topico.getAutor() != null ? topico.getAutor().getLogin() : "Desconocido", // Asume que el login es el nombre
                        topico.getCurso());
            }
        }