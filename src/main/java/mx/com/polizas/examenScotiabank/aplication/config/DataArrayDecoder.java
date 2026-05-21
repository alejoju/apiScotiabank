package mx.com.polizas.examenScotiabank.aplication.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import feign.Response;
import feign.codec.Decoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

@Component
public class DataArrayDecoder implements Decoder {

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public Object decode(Response response, Type type) throws IOException, FeignException {
        // Leer el body como JsonNode
        JsonNode root = objectMapper.readTree(response.body().asInputStream());
        
        // Si el tipo es List<?> y la respuesta tiene un campo "data"
        if (type instanceof ParameterizedType && ((ParameterizedType) type).getRawType() == List.class) {
            Type listType = ((ParameterizedType) type).getActualTypeArguments()[0];
            JsonNode dataNode = root.get("data");
            if (dataNode != null && dataNode.isArray()) {
                // Deserializar el array "data" directamente en List<T>
                return objectMapper.readValue(dataNode.traverse(), 
                    objectMapper.getTypeFactory().constructCollectionType(List.class, (Class<?>) listType));
            }
        }
        
        // Fallback al decoder por defecto
        return new Decoder.Default().decode(response, type);
    }
}