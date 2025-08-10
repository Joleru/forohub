package com.forohub.forohub.infra.security;

import jakarta.validation.constraints.NotBlank;

// DTO para los datos de autenticación (login y clave)
public record DatosAutenticacion(
        @NotBlank // No puede ser nulo ni vacío
        String login,
        @NotBlank
        String clave
) {}
```java
package com.forohub.forohub.infra.security;

        // DTO para la respuesta de login (el token JWT)
        public record DatosTokenJWT(String jwToken) {}
