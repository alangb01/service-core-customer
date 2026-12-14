package pe.nom.charlygastelo.app.customerservice.infrastructure.adapter.out.client;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import lombok.extern.slf4j.Slf4j;
import pe.nom.charlygastelo.app.customerservice.infrastructure.adapter.out.client.dto.ValidateRequest;
import pe.nom.charlygastelo.app.customerservice.infrastructure.adapter.out.client.dto.ValidateResponse;
import pe.nom.charlygastelo.app.customerservice.infrastructure.adapter.out.security.InternalTokenManager;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class AuthClientAdapter {

    private final WebClient webClient;

    private final InternalTokenManager internalTokenManager;

    public AuthClientAdapter(WebClient.Builder builder,
                             @Value("${client.auth-service.base-url}") String baseUrl,
                             InternalTokenManager internalTokenManager
    ) {
        this.webClient = builder.baseUrl(baseUrl).build();
        this.internalTokenManager = internalTokenManager;
    }

    public Mono<ValidateResponse> validate(String userToken) {
        log.info("Validating user token: {}", userToken);

        return internalTokenManager.getToken()
                .flatMap(internalToken -> {
                    log.info("Validating internal token: {}", internalToken);

                    return webClient.post()
                            .uri("/internal/auth/validate")
                            .header("Authorization", "Bearer " + internalToken)
                            .bodyValue(new ValidateRequest(userToken))
                            .retrieve()
                            .bodyToMono(ValidateResponse.class);
                });
    }


}