package mx.com.polizas.examenScotiabank.aplication.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Respuesta anidada del segundo servicio de rating.
 * Contiene la estructura: rate -> rating -> valorRate.
 */
@Schema(description = "Rating anidado con multiples niveles")
public record NestedRatingResponse(
    @Schema(description = "Objeto rate que contiene el rating")
    Rate rate
) {
    @Schema(description = "Nivel rate")
    public record Rate(
        @Schema(description = "Objeto rating con el valor")
        Rating rating
    ) {}

    @Schema(description = "Nivel rating con valor numerico y metadata")
    public record Rating(
        @Schema(description = "Valor numerico del rating (0-100)", example = "78.5")
        Double valorRate,

        @Schema(description = "Nivel de confianza", example = "ALTO")
        String confianza,

        @Schema(description = "Fuente del rating", example = "Moody's")
        String fuente
    ) {}
}