package pe.nom.charlygastelo.app.customerservice.infrastructure.adapter.out.security;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InternalTokenResponse {
    private String token;
    private String type;

    // getters y setters
}
