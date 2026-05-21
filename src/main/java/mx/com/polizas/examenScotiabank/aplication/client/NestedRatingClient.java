package mx.com.polizas.examenScotiabank.aplication.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import mx.com.polizas.examenScotiabank.aplication.config.FeignConfig;
import mx.com.polizas.examenScotiabank.aplication.dto.NestedRatingResponse;

import java.util.List;

@FeignClient(name = "nestedRatingClient", url = "${services.nested-rating.url}", configuration = FeignConfig.class)
public interface NestedRatingClient {

    /**
     * Obtiene lista de ratings anidados.
     * @return Lista de NestedRatingResponse
     */
    @GetMapping
    List<NestedRatingResponse> getNestedRatings();
}