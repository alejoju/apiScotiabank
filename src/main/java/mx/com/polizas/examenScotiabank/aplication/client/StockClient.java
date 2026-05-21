package mx.com.polizas.examenScotiabank.aplication.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import mx.com.polizas.examenScotiabank.aplication.config.FeignConfig;
import mx.com.polizas.examenScotiabank.aplication.dto.StockResponse;

import java.util.List;

@FeignClient(name = "stockClient", url = "${services.stock.url}", configuration = FeignConfig.class)
public interface StockClient {

    /**
     * Obtiene lista de valores de stock.
     * @return Lista de StockResponse
     */
    @GetMapping
    List<StockResponse> getStocks();
}