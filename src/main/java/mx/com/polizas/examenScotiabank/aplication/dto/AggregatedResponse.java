package mx.com.polizas.examenScotiabank.aplication.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta agregada con los datos transformados segun especificacion")
public record AggregatedResponse(
    @Schema(description = "Combinacion del proveedor (rating) y valorRate (nested rating)")
    Proveedor1Info proveedor1,

    @Schema(description = "Datos de stock (valor y atributos adicionales)")
    ProveedorBInfo proveedorB
) {
    @Schema(description = "Contiene proveedor + valorRate")
    public record Proveedor1Info(
        @Schema(example = "ProveedorA") String proveedor,
        @Schema(example = "78.5") Double valorRate
    ) {}

    @Schema(description = "Contiene valor de stock y otros atributos")
    public record ProveedorBInfo(
        @Schema(example = "1250.75") Double valor,
        @Schema(example = "Bono Soberano") String nombreProducto,
        @Schema(example = "500") Integer cantidad,
        @Schema(example = "2030-06-15") String fecha
    ) {}
}