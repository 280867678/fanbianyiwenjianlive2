package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.i0.c;
import okhttp3.i0.g.f;
import okhttp3.u;

/* compiled from: Request.java */
/* loaded from: classes2.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    final v f10293a;

    /* renamed from: b  reason: collision with root package name */
    final String f10294b;

    /* renamed from: c  reason: collision with root package name */
    final u f10295c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final c0 f10296d;
    final Map<Class<?>, Object> e;
    @Nullable
    private volatile d f;

    /* compiled from: Request.java */
    /* loaded from: classes2.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        v f10297a;

        /* renamed from: b  reason: collision with root package name */
        String f10298b;

        /* renamed from: c  reason: collision with root package name */
        u.a f10299c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        c0 f10300d;
        Map<Class<?>, Object> e;

        public a() {
            this.e = Collections.emptyMap();
            this.f10298b = "GET";
            this.f10299c = new u.a();
        }

        public a a(v vVar) {
            if (vVar != null) {
                this.f10297a = vVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public a b(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                return a(v.f(str));
            }
            throw new NullPointerException("url == null");
        }

        public a c() {
            return a("GET", (c0) null);
        }

        public a d() {
            return a("HEAD", (c0) null);
        }

        public a c(c0 c0Var) {
            return a("POST", c0Var);
        }

        public a d(c0 c0Var) {
            return a("PUT", c0Var);
        }

        public a a(URL url) {
            if (url != null) {
                return a(v.f(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        a(b0 b0Var) {
            Map<Class<?>, Object> map;
            this.e = Collections.emptyMap();
            this.f10297a = b0Var.f10293a;
            this.f10298b = b0Var.f10294b;
            this.f10300d = b0Var.f10296d;
            if (b0Var.e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(b0Var.e);
            }
            this.e = map;
            this.f10299c = b0Var.f10295c.c();
        }

        public a a(String str, String str2) {
            this.f10299c.a(str, str2);
            return this;
        }

        public a a(String str) {
            this.f10299c.d(str);
            return this;
        }

        public a a(u uVar) {
            this.f10299c = uVar.c();
            return this;
        }

        public a b(String str, String str2) {
            this.f10299c.d(str, str2);
            return this;
        }

        public a a(d dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? a(HttpHeaders.HEAD_KEY_CACHE_CONTROL) : b(HttpHeaders.HEAD_KEY_CACHE_CONTROL, dVar2);
        }

        public a b() {
            return a(c.f10351d);
        }

        public a b(c0 c0Var) {
            return a("PATCH", c0Var);
        }

        public a a(@Nullable c0 c0Var) {
            return a("DELETE", c0Var);
        }

        public a a(String str, @Nullable c0 c0Var) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (c0Var != null && !f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (c0Var != null || !f.e(str)) {
                this.f10298b = str;
                this.f10300d = c0Var;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        public a a(@Nullable Object obj) {
            return a((Class<? super Class>) Object.class, (Class) obj);
        }

        public <T> a a(Class<? super T> cls, @Nullable T t) {
            if (cls != null) {
                if (t == null) {
                    this.e.remove(cls);
                } else {
                    if (this.e.isEmpty()) {
                        this.e = new LinkedHashMap();
                    }
                    this.e.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        public b0 a() {
            if (this.f10297a != null) {
                return new b0(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    b0(a aVar) {
        this.f10293a = aVar.f10297a;
        this.f10294b = aVar.f10298b;
        this.f10295c = aVar.f10299c.a();
        this.f10296d = aVar.f10300d;
        this.e = c.a(aVar.e);
    }

    @Nullable
    public String a(String str) {
        return this.f10295c.a(str);
    }

    public List<String> b(String str) {
        return this.f10295c.c(str);
    }

    public u c() {
        return this.f10295c;
    }

    public boolean d() {
        return this.f10293a.i();
    }

    public String e() {
        return this.f10294b;
    }

    public a f() {
        return new a(this);
    }

    @Nullable
    public Object g() {
        return a(Object.class);
    }

    public v h() {
        return this.f10293a;
    }

    public String toString() {
        return "Request{method=" + this.f10294b + ", url=" + this.f10293a + ", tags=" + this.e + '}';
    }

    @Nullable
    public c0 a() {
        return this.f10296d;
    }

    public d b() {
        d dVar = this.f;
        if (dVar != null) {
            return dVar;
        }
        d a2 = d.a(this.f10295c);
        this.f = a2;
        return a2;
    }

    @Nullable
    public <T> T a(Class<? extends T> cls) {
        return (T) cls.cast(this.e.get(cls));
    }
}
