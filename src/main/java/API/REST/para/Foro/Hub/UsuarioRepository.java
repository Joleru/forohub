package com.forohub.forohub.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

// Anotación para indicar que esta interfaz es un componente de repositorio
@Repository
// Extiende JpaRepository para obtener métodos CRUD básicos para la entidad Usuario
// Long es el tipo de la clave primaria de la entidad Usuario
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método para encontrar un usuario por su login (nombre de usuario)
    UserDetails findByLogin(String login);
}
