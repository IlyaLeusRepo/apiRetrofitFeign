package api.learn.retrofit.with_calladapter;

import api.learn.utils.Jackson;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.List;

public class TestResponse<R, E> {
    private Headers headers;
    private List<Cookie> cookies;
    private int code;
    private R responseBodyDto;
    private E responseErrorDto;
    private Request request;
    private Response<R> response;

    public TestResponse(Call<R> call, Class<E> errorType) {
        this.request = call.request();
        try {
            this.response = call.execute();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        this.headers = response.headers();
        this.cookies = Cookie.parseAll(call.request().url(), response.headers());
        this.code = response.code();
        this.responseBodyDto = response.body();
        ResponseBody errorBody = response.errorBody();
        this.responseErrorDto = null;
        if (errorBody != null) {
            try {
                String responseErrorString = errorBody.string();
                if (errorType == String.class) {
                    this.responseErrorDto = (E) responseErrorString;
                } else {
                    this.responseErrorDto = Jackson.readJson(responseErrorString, errorType);
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public R body() {
        return responseBodyDto;
    }

    public E error() {
        return responseErrorDto;
    }

    public List<Cookie> getCookies() {
        return cookies;
    }

    public Cookie getCookie(String name) {
        if (name == null) {
            return null;
        }
        if (!cookies.isEmpty()) {
            for (Cookie cookie : cookies) {
                if (name.equals(cookie.name())) {
                    return cookie;
                }
            }
        }
        return null;
    }

    public Headers getHeaders() {
        return headers;
    }

    public int getCode() {
        return code;
    }

    public Response<R> getResponse() {
        return response;
    }

    public Request getRequest() {
        return request;
    }
}
