package retrofit2;

import java.util.Objects;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public final class Response<T> {

    /* renamed from: a */
    public final okhttp3.Response f44594a;

    /* renamed from: b */
    public final T f44595b;

    /* renamed from: c */
    public final ResponseBody f44596c;

    public Response(okhttp3.Response response, T t, ResponseBody responseBody) {
        this.f44594a = response;
        this.f44595b = t;
        this.f44596c = responseBody;
    }

    /* renamed from: a */
    public static <T> Response<T> m173a(T t, okhttp3.Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.m3127f()) {
            return new Response<>(response, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* renamed from: b */
    public int m171b() {
        return this.f44594a.m3130c();
    }

    /* renamed from: c */
    public boolean m170c() {
        return this.f44594a.m3127f();
    }

    /* renamed from: d */
    public String m169d() {
        return this.f44594a.m3126g();
    }

    public String toString() {
        return this.f44594a.toString();
    }

    /* renamed from: a */
    public static <T> Response<T> m172a(ResponseBody responseBody, okhttp3.Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.m3127f()) {
            return new Response<>(response, null, responseBody);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    /* renamed from: a */
    public T m174a() {
        return this.f44595b;
    }
}
