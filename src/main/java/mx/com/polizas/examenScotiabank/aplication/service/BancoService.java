package mx.com.polizas.examenScotiabank.aplication.service;

import feign.FeignException;
import mx.com.polizas.examenScotiabank.aplication.client.NestedRatingClient;
import mx.com.polizas.examenScotiabank.aplication.client.RatingClient;
import mx.com.polizas.examenScotiabank.aplication.client.StockClient;
import mx.com.polizas.examenScotiabank.aplication.dto.AggregatedResponse;
import mx.com.polizas.examenScotiabank.aplication.dto.AggregatedResponse.Proveedor1Info;
import mx.com.polizas.examenScotiabank.aplication.dto.AggregatedResponse.ProveedorBInfo;
import mx.com.polizas.examenScotiabank.aplication.dto.NestedRatingResponse;
import mx.com.polizas.examenScotiabank.aplication.dto.RatingResponse;
import mx.com.polizas.examenScotiabank.aplication.dto.StockResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Servicio que orquesta la llamada a tres APIs externas (rating, rating anidado, stock)
 * y aplica logica de negocio para consolidar la informacion bancaria.
 * 
 * <p>Cumple con el principio de "sin estado" (12 factores) y maneja fallos parciales
 * para no fallar completamente si un servicio downstream no responde.</p>
 * 
 * @author Equipo Banco
 * @version 1.0
 */
@Service
public class BancoService {

    private static final Logger log = LoggerFactory.getLogger(BancoService.class);

    private final RatingClient ratingClient;
    private final NestedRatingClient nestedRatingClient;
    private final StockClient stockClient;

    public BancoService(RatingClient ratingClient,
                        NestedRatingClient nestedRatingClient,
                        StockClient stockClient) {
        this.ratingClient = ratingClient;
        this.nestedRatingClient = nestedRatingClient;
        this.stockClient = stockClient;
    }

    /**
     * Obtiene los datos agregados de los tres servicios externos.
     * Aplica tolerancia a fallos: si un servicio falla, se retorna lista vacia
     * para ese dominio y se registra el error, permitiendo que los otros datos
     * sean servidos parcialmente.
     *
     * @return AggregatedResponse con las listas (posiblemente vacias si hubo error)
     * @throws RuntimeException si todos los servicios fallan (opcional, segun necesidad)
     */
    public AggregatedResponse obtenerDatosAgregados() {
        // Obtener todas las listas (con fallback a vacías)
        List<RatingResponse> ratings = fetchRatingsWithFallback();
        List<NestedRatingResponse> nested = fetchNestedRatingsWithFallback();
        List<StockResponse> stocks = fetchStocksWithFallback();

        // 1. Construir la lista de proveedor1 (combinando rating y nested rating por índice)
        List<Proveedor1Info> listaProveedor1 = new ArrayList<>();
        int maxSize = Math.min(ratings.size(), nested.size());
        for (int i = 0; i < maxSize; i++) {
            String proveedor = ratings.get(i).proveedor();
            Double valorRate = nested.get(i).rate().rating().valorRate();
            listaProveedor1.add(new Proveedor1Info(proveedor, valorRate));
        }

        // 2. Construir la lista de proveedorB (mapeando cada stock)
        List<ProveedorBInfo> listaProveedorB = stocks.stream()
            .map(s -> new ProveedorBInfo(
                s.api().valor(),
                s.api().nombreProducto(),
                s.api().cantidad(),
                s.api().fecha()
            ))
            .toList();

        return new AggregatedResponse(listaProveedor1, listaProveedorB);
    }

    private Proveedor1Info buildProveedor1(List<RatingResponse> ratings, List<NestedRatingResponse> nestedRatings) {
        String proveedor = ratings.isEmpty() ? "Sin proveedor" : ratings.get(0).proveedor();
        Double valorRate = nestedRatings.isEmpty() ? null : nestedRatings.get(0).rate().rating().valorRate();
        return new Proveedor1Info(proveedor, valorRate);
    }

    private ProveedorBInfo buildProveedorB(List<StockResponse> stocks) {
        if (stocks.isEmpty()) {
            return new ProveedorBInfo(null, "Ninguno", 0, "No disponible");
        }
        StockResponse.Api api = stocks.get(0).api();
        return new ProveedorBInfo(
            api.valor(),
            api.nombreProducto(),
            api.cantidad(),
            api.fecha()
        );
    }

    /**
     * Llama al servicio de rating simple con fallback.
     * @return Lista de ratings, o lista vacia en caso de error
     */
    private List<RatingResponse> fetchRatingsWithFallback() {
        try {
            List<RatingResponse> response = ratingClient.getRatings();
            log.debug("Servicio Rating respondio con {} elementos", response.size());
            return response;
        } catch (FeignException e) {
            log.error("Error al consumir RatingService ({}): {}", e.status(), e.getMessage());
            return Collections.emptyList();
        } catch (Exception e) {
            log.error("Error inesperado en RatingService: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Llama al servicio de rating anidado con fallback.
     * @return Lista de ratings anidados, o lista vacia en caso de error
     */
    private List<NestedRatingResponse> fetchNestedRatingsWithFallback() {
        try {
            List<NestedRatingResponse> response = nestedRatingClient.getNestedRatings();
            log.debug("Servicio NestedRating respondio con {} elementos", response.size());
            return response;
        } catch (FeignException e) {
            log.error("Error al consumir NestedRatingService ({}): {}", e.status(), e.getMessage());
            return Collections.emptyList();
        } catch (Exception e) {
            log.error("Error inesperado en NestedRatingService: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    /**
     * Llama al servicio de stock con fallback.
     * @return Lista de stocks, o lista vacia en caso de error
     */
    private List<StockResponse> fetchStocksWithFallback() {
        try {
            List<StockResponse> response = stockClient.getStocks();
            log.debug("Servicio Stock respondio con {} elementos", response.size());
            return response;
        } catch (FeignException e) {
            log.error("Error al consumir StockService ({}): {}", e.status(), e.getMessage());
            return Collections.emptyList();
        } catch (Exception e) {
            log.error("Error inesperado en StockService: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

}