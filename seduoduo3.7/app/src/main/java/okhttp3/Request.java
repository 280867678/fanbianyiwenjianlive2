package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* loaded from: classes3.dex */
public final class Request {

    /* renamed from: a */
    public final HttpUrl f41626a;

    /* renamed from: b */
    public final String f41627b;

    /* renamed from: c */
    public final Headers f41628c;

    /* renamed from: d */
    public final RequestBody f41629d;

    /* renamed from: e */
    public final Map<Class<?>, Object> f41630e;

    /* renamed from: f */
    public volatile CacheControl f41631f;

    public Request(Builder builder) {
        this.f41626a = builder.f41632a;
        this.f41627b = builder.f41633b;
        this.f41628c = builder.f41634c.m3296a();
        this.f41629d = builder.f41635d;
        this.f41630e = Util.m3054a(builder.f41636e);
    }

    /* renamed from: a */
    public String m3163a(String str) {
        return this.f41628c.m3298b(str);
    }

    /* renamed from: b */
    public List<String> m3161b(String str) {
        return this.f41628c.m3297c(str);
    }

    /* renamed from: c */
    public Headers m3160c() {
        return this.f41628c;
    }

    /* renamed from: d */
    public boolean m3159d() {
        return this.f41626a.m3263h();
    }

    /* renamed from: e */
    public String m3158e() {
        return this.f41627b;
    }

    /* renamed from: f */
    public Builder m3157f() {
        return new Builder(this);
    }

    /* renamed from: g */
    public HttpUrl m3156g() {
        return this.f41626a;
    }

    public String toString() {
        return "Request{method=" + this.f41627b + ", url=" + this.f41626a + ", tags=" + this.f41630e + '}';
    }

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public HttpUrl f41632a;

        /* renamed from: b */
        public String f41633b;

        /* renamed from: c */
        public Headers.Builder f41634c;

        /* renamed from: d */
        public RequestBody f41635d;

        /* renamed from: e */
        public Map<Class<?>, Object> f41636e;

        public Builder() {
            this.f41636e = Collections.emptyMap();
            this.f41633b = "GET";
            this.f41634c = new Headers.Builder();
        }

        /* renamed from: a */
        public Builder m3148a(HttpUrl httpUrl) {
            if (httpUrl != null) {
                this.f41632a = httpUrl;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: b */
        public Builder m3147b(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                return m3148a(HttpUrl.m3274b(str));
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public Builder m3152a(String str, String str2) {
            this.f41634c.m3294a(str, str2);
            return this;
        }

        /* renamed from: a */
        public Builder m3153a(String str) {
            this.f41634c.m3290c(str);
            return this;
        }

        public Builder(Request request) {
            Map<Class<?>, Object> map;
            this.f41636e = Collections.emptyMap();
            this.f41632a = request.f41626a;
            this.f41633b = request.f41627b;
            this.f41635d = request.f41629d;
            if (request.f41630e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(request.f41630e);
            }
            this.f41636e = map;
            this.f41634c = request.f41628c.m3306a();
        }

        /* renamed from: a */
        public Builder m3149a(Headers headers) {
            this.f41634c = headers.m3306a();
            return this;
        }

        /* renamed from: a */
        public Builder m3150a(CacheControl cacheControl) {
            String cacheControl2 = cacheControl.toString();
            return cacheControl2.isEmpty() ? m3153a("Cache-Control") : m3146b("Cache-Control", cacheControl2);
        }

        /* renamed from: b */
        public Builder m3146b(String str, String str2) {
            this.f41634c.m3288d(str, str2);
            return this;
        }

        /* renamed from: a */
        public Builder m3151a(String str, RequestBody requestBody) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (requestBody != null && !HttpMethod.m2868b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (requestBody != null || !HttpMethod.m2865e(str)) {
                this.f41633b = str;
                this.f41635d = requestBody;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        /* renamed from: a */
        public <T> Builder m3154a(Class<? super T> cls, T t) {
            if (cls != null) {
                if (t == null) {
                    this.f41636e.remove(cls);
                } else {
                    if (this.f41636e.isEmpty()) {
                        this.f41636e = new LinkedHashMap();
                    }
                    this.f41636e.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        /* renamed from: a */
        public Request m3155a() {
            if (this.f41632a != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    /* renamed from: a */
    public RequestBody m3165a() {
        return this.f41629d;
    }

    /* renamed from: b */
    public CacheControl m3162b() {
        CacheControl cacheControl = this.f41631f;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl a = CacheControl.m3408a(this.f41628c);
        this.f41631f = a;
        return a;
    }

    /* renamed from: a */
    public <T> T m3164a(Class<? extends T> cls) {
        return cls.cast(this.f41630e.get(cls));
    }
}
