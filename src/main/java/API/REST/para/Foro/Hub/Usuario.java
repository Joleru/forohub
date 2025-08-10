package com.forohub.forohub.usuario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

// Anotación para indicar que esta clase es una entidad JPA
@Table(name = "usuarios") // Define el nombre de la tabla en la base de datos
@Entity(name = "Usuario") // Define el nombre de la entidad
@Getter // Genera automáticamente los getters para todos los campos (Lombok)
@NoArgsConstructor // Genera un constructor sin argumentos (Lombok)
@AllArgsConstructor // Genera un constructor con todos los argumentos (Lombok)
@EqualsAndHashCode(of = "id") // Genera equals y hashCode basados en el campo 'id' (Lombok)
public class Usuario implements UserDetails { // Implementa UserDetails para Spring Security

    @Id // Marca el campo 'id' como la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Estrategia de generación de ID (autoincremental)
    private Long id;
    private String login; // Nombre de usuario
    private String clave; // Contraseña

    // Constructor para crear un nuevo usuario (para registro, si se implementa)
    public Usuario(String login, String clave) {
        this.login = login;
        this.clave = clave;
    }

    // Métodos de UserDetails (requeridos por Spring Security)
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Por simplicidad, todos los usuarios tienen el rol "ROLE_USER"
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return clave;
    }

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // La cuenta no ha expirado
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // La cuenta no está bloqueada
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Las credenciales no han expirado
    }

    @Override
    public boolean isEnabled() {
        return true; // La cuenta está habilitada
    }
}
