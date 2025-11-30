package api.learn.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Jackson {
    private static final ObjectMapper JSON_MAPPER = new ObjectMapper()
//            Данная настройка позволяет десериализовывать JSON в объект, который не описывает целиком данный JSON (например, в классе CreateUserResultDto нет поля Books[])
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public static ObjectMapper getJsonMapper() {
        return JSON_MAPPER;
    }

    public static String writeJson(Object object) {
        try {
            return JSON_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public static <C> C readJson(String data, Class<C> clazz) {
        try {
            return JSON_MAPPER.readValue(data, clazz);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
