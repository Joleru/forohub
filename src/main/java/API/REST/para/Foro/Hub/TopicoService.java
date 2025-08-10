package com.forohub.forohub.topico;

import com.forohub.forohub.usuario.Usuario;
import com.forohub.forohub.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

// Anotación para indicar que esta clase es un componente de servicio
@Service
public class TopicoService {

    @Autowired // Inyección de dependencia del TopicoRepository
    private TopicoRepository topicoRepository;

    @Autowired // Inyección de dependencia del UsuarioRepository
    private UsuarioRepository usuarioRepository;

    // Método para crear un nuevo tópico
    @Transactional // Indica que este método debe ejecutarse dentro de una transacción
    public DatosRespuestaTopico crearTopico(DatosCrearTopico datos, Long autorId) {
        // Verificar si ya existe un tópico con el mismo título y mensaje
        if (topicoRepository.existsByTituloAndMensajeAndIdNot(datos.titulo(), datos.mensaje(), -1L)) {
            throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje.");
        }

        // Buscar el autor por su ID
        Usuario autor = usuarioRepository.findById(autorId)
                .orElseThrow(() -> new EntityNotFoundException("Autor no encontrado con ID: " + autorId));

        Topico topico = new Topico(datos);
        topico.setAutor(autor); // Asigna el autor al tópico
        topico.setFechaCreacion(LocalDateTime.now()); // Asegura que la fecha de creación se establezca aquí
        topico.setStatus(true); // Asegura que el status sea true al crear

        topicoRepository.save(topico); // Guarda el nuevo tópico en la base de datos
        return new DatosRespuestaTopico(topico.getId(), topico.getTitulo(), topico.getMensaje(),
                                        topico.getFechaCreacion(), topico.getStatus() ? "ACTIVO" : "CERRADO",
                                        topico.getAutor().getLogin(), topico.getCurso());
    }

    // Método para listar todos los tópicos activos paginados
    public Page<DatosListadoTopico> listarTopicos(Pageable paginacion) {
        // Busca todos los tópicos con status true y los mapea a DatosListadoTopico
        return topicoRepository.findByStatusTrue(paginacion).map(DatosListadoTopico::new);
    }

    // Método para mostrar un tópico específico por ID
    public DatosRespuestaTopico mostrarTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con ID: " + id));
        return new DatosRespuestaTopico(topico.getId(), topico.getTitulo(), topico.getMensaje(),
                                        topico.getFechaCreacion(), topico.getStatus() ? "ACTIVO" : "CERRADO",
                                        topico.getAutor().getLogin(), topico.getCurso());
    }

    // Método para actualizar un tópico existente
    @Transactional
    public DatosRespuestaTopico actualizarTopico(DatosActualizarTopico datos) {
        Topico topico = topicoRepository.findById(datos.id())
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con ID: " + datos.id()));

        // Verificar si la actualización resultaría en un duplicado (si el título o mensaje cambian)
        if (datos.titulo() != null || datos.mensaje() != null) {
            String nuevoTitulo = datos.titulo() != null ? datos.titulo() : topico.getTitulo();
            String nuevoMensaje = datos.mensaje() != null ? datos.mensaje() : topico.getMensaje();
            if (topicoRepository.existsByTituloAndMensajeAndIdNot(nuevoTitulo, nuevoMensaje, topico.getId())) {
                throw new IllegalArgumentException("La actualización resultaría en un tópico duplicado.");
            }
        }

        topico.actualizarDatos(datos); // Llama al método de la entidad para actualizar los campos
        topicoRepository.save(topico); // Guarda los cambios (merge)
        return new DatosRespuestaTopico(topico.getId(), topico.getTitulo(), topico.getMensaje(),
                                        topico.getFechaCreacion(), topico.getStatus() ? "ACTIVO" : "CERRADO",
                                        topico.getAutor().getLogin(), topico.getCurso());
    }

    // Método para "eliminar" lógicamente un tópico
    @Transactional
    public void eliminarTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado con ID: " + id));
        topico.desactivarTopico(); // Cambia el status a false
        topicoRepository.save(topico); // Guarda el cambio de status
    }
}
