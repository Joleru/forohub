package API.REST.para.Foro.Hub;

import com.forohub.forohub.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Anotación para indicar que esta clase es una entidad JPA
@Table(name = "topicos") // Define el nombre de la tabla en la base de datos
@Entity(name = "Topico") // Define el nombre de la entidad
@Getter // Genera automáticamente los getters para todos los campos (Lombok)
@NoArgsConstructor // Genera un constructor sin argumentos (Lombok)
@AllArgsConstructor // Genera un constructor con todos los argumentos (Lombok)
@EqualsAndHashCode(of = "id")

public class Topico {

    @Id // Marca el campo 'id' como la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Estrategia de generación de ID (autoincremental)
    private Long id;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion;
    private Boolean status; // true = activo, false = cerrado/eliminado

    // Relación ManyToOne con la entidad Usuario (un usuario puede tener muchos tópicos)
    @ManyToOne(fetch = FetchType.LAZY) // Carga perezosa para evitar cargar el usuario si no es necesario
    @JoinColumn(name = "autor_id") // Define la columna de la clave foránea
    private Usuario autor;

    private String curso;

    // Constructor para crear un nuevo tópico desde un DTO
    public Topico(DatosCrearTopico datos) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaCreacion = LocalDateTime.now(); // Establece la fecha de creación actual
        this.status = true; // Por defecto, el tópico está activo
        // El autor y el curso se establecerán posteriormente o se manejarán en el servicio
        this.curso = datos.curso();
    }

    // Método para actualizar los datos del tópico
    public void actualizarDatos(DatosActualizarTopico datos) {
        if (datos.titulo() != null) {
            this.titulo = datos.titulo();
        }
        if (datos.mensaje() != null) {
            this.mensaje = datos.mensaje();
        }
        if (datos.curso() != null) {
            this.curso = datos.curso();
        }
    }

    // Método para "eliminar" lógicamente un tópico (cambiar su status a false)
    public void desactivarTopico() {
        this.status = false;
    }
}
