package com.squareup.okhttp;

import com.android.volley.toolbox.C3132g;
import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.internal.C11886g;
import com.squareup.okhttp.internal.p331a.C11851g;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

/* renamed from: com.squareup.okhttp.s */
/* loaded from: classes5.dex */
public final class C11952s {

    /* renamed from: a */
    private final String f40680a;

    /* renamed from: b */
    private final String f40681b;

    /* renamed from: c */
    private final C11942n f40682c;

    /* renamed from: d */
    private final AbstractC11955t f40683d;

    /* renamed from: e */
    private final Object f40684e;

    /* renamed from: f */
    private volatile URL f40685f;

    /* renamed from: g */
    private volatile URI f40686g;

    /* renamed from: h */
    private volatile C11819d f40687h;

    private C11952s(C11954a aVar) {
        this.f40680a = aVar.f40688a;
        this.f40681b = aVar.f40690c;
        this.f40682c = aVar.f40691d.m32070a();
        this.f40683d = aVar.f40692e;
        this.f40684e = aVar.f40693f != null ? aVar.f40693f : this;
        this.f40685f = aVar.f40689b;
    }

    /* renamed from: a */
    public URL m31988a() {
        try {
            URL url = this.f40685f;
            if (url != null) {
                return url;
            }
            URL url2 = new URL(this.f40680a);
            this.f40685f = url2;
            return url2;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Malformed URL: " + this.f40680a, e);
        }
    }

    /* renamed from: b */
    public URI m31985b() throws IOException {
        try {
            URI uri = this.f40686g;
            if (uri != null) {
                return uri;
            }
            URI a = C11886g.m32386a().m32384a(this.f40685f);
            this.f40686g = a;
            return a;
        } catch (URISyntaxException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: c */
    public String m31982c() {
        return this.f40680a;
    }

    /* renamed from: d */
    public String m31980d() {
        return this.f40681b;
    }

    /* renamed from: e */
    public C11942n m31978e() {
        return this.f40682c;
    }

    /* renamed from: a */
    public String m31986a(String str) {
        return this.f40682c.m32078a(str);
    }

    /* renamed from: b */
    public List<String> m31983b(String str) {
        return this.f40682c.m32071c(str);
    }

    /* renamed from: f */
    public AbstractC11955t m31976f() {
        return this.f40683d;
    }

    /* renamed from: g */
    public Object m31974g() {
        return this.f40684e;
    }

    /* renamed from: h */
    public C11954a m31973h() {
        return new C11954a();
    }

    /* renamed from: i */
    public C11819d m31972i() {
        C11819d dVar = this.f40687h;
        if (dVar != null) {
            return dVar;
        }
        C11819d a = C11819d.m32712a(this.f40682c);
        this.f40687h = a;
        return a;
    }

    /* renamed from: j */
    public boolean m31971j() {
        return m31988a().getProtocol().equals("https");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f40681b);
        sb.append(", url=");
        sb.append(this.f40685f);
        sb.append(", tag=");
        Object obj = this.f40684e;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: com.squareup.okhttp.s$a */
    /* loaded from: classes5.dex */
    public static class C11954a {

        /* renamed from: a */
        private String f40688a;

        /* renamed from: b */
        private URL f40689b;

        /* renamed from: c */
        private String f40690c;

        /* renamed from: d */
        private C11942n.C11944a f40691d;

        /* renamed from: e */
        private AbstractC11955t f40692e;

        /* renamed from: f */
        private Object f40693f;

        public C11954a() {
            this.f40690c = "GET";
            this.f40691d = new C11942n.C11944a();
        }

        private C11954a(C11952s sVar) {
            this.f40688a = sVar.f40680a;
            this.f40689b = sVar.f40685f;
            this.f40690c = sVar.f40681b;
            this.f40692e = sVar.f40683d;
            this.f40693f = sVar.f40684e;
            this.f40691d = sVar.f40682c.m32072c();
        }

        /* renamed from: a */
        public C11954a m31965a(String str) {
            if (str != null) {
                this.f40688a = str;
                return this;
            }
            throw new IllegalArgumentException("url == null");
        }

        /* renamed from: a */
        public C11954a m31962a(URL url) {
            if (url != null) {
                this.f40689b = url;
                this.f40688a = url.toString();
                return this;
            }
            throw new IllegalArgumentException("url == null");
        }

        /* renamed from: a */
        public C11954a m31963a(String str, String str2) {
            this.f40691d.m32065b(str, str2);
            return this;
        }

        /* renamed from: b */
        public C11954a m31957b(String str, String str2) {
            this.f40691d.m32067a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C11954a m31958b(String str) {
            this.f40691d.m32066b(str);
            return this;
        }

        /* renamed from: a */
        public C11954a m31969a(C11942n nVar) {
            this.f40691d = nVar.m32072c();
            return this;
        }

        /* renamed from: a */
        public C11954a m31970a() {
            return m31964a("GET", (AbstractC11955t) null);
        }

        /* renamed from: b */
        public C11954a m31961b() {
            return m31964a("HEAD", (AbstractC11955t) null);
        }

        /* renamed from: a */
        public C11954a m31967a(AbstractC11955t tVar) {
            return m31964a("POST", tVar);
        }

        /* renamed from: c */
        public C11954a m31956c() {
            return m31964a("DELETE", (AbstractC11955t) null);
        }

        /* renamed from: b */
        public C11954a m31959b(AbstractC11955t tVar) {
            return m31964a("PUT", tVar);
        }

        /* renamed from: c */
        public C11954a m31954c(AbstractC11955t tVar) {
            return m31964a(C3132g.C3133a.f9394a, tVar);
        }

        /* renamed from: a */
        public C11954a m31964a(String str, AbstractC11955t tVar) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            } else if (tVar == null || C11851g.m32556b(str)) {
                this.f40690c = str;
                this.f40692e = tVar;
                return this;
            } else {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
        }

        /* renamed from: a */
        public C11954a m31966a(Object obj) {
            this.f40693f = obj;
            return this;
        }

        /* renamed from: d */
        public C11952s m31953d() {
            if (this.f40688a != null) {
                return new C11952s(this);
            }
            throw new IllegalStateException("url == null");
        }
    }
}
