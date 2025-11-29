package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.C7580u;
import okhttp3.internal.C7516c;
import okhttp3.internal.p349c.HttpMethod;

/* compiled from: Request.java */
/* renamed from: okhttp3.ab */
/* loaded from: classes2.dex */
public final class C7478ab {

    /* renamed from: a */
    final HttpUrl f36391a;

    /* renamed from: b */
    final String f36392b;

    /* renamed from: c */
    final C7580u f36393c;
    @Nullable

    /* renamed from: d */
    final RequestBody f36394d;

    /* renamed from: e */
    final Map<Class<?>, Object> f36395e;
    @Nullable

    /* renamed from: f */
    private volatile CacheControl f36396f;

    C7478ab(C7479a aVar) {
        this.f36391a = aVar.f36397a;
        this.f36392b = aVar.f36398b;
        this.f36393c = aVar.f36399c.m1050a();
        this.f36394d = aVar.f36400d;
        this.f36395e = C7516c.m1623a(aVar.f36401e);
    }

    /* renamed from: a */
    public HttpUrl m1892a() {
        return this.f36391a;
    }

    /* renamed from: b */
    public String m1889b() {
        return this.f36392b;
    }

    /* renamed from: c */
    public C7580u m1887c() {
        return this.f36393c;
    }

    @Nullable
    /* renamed from: a */
    public String m1890a(String str) {
        return this.f36393c.m1063a(str);
    }

    /* renamed from: b */
    public List<String> m1888b(String str) {
        return this.f36393c.m1054c(str);
    }

    @Nullable
    /* renamed from: d */
    public RequestBody m1886d() {
        return this.f36394d;
    }

    @Nullable
    /* renamed from: e */
    public Object m1885e() {
        return m1891a(Object.class);
    }

    @Nullable
    /* renamed from: a */
    public <T> T m1891a(Class<? extends T> cls) {
        return (T) cls.cast(this.f36395e.get(cls));
    }

    /* renamed from: f */
    public C7479a m1884f() {
        return new C7479a(this);
    }

    /* renamed from: g */
    public CacheControl m1883g() {
        CacheControl dVar = this.f36396f;
        if (dVar != null) {
            return dVar;
        }
        CacheControl a = CacheControl.m1768a(this.f36393c);
        this.f36396f = a;
        return a;
    }

    /* renamed from: h */
    public boolean m1882h() {
        return this.f36391a.m1017d();
    }

    public String toString() {
        return "Request{method=" + this.f36392b + ", url=" + this.f36391a + ", tags=" + this.f36395e + '}';
    }

    /* compiled from: Request.java */
    /* renamed from: okhttp3.ab$a */
    /* loaded from: classes2.dex */
    public static class C7479a {
        @Nullable

        /* renamed from: a */
        HttpUrl f36397a;

        /* renamed from: b */
        String f36398b;

        /* renamed from: c */
        C7580u.C7581a f36399c;
        @Nullable

        /* renamed from: d */
        RequestBody f36400d;

        /* renamed from: e */
        Map<Class<?>, Object> f36401e;

        public C7479a() {
            this.f36401e = Collections.emptyMap();
            this.f36398b = "GET";
            this.f36399c = new C7580u.C7581a();
        }

        C7479a(C7478ab abVar) {
            Map<Class<?>, Object> map;
            this.f36401e = Collections.emptyMap();
            this.f36397a = abVar.f36391a;
            this.f36398b = abVar.f36392b;
            this.f36400d = abVar.f36394d;
            if (abVar.f36395e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(abVar.f36395e);
            }
            this.f36401e = map;
            this.f36399c = abVar.f36393c.m1053d();
        }

        /* renamed from: a */
        public C7479a m1871a(HttpUrl vVar) {
            if (vVar != null) {
                this.f36397a = vVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C7479a m1878a(String str) {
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
        public C7479a m1875a(URL url) {
            if (url != null) {
                return m1871a(HttpUrl.m1008h(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C7479a m1877a(String str, String str2) {
            this.f36399c.m1039d(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7479a m1868b(String str, String str2) {
            this.f36399c.m1048a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7479a m1869b(String str) {
            this.f36399c.m1042c(str);
            return this;
        }

        /* renamed from: a */
        public C7479a m1872a(C7580u uVar) {
            this.f36399c = uVar.m1053d();
            return this;
        }

        /* renamed from: a */
        public C7479a m1873a(CacheControl dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? m1869b(HttpHeaders.HEAD_KEY_CACHE_CONTROL) : m1877a(HttpHeaders.HEAD_KEY_CACHE_CONTROL, dVar2);
        }

        /* renamed from: a */
        public C7479a m1881a() {
            return m1876a("GET", (RequestBody) null);
        }

        /* renamed from: b */
        public C7479a m1870b() {
            return m1876a("HEAD", (RequestBody) null);
        }

        /* renamed from: a */
        public C7479a m1874a(RequestBody acVar) {
            return m1876a("POST", acVar);
        }

        /* renamed from: b */
        public C7479a m1867b(@Nullable RequestBody acVar) {
            return m1876a("DELETE", acVar);
        }

        /* renamed from: c */
        public C7479a m1866c() {
            return m1867b(C7516c.f36748d);
        }

        /* renamed from: c */
        public C7479a m1865c(RequestBody acVar) {
            return m1876a("PUT", acVar);
        }

        /* renamed from: d */
        public C7479a m1863d(RequestBody acVar) {
            return m1876a("PATCH", acVar);
        }

        /* renamed from: a */
        public C7479a m1876a(String str, @Nullable RequestBody acVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (acVar != null && !HttpMethod.m1578c(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (acVar != null || !HttpMethod.m1579b(str)) {
                this.f36398b = str;
                this.f36400d = acVar;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        /* renamed from: a */
        public C7479a m1879a(@Nullable Object obj) {
            return m1880a((Class<? super Class>) Object.class, (Class) obj);
        }

        /* renamed from: a */
        public <T> C7479a m1880a(Class<? super T> cls, @Nullable T t) {
            if (cls != null) {
                if (t == null) {
                    this.f36401e.remove(cls);
                } else {
                    if (this.f36401e.isEmpty()) {
                        this.f36401e = new LinkedHashMap();
                    }
                    this.f36401e.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        /* renamed from: d */
        public C7478ab m1864d() {
            if (this.f36397a != null) {
                return new C7478ab(this);
            }
            throw new IllegalStateException("url == null");
        }
    }
}
