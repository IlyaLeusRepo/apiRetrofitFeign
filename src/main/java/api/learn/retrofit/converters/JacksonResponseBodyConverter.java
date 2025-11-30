package api.learn.retrofit.converters;

import api.learn.utils.Jackson;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectReader;
import okhttp3.ResponseBody;
import retrofit2.Converter;

import java.io.IOException;

public class JacksonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final ObjectReader adapter;

    public JacksonResponseBodyConverter(JavaType javaType) {
        adapter = Jackson.getJsonMapper().readerFor(javaType);
    }

    public T convert(ResponseBody value) throws IOException {
        return this.adapter.readValue(value.charStream());
    }
}
