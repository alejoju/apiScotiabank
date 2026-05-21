package mx.com.polizas.examenScotiabank.aplication.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "Respuesta agregada con todos los registros de proveedores y stocks")
public record AggregatedResponse(

    @Schema(description = "Lista de objetos que combinan el proveedor (rating simple) y su valorRate (rating anidado)",
            example = "[{\"proveedor\": \"ProveedorA\", \"valorRate\": 78.5}, ...]")
    List<Proveedor1Info> proveedor1,

    @Schema(description = "Lista de objetos con información de stock (valor, producto, cantidad, fecha)",
            example = "[{\"valor\": 1250.75, \"nombreProducto\": \"Bono Soberano\", \"cantidad\": 500, \"fecha\": \"2030-06-15\"}, ...]")
    List<ProveedorBInfo> proveedorB
) {

    @Schema(description = "Contiene el nombre del proveedor y el valor del rating anidado")
    public record Proveedor1Info(
        @Schema(description = "Nombre del proveedor", example = "ProveedorA")
        String proveedor,
        @Schema(description = "Valor numérico del rating (0-100)", example = "78.5")
        Double valorRate
    ) {}

    @Schema(description = "Contiene los atributos de un producto financiero (stock)")
    public record ProveedorBInfo(
        @Schema(description = "Valor unitario del producto", example = "1250.75")
        Double valor,
        @Schema(description = "Nombre del producto financiero", example = "Bono Soberano")
        String nombreProducto,
        @Schema(description = "Cantidad disponible en inventario", example = "500")
        Integer cantidad,
        @Schema(description = "Fecha de vencimiento o actualización", example = "2030-06-15")
        String fecha
    ) {}
}