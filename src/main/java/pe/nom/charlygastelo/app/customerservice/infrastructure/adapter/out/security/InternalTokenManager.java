package pe.nom.charlygastelo.app.customerservice.infrastructure.adapter.out.security;

import java.time.Duration;
import java.time.Instant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Component
public class InternalTokenManager {

    private final WebClient webClient;

    private volatile String token;
    private volatile Instant expiresAt;

    public InternalTokenManager(
            WebClient.Builder builder,
            @Value("${client.auth-service.base-url}") String baseUrl
    ) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public Mono<String> getToken() {

        // Si el token existe y no ha expirado → úsalo
        if (token != null && Instant.now().isBefore(expiresAt)) {
            return Mono.just(token);
        }

        // Si expiró → refrescar reactivo
        return refreshToken()
                .doOnNext(t -> this.token = t)
                .doOnNext(t -> this.expiresAt = Instant.now().plus(Duration.ofMinutes(30)));
    }

    private Mono<String> refreshToken() {
        return webClient.post()
                .uri("/internal/auth/token")
                .header("X-Service-Name", "customer-service")
                .retrieve()
                .bodyToMono(InternalTokenResponse.class)
                .map(InternalTokenResponse::getToken); // ✔ solo el token
    }
}

