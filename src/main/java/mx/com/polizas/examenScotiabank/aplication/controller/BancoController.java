package mx.com.polizas.examenScotiabank.aplication.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.com.polizas.examenScotiabank.aplication.dto.AggregatedResponse;
import mx.com.polizas.examenScotiabank.aplication.service.BancoService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST que expone el endpoint agregador.
 * Delega la logica de negocio al servicio {@link BancoService}.
 */
@RestController
@RequestMapping("/api/banco")
@Tag(name = "Agregador Bancario", description = "Endpoint que consolida informacion de proveedores, ratings y stocks")
public class BancoController {

    private static final Logger log = LoggerFactory.getLogger(BancoController.class);
    private final BancoService bancoService;

    public BancoController(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    @Operation(
        summary = "Obtener datos consolidados de rating y stock",
        description = "Llama a tres APIs externas (rating simple, rating anidado, stock) " +
                      "a traves de la capa de servicio, que aplica tolerancia a fallos y logica de negocio."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Datos obtenidos (parcial o totalmente)",
                     content = @Content(schema = @Schema(implementation = AggregatedResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno no recuperable")
    })
    @GetMapping("/agregado")
    public ResponseEntity<AggregatedResponse> obtenerDatosAgregados() {
        log.info("Peticion recibida en /agregado");
        AggregatedResponse response = bancoService.obtenerDatosAgregados();
        return ResponseEntity.ok(response);
    }
}