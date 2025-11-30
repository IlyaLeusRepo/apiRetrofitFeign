package api.learn.retrofit.converters;

import api.learn.retrofit.with_calladapter.TestResponse;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Retrofit;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class TestCallAdapterFactory extends CallAdapter.Factory {

    public static CallAdapter.Factory create() {
        return new TestCallAdapterFactory();
    }

    @Override
    public CallAdapter<Object, Object> get(Type type, Annotation[] annotations, Retrofit retrofit) {
        Class<?> errorType = getRawType(getParameterUpperBound(1, (ParameterizedType) type));

        return new CallAdapter<>() {

            @Override
            public Type responseType() {
                return type;
            }

            @Override
            public Object adapt(Call<Object> call) {
                return new TestResponse(call, errorType);
            }
        };
    }
}
