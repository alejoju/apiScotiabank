package mx.com.polizas.examenScotiabank.aplication.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Informacion de stock (inventario bancario)")
public record StockResponse(
    @Schema(description = "Objeto api con los detalles del stock")
    Api api
) {
    public record Api(
        @Schema(description = "Valor unitario del producto", example = "1250.75")
        Double valor,

        @Schema(description = "Nombre del producto financiero", example = "Bono Soberano 2030")
        String nombreProducto,

        @Schema(description = "Cantidad disponible", example = "500")
        Integer cantidad,

        @Schema(description = "Fecha de vencimiento o actualizacion", example = "2025-12-31")
        String fecha
    ) {
        // Constructor que asigna null a valor si no viene (o valor por defecto)
        public Api {
            if (valor == null) {
                // Puedes optar por null o 0.0; aquí dejamos null
                // log.warn("Valor ausente en stock");
            }
            if (nombreProducto == null) nombreProducto = "Desconocido";
            if (cantidad == null) cantidad = 0;
            if (fecha == null) fecha = "No especificada";
        }
    }
}