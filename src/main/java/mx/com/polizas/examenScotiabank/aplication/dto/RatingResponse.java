package mx.com.polizas.examenScotiabank.aplication.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Representa la respuesta del servicio de rating (dummy).
 * @param proveedor Nombre del proveedor del rating
 * @param puntuacion Calificacion numerica (0-10)
 * @param comentario Observacion adicional
 * @param timestamp Fecha de evaluacion
 */
@Schema(description = "Rating simple de un proveedor")
public record RatingResponse(
    @Schema(description = "Nombre del proveedor", example = "ProveedorA")
    String proveedor,

    @Schema(description = "Puntuacion asignada", example = "8.5")
    Double puntuacion,

    @Schema(description = "Comentario cualitativo", example = "Buen servicio")
    String comentario
) {}