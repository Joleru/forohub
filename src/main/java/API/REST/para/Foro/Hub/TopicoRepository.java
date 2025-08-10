package com.forohub.forohub.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Anotación para indicar que esta interfaz es un componente de repositorio
@Repository
// Extiende JpaRepository para obtener métodos CRUD básicos para la entidad Topico
// Long es el tipo de la clave primaria de la entidad Topico
public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // Método para verificar si ya existe un tópico con el mismo título y mensaje (evitar duplicados)
    // Se excluye el ID para permitir actualizar el mismo tópico sin que se considere duplicado
    boolean existsByTituloAndMensajeAndIdNot(String titulo, String mensaje, Long id);

    // Método para encontrar todos los tópicos activos (status = true) y paginarlos
    Page<Topico> findByStatusTrue(Pageable paginacion);
}
