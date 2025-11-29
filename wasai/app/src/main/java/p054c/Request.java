package p054c;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import javax.annotation.Nullable;
import p054c.Headers;
import p054c.p055a.p058c.HttpMethod;

/* renamed from: c.aa */
/* loaded from: classes.dex */
public final class Request {

    /* renamed from: a */
    final HttpUrl f4805a;

    /* renamed from: b */
    final String f4806b;

    /* renamed from: c */
    final Headers f4807c;
    @Nullable

    /* renamed from: d */
    final RequestBody f4808d;

    /* renamed from: e */
    final Object f4809e;

    /* renamed from: f */
    private volatile CacheControl f4810f;

    Request(C0872a aVar) {
        this.f4805a = aVar.f4811a;
        this.f4806b = aVar.f4812b;
        this.f4807c = aVar.f4813c.m21039a();
        this.f4808d = aVar.f4814d;
        this.f4809e = aVar.f4815e != null ? aVar.f4815e : this;
    }

    /* renamed from: a */
    public HttpUrl m21196a() {
        return this.f4805a;
    }

    /* renamed from: b */
    public String m21194b() {
        return this.f4806b;
    }

    /* renamed from: c */
    public Headers m21193c() {
        return this.f4807c;
    }

    /* renamed from: a */
    public String m21195a(String str) {
        return this.f4807c.m21046a(str);
    }

    @Nullable
    /* renamed from: d */
    public RequestBody m21192d() {
        return this.f4808d;
    }

    /* renamed from: e */
    public Object m21191e() {
        return this.f4809e;
    }

    /* renamed from: f */
    public C0872a m21190f() {
        return new C0872a(this);
    }

    /* renamed from: g */
    public CacheControl m21189g() {
        CacheControl dVar = this.f4810f;
        if (dVar != null) {
            return dVar;
        }
        CacheControl a = CacheControl.m21129a(this.f4807c);
        this.f4810f = a;
        return a;
    }

    /* renamed from: h */
    public boolean m21188h() {
        return this.f4805a.m21014d();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f4806b);
        sb.append(", url=");
        sb.append(this.f4805a);
        sb.append(", tag=");
        Object obj = this.f4809e;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }

    /* compiled from: Request.java */
    /* renamed from: c.aa$a */
    /* loaded from: classes.dex */
    public static class C0872a {

        /* renamed from: a */
        HttpUrl f4811a;

        /* renamed from: b */
        String f4812b;

        /* renamed from: c */
        Headers.C0892a f4813c;

        /* renamed from: d */
        RequestBody f4814d;

        /* renamed from: e */
        Object f4815e;

        public C0872a() {
            this.f4812b = "GET";
            this.f4813c = new Headers.C0892a();
        }

        C0872a(Request aaVar) {
            this.f4811a = aaVar.f4805a;
            this.f4812b = aaVar.f4806b;
            this.f4814d = aaVar.f4808d;
            this.f4815e = aaVar.f4809e;
            this.f4813c = aaVar.f4807c.m21043b();
        }

        /* renamed from: a */
        public C0872a m21183a(HttpUrl tVar) {
            if (tVar != null) {
                this.f4811a = tVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C0872a m21181a(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                HttpUrl e = HttpUrl.m21011e(str);
                if (e != null) {
                    return m21183a(e);
                }
                throw new IllegalArgumentException("unexpected url: " + str);
            }
            throw new NullPointerException("url == null");
        }

        /* renamed from: a */
        public C0872a m21179a(String str, String str2) {
            this.f4813c.m21034c(str, str2);
            return this;
        }

        /* renamed from: b */
        public C0872a m21176b(String str, String str2) {
            this.f4813c.m21037a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C0872a m21177b(String str) {
            this.f4813c.m21036b(str);
            return this;
        }

        /* renamed from: a */
        public C0872a m21184a(Headers sVar) {
            this.f4813c = sVar.m21043b();
            return this;
        }

        /* renamed from: a */
        public C0872a m21185a(CacheControl dVar) {
            String dVar2 = dVar.toString();
            return dVar2.isEmpty() ? m21177b(COSRequestHeaderKey.CACHE_CONTROL) : m21179a(COSRequestHeaderKey.CACHE_CONTROL, dVar2);
        }

        /* renamed from: a */
        public C0872a m21187a() {
            return m21180a("GET", (RequestBody) null);
        }

        /* renamed from: a */
        public C0872a m21186a(RequestBody abVar) {
            return m21180a("POST", abVar);
        }

        /* renamed from: a */
        public C0872a m21180a(String str, @Nullable RequestBody abVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (abVar != null && !HttpMethod.m21442c(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            } else if (abVar != null || !HttpMethod.m21443b(str)) {
                this.f4812b = str;
                this.f4814d = abVar;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
        }

        /* renamed from: a */
        public C0872a m21182a(Object obj) {
            this.f4815e = obj;
            return this;
        }

        /* renamed from: b */
        public Request m21178b() {
            if (this.f4811a != null) {
                return new Request(this);
            }
            throw new IllegalStateException("url == null");
        }
    }
}
