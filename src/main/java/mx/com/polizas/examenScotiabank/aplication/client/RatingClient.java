package mx.com.polizas.examenScotiabank.aplication.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import mx.com.polizas.examenScotiabank.aplication.config.FeignConfig;
import mx.com.polizas.examenScotiabank.aplication.dto.RatingResponse;

import java.util.List;

/**
 * Cliente Feign para el servicio de rating simple.
 * URL configurada mediante properties (12-factor).
 */
@FeignClient(name = "ratingClient", url = "${services.rating.url}", configuration = FeignConfig.class)
public interface RatingClient {

    /**
     * Obtiene una lista de ratings de proveedores.
     * @return Lista de objetos RatingResponse (minimo 4 elementos)
     */
    @GetMapping
    List<RatingResponse> getRatings();
}