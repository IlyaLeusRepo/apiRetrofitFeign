package api.learn.retrofit.converters;

import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.http.POST;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

public final class SpecificEndpointsConverterFactory extends Converter.Factory {

    public static SpecificEndpointsConverterFactory create() {
        return new SpecificEndpointsConverterFactory();
    }

    @Override
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotations, Retrofit retrofit) {
        Converter<ResponseBody, ?> delegate = retrofit.nextResponseBodyConverter(this, type, annotations);

        for (Annotation annotation : annotations) {
            if (annotation instanceof POST && ((POST) annotation).value().equals("/Account/v1/Authorized")) {
                return (Converter<ResponseBody, Object>) body -> body.source().readString(StandardCharsets.UTF_8);
            }
        }
        return (Converter<ResponseBody, Object>) delegate::convert;
    }
}