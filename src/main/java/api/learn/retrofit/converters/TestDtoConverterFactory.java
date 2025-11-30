package api.learn.retrofit.converters;

import api.learn.utils.Jackson;
import com.fasterxml.jackson.databind.JavaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public final class TestDtoConverterFactory extends Converter.Factory {
    private static final JacksonConverterFactory JACKSON = JacksonConverterFactory.create();

    public static TestDtoConverterFactory create() {
        return new TestDtoConverterFactory();
    }

    @Override
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] parameterAnnotations,
                                                          Annotation[] methodAnnotations, Retrofit retrofit) {
        return JACKSON.requestBodyConverter(type, parameterAnnotations, methodAnnotations, retrofit);
    }

    @Override
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        final Type bodyType = getParameterUpperBound(0, (ParameterizedType) type);
        JavaType javaType = Jackson.getJsonMapper().getTypeFactory().constructType(bodyType);
        return new JacksonResponseBodyConverter(javaType);
    }
}