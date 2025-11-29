package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.C6512u;
import okhttp3.internal.C6448c;
import okhttp3.internal.p322c.HttpMethod;

/* compiled from: Request.java */
/* renamed from: okhttp3.ab */
/* loaded from: classes2.dex */
public final class C6410ab {

    /* renamed from: a */
    final HttpUrl f32873a;

    /* renamed from: b */
    final String f32874b;

    /* renamed from: c */
    final C6512u f32875c;
    @Nullable

    /* renamed from: d */
    final RequestBody f32876d;

    /* renamed from: e */
    final Map<Class<?>, Object> f32877e;
    @Nullable

    /* renamed from: f */
    private volatile CacheControl f32878f;

    C6410ab(C6411a aVar) {
        this.f32873a = aVar.f32879a;
        this.f32874b = aVar.f32880b;
        this.f32875c = aVar.f32881c.m1050a();
        this.f32876d = aVar.f32882d;
        this.f32877e = C6448c.m1623a(aVar.f32883e);
    }

    /* renamed from: a */
    public HttpUrl m1892a() {
        return this.f32873a;
    }

    /* renamed from: b */
    public String m1889b() {
        return this.f32874b;
    }

    /* renamed from: c */
    public C6512u m1887c() {
        return this.f32875c;
    }

    @Nullable
    /* renamed from: a */
    public String m1890a(String str) {
        return this.f32875c.m1063a(str);
    }

    /* renamed from: b */
    public List<String> m1888b(String str) {
        return this.f32875c.m1054c(str);
    }

    @Nullable
    /* renamed from: d */
    public RequestBody m1886d() {
        return this.f32876d;
    }

    @Nullable
    /* renamed from: e */
    public Object m1885e() {
        return m1891a(Object.class);
    }

    @Nullable
    /* renamed from: a */
    public <T> T m1891a(Class<? extends T> cls) {
        return (T) cls.cast(this.f32877e.get(cls));
    }

    /* renamed from: f */
    public C6411a m1884f() {
        return new C6411a(this);
    }

    /* renamed from: g */
    public CacheControl m1883g() {
        CacheControl dVar = this.f32878f;
        if (dVar != null) {
            return dVar;
        }
        CacheControl a = CacheControl.m1768a(this.f32875c);
        this.f32878f = a;
        return a;
    }

    /* renamed from: h */
    public boolean m1882h() {
        return this.f32873a.m1017d();
    }

    public String toString() {
        return "Request{method=" + this.f32874b + ", url=" + this.f32873a + ", tags=" + this.f32877e + '}';
    }

    /* compiled from: Request.java */
    /* renamed from: okhttp3.ab$a */
    /* loaded from: classes2.dex */
    public static class C6411a {
        @Nullable

        /* renamed from: a */
        HttpUrl f32879a;

        /* renamed from: b */
        String f32880b;

        /* renamed from: c */
        C6512u.C6513a f32881c;
        @Nullable

        /* renamed from: d */
        RequestBody f32882d;

        /* renamed from: e */
        Map<Class<?>, Object> f32883e;

        public C6411a() {
            this.f32883e = Collections.emptyMap();
            this.f32880b = "GET";
            this.f32881c = new C6512u.C6513a();
        }

        C6411a(C6410ab abVar) {
            Map<Class<?>, Object> map;
            this.f32883e = Collections.emptyMap();
            this.f32879a = abVar.f32873a;
            this.f32880b = abVar.f32874b;
            this.f32882d = abVar.f32876d;
            if (abVar.f32877e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(abVar.f32877e);
            }
            this.f32883e = map;
            this.f32881c = abVar.f32875c.m1053d();
        }

        /* renamed from: a */
        public C6411a m1871a(HttpUrl vVar) {
            if (vVar != null) {
                this.f32879a = vVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C6411a m1878a(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                return m1871a(HttpUrl.m1008h(str));
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C6411a m1875a(URL url) {
            if (url != null) {
                return m1871a(HttpUrl.m1008h(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C6411a m1877a(String str, String str2) {
            this.f32881c.m1039d(str, str2);
            return this;
        }

        /* renamed from: b */
        public C6411a m1868b(String str, String str2) {
            this.f32881c.m1048a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C6411a m1869b(String str) {
            this.f32881c.m1042c(str);
            return this;
        }

        /* renamed from: a */
        public C6411a m1872a(C6512u uVar) {
            this.f32881c = uVar.m1053d();
            return this;
        }

        /* renamed from: a */
        public C6411a m1873a(CacheControl dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? m1869b(HttpHeaders.HEAD_KEY_CACHE_CONTROL) : m1877a(HttpHeaders.HEAD_KEY_CACHE_CONTROL, dVar2);
        }

        /* renamed from: a */
        public C6411a m1881a() {
            return m1876a("GET", (RequestBody) null);
        }

        /* renamed from: b */
        public C6411a m1870b() {
            return m1876a("HEAD", (RequestBody) null);
        }

        /* renamed from: a */
        public C6411a m1874a(RequestBody acVar) {
            return m1876a("POST", acVar);
        }

        /* renamed from: b */
        public C6411a m1867b(@Nullable RequestBody acVar) {
            return m1876a("DELETE", acVar);
        }

        /* renamed from: c */
        public C6411a m1866c() {
            return m1867b(C6448c.f33230d);
        }

        /* renamed from: c */
        public C6411a m1865c(RequestBody acVar) {
            return m1876a("PUT", acVar);
        }

        /* renamed from: d */
        public C6411a m1863d(RequestBody acVar) {
            return m1876a("PATCH", acVar);
        }

        /* renamed from: a */
        public C6411a m1876a(String str, @Nullable RequestBody acVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (acVar != null && !HttpMethod.m1578c(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (acVar != null || !HttpMethod.m1579b(str)) {
                this.f32880b = str;
                this.f32882d = acVar;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        /* renamed from: a */
        public C6411a m1879a(@Nullable Object obj) {
            return m1880a((Class<? super Class>) Object.class, (Class) obj);
        }

        /* renamed from: a */
        public <T> C6411a m1880a(Class<? super T> cls, @Nullable T t) {
            if (cls != null) {
                if (t == null) {
                    this.f32883e.remove(cls);
                } else {
                    if (this.f32883e.isEmpty()) {
                        this.f32883e = new LinkedHashMap();
                    }
                    this.f32883e.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        /* renamed from: d */
        public C6410ab m1864d() {
            if (this.f32879a != null) {
                return new C6410ab(this);
            }
            throw new IllegalStateException("url == null");
        }
    }
}
