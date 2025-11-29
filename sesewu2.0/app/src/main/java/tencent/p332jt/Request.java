package tencent.p332jt;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p176et.C1795b;
import tencent.p332jt.C2805v;
import tencent.p363kt.C3002e;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.d0 */
/* loaded from: classes.dex */
public final class Request {

    /* renamed from: a */
    public final HttpUrl f12098a;

    /* renamed from: b */
    public final String f12099b;

    /* renamed from: c */
    public final C2805v f12100c;
    @Nullable

    /* renamed from: d */
    public final AbstractC2790h0 f12101d;

    /* renamed from: e */
    public final Map<Class<?>, Object> f12102e;
    @Nullable

    /* renamed from: f */
    public volatile CacheControl f12103f;

    public Request(C2780a aVar) {
        Map<Class<?>, Object> map;
        this.f12098a = aVar.f12104a;
        this.f12099b = aVar.f12105b;
        this.f12100c = new C2805v(aVar.f12106c);
        this.f12101d = aVar.f12107d;
        Map<Class<?>, Object> map2 = aVar.f12108e;
        byte[] bArr = C3002e.f12975a;
        if (map2.isEmpty()) {
            map = Collections.emptyMap();
        } else {
            map = Collections.unmodifiableMap(new LinkedHashMap(map2));
        }
        this.f12102e = map;
    }

    /* renamed from: a */
    public CacheControl m7663a() {
        CacheControl hVar = this.f12103f;
        if (hVar != null) {
            return hVar;
        }
        CacheControl a = CacheControl.m7647a(this.f12100c);
        this.f12103f = a;
        return a;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Request{method=");
        T.append(this.f12099b);
        T.append(", url=");
        T.append(this.f12098a);
        T.append(", tags=");
        T.append(this.f12102e);
        T.append('}');
        return T.toString();
    }

    /* compiled from: Request.java */
    /* renamed from: tencent.jt.d0$a */
    /* loaded from: classes.dex */
    public static class C2780a {
        @Nullable

        /* renamed from: a */
        public HttpUrl f12104a;

        /* renamed from: b */
        public String f12105b;

        /* renamed from: c */
        public C2805v.C2806a f12106c;
        @Nullable

        /* renamed from: d */
        public AbstractC2790h0 f12107d;

        /* renamed from: e */
        public Map<Class<?>, Object> f12108e;

        public C2780a() {
            this.f12108e = Collections.emptyMap();
            this.f12105b = "GET";
            this.f12106c = new C2805v.C2806a();
        }

        /* renamed from: a */
        public Request m7662a() {
            if (this.f12104a != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }

        /* renamed from: b */
        public C2780a m7661b(String str, String str2) {
            C2805v.C2806a aVar = this.f12106c;
            Objects.requireNonNull(aVar);
            C2805v.m7607a(str);
            C2805v.m7606b(str2, str);
            aVar.m7594e(str);
            aVar.f12288a.add(str);
            aVar.f12288a.add(str2.trim());
            return this;
        }

        /* renamed from: c */
        public C2780a m7660c(C2805v vVar) {
            this.f12106c = vVar.m7603e();
            return this;
        }

        /* renamed from: d */
        public C2780a m7659d(String str, @Nullable AbstractC2790h0 h0Var) {
            Objects.requireNonNull(str, "method == null");
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (h0Var == null || C1795b.m8852f(str)) {
                if (h0Var == null) {
                    if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                        throw new IllegalArgumentException(outline.m3661E("method ", str, " must have a request body."));
                    }
                }
                this.f12105b = str;
                this.f12107d = h0Var;
                return this;
            } else {
                throw new IllegalArgumentException(outline.m3661E("method ", str, " must not have a request body."));
            }
        }

        /* renamed from: e */
        public <T> C2780a m7658e(Class<? super T> cls, @Nullable T t) {
            Objects.requireNonNull(cls, "type == null");
            if (t == null) {
                this.f12108e.remove(cls);
            } else {
                if (this.f12108e.isEmpty()) {
                    this.f12108e = new LinkedHashMap();
                }
                this.f12108e.put(cls, cls.cast(t));
            }
            return this;
        }

        /* renamed from: f */
        public C2780a m7657f(String str) {
            Objects.requireNonNull(str, "url == null");
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                StringBuilder T = outline.m3646T("http:");
                T.append(str.substring(3));
                str = T.toString();
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                StringBuilder T2 = outline.m3646T("https:");
                T2.append(str.substring(4));
                str = T2.toString();
            }
            m7656g(HttpUrl.m7584j(str));
            return this;
        }

        /* renamed from: g */
        public C2780a m7656g(HttpUrl wVar) {
            Objects.requireNonNull(wVar, "url == null");
            this.f12104a = wVar;
            return this;
        }

        public C2780a(Request d0Var) {
            Map<Class<?>, Object> map;
            this.f12108e = Collections.emptyMap();
            this.f12104a = d0Var.f12098a;
            this.f12105b = d0Var.f12099b;
            this.f12107d = d0Var.f12101d;
            if (d0Var.f12102e.isEmpty()) {
                map = Collections.emptyMap();
            } else {
                map = new LinkedHashMap<>(d0Var.f12102e);
            }
            this.f12108e = map;
            this.f12106c = d0Var.f12100c.m7603e();
        }
    }
}
