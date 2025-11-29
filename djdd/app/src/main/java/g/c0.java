package g;

import f.d.h.a;
import g.k0.c;
import g.k0.i.f;
import g.u;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    final v f11782a;

    /* renamed from: b  reason: collision with root package name */
    final String f11783b;

    /* renamed from: c  reason: collision with root package name */
    final u f11784c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final d0 f11785d;

    /* renamed from: e  reason: collision with root package name */
    final Map<Class<?>, Object> f11786e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private volatile d f11787f;

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    public static class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        v f11788a;

        /* renamed from: b  reason: collision with root package name */
        String f11789b;

        /* renamed from: c  reason: collision with root package name */
        u.a f11790c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        d0 f11791d;

        /* renamed from: e  reason: collision with root package name */
        Map<Class<?>, Object> f11792e;

        public a() {
            this.f11792e = Collections.emptyMap();
            this.f11789b = "GET";
            this.f11790c = new u.a();
        }

        public a a(v vVar) {
            if (vVar != null) {
                this.f11788a = vVar;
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
            return a("GET", (d0) null);
        }

        public a d() {
            return a("HEAD", (d0) null);
        }

        public a c(d0 d0Var) {
            return a(a.b.POST, d0Var);
        }

        public a d(d0 d0Var) {
            return a("PUT", d0Var);
        }

        public a a(URL url) {
            if (url != null) {
                return a(v.f(url.toString()));
            }
            throw new NullPointerException("url == null");
        }

        a(c0 c0Var) {
            Map<Class<?>, Object> map;
            this.f11792e = Collections.emptyMap();
            this.f11788a = c0Var.f11782a;
            this.f11789b = c0Var.f11783b;
            this.f11791d = c0Var.f11785d;
            if (c0Var.f11786e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(c0Var.f11786e);
            }
            this.f11792e = map;
            this.f11790c = c0Var.f11784c.c();
        }

        public a a(String str, String str2) {
            this.f11790c.a(str, str2);
            return this;
        }

        public a a(String str) {
            this.f11790c.d(str);
            return this;
        }

        public a a(u uVar) {
            this.f11790c = uVar.c();
            return this;
        }

        public a b(String str, String str2) {
            this.f11790c.d(str, str2);
            return this;
        }

        public a a(d dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? a("Cache-Control") : b("Cache-Control", dVar2);
        }

        public a b() {
            return a(c.EMPTY_REQUEST);
        }

        public a b(d0 d0Var) {
            return a("PATCH", d0Var);
        }

        public a a(@Nullable d0 d0Var) {
            return a("DELETE", d0Var);
        }

        public a a(String str, @Nullable d0 d0Var) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (d0Var != null && !f.b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (d0Var != null || !f.e(str)) {
                this.f11789b = str;
                this.f11791d = d0Var;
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
                    this.f11792e.remove(cls);
                } else {
                    if (this.f11792e.isEmpty()) {
                        this.f11792e = new LinkedHashMap();
                    }
                    this.f11792e.put(cls, cls.cast(t));
                }
                return this;
            }
            throw new NullPointerException("type == null");
        }

        public c0 a() {
            if (this.f11788a != null) {
                return new c0(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    c0(a aVar) {
        this.f11782a = aVar.f11788a;
        this.f11783b = aVar.f11789b;
        this.f11784c = aVar.f11790c.a();
        this.f11785d = aVar.f11791d;
        this.f11786e = c.a(aVar.f11792e);
    }

    @Nullable
    public String a(String str) {
        return this.f11784c.a(str);
    }

    public List<String> b(String str) {
        return this.f11784c.c(str);
    }

    public u c() {
        return this.f11784c;
    }

    public boolean d() {
        return this.f11782a.i();
    }

    public String e() {
        return this.f11783b;
    }

    public a f() {
        return new a(this);
    }

    @Nullable
    public Object g() {
        return a(Object.class);
    }

    public v h() {
        return this.f11782a;
    }

    public String toString() {
        return "Request{method=" + this.f11783b + ", url=" + this.f11782a + ", tags=" + this.f11786e + '}';
    }

    @Nullable
    public d0 a() {
        return this.f11785d;
    }

    public d b() {
        d dVar = this.f11787f;
        if (dVar != null) {
            return dVar;
        }
        d a2 = d.a(this.f11784c);
        this.f11787f = a2;
        return a2;
    }

    @Nullable
    public <T> T a(Class<? extends T> cls) {
        return (T) cls.cast(this.f11786e.get(cls));
    }
}
