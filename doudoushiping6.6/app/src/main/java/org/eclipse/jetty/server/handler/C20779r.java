package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.C20615u;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20808v;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.p576e.C20921b;

/* renamed from: org.eclipse.jetty.server.handler.r */
/* loaded from: classes.dex */
public class C20779r extends C20769l {

    /* renamed from: l */
    private static final AbstractC20904e f64603l = C20902d.m3444a(C20779r.class);

    /* renamed from: a */
    C20751d f64604a;

    /* renamed from: b */
    AbstractC20925e f64605b;

    /* renamed from: c */
    AbstractC20925e f64606c;

    /* renamed from: d */
    AbstractC20925e f64607d;

    /* renamed from: e */
    String[] f64608e = {"index.html"};

    /* renamed from: g */
    C20560r f64609g = new C20560r();

    /* renamed from: h */
    C20599j f64610h;

    /* renamed from: i */
    boolean f64611i;

    /* renamed from: j */
    boolean f64612j;

    /* renamed from: k */
    boolean f64613k;

    /* renamed from: a */
    public C20560r m4339a() {
        return this.f64609g;
    }

    /* renamed from: a */
    public void m4334a(C20560r rVar) {
        this.f64609g = rVar;
    }

    /* renamed from: b */
    public boolean m4330b() {
        return this.f64611i;
    }

    /* renamed from: a */
    public void m4332a(boolean z) {
        this.f64611i = z;
    }

    /* renamed from: c */
    public boolean m4326c() {
        return this.f64612j;
    }

    /* renamed from: b */
    public void m4327b(boolean z) {
        this.f64612j = z;
    }

    /* renamed from: d */
    public boolean m4323d() {
        return this.f64613k;
    }

    /* renamed from: c */
    public void m4324c(boolean z) {
        this.f64613k = z;
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        C20751d.C20757f a = C20751d.m4513a();
        this.f64604a = a == null ? null : a.m4416s();
        C20751d dVar = this.f64604a;
        if (dVar != null) {
            this.f64611i = dVar.m4522A();
        }
        if (this.f64611i || C20921b.m3363j()) {
            super.doStart();
            return;
        }
        throw new IllegalStateException("Alias checking disabled");
    }

    /* renamed from: e */
    public AbstractC20925e m4321e() {
        AbstractC20925e eVar = this.f64605b;
        if (eVar == null) {
            return null;
        }
        return eVar;
    }

    /* renamed from: f */
    public String m4320f() {
        AbstractC20925e eVar = this.f64605b;
        if (eVar == null) {
            return null;
        }
        return eVar.toString();
    }

    /* renamed from: a */
    public void m4333a(AbstractC20925e eVar) {
        this.f64605b = eVar;
    }

    /* renamed from: a */
    public void m4338a(String str) {
        try {
            m4333a(AbstractC20925e.m3345c(str));
        } catch (Exception e) {
            f64603l.mo3414a(e.toString(), new Object[0]);
            f64603l.mo3393c(e);
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: g */
    public AbstractC20925e m4319g() {
        AbstractC20925e eVar = this.f64607d;
        if (eVar != null) {
            return eVar;
        }
        if (this.f64606c == null) {
            try {
                this.f64606c = AbstractC20925e.m3353a(getClass().getResource("/jetty-dir.css"));
            } catch (IOException e) {
                f64603l.mo3414a(e.toString(), new Object[0]);
                f64603l.mo3393c(e);
            }
        }
        return this.f64606c;
    }

    /* renamed from: b */
    public void m4329b(String str) {
        try {
            this.f64607d = AbstractC20925e.m3345c(str);
            if (!this.f64607d.mo3330a()) {
                AbstractC20904e eVar = f64603l;
                eVar.mo3414a("unable to find custom stylesheet: " + str, new Object[0]);
                this.f64607d = null;
            }
        } catch (Exception e) {
            f64603l.mo3414a(e.toString(), new Object[0]);
            f64603l.mo3393c(e);
            throw new IllegalArgumentException(str.toString());
        }
    }

    /* renamed from: h */
    public String m4318h() {
        return this.f64610h.toString();
    }

    /* renamed from: c */
    public void m4325c(String str) {
        this.f64610h = str == null ? null : new C20599j(str);
    }

    /* renamed from: d */
    public AbstractC20925e m4322d(String str) throws MalformedURLException {
        C20751d dVar;
        if (str == null || !str.startsWith("/")) {
            throw new MalformedURLException(str);
        }
        AbstractC20925e eVar = this.f64605b;
        if (eVar == null && ((dVar = this.f64604a) == null || (eVar = dVar.m4449y()) == null)) {
            return null;
        }
        try {
            return eVar.mo3329a(C20977w.m2922d(str));
        } catch (Exception e) {
            f64603l.mo3390d(e);
            return null;
        }
    }

    /* renamed from: a */
    protected AbstractC20925e m4337a(HttpServletRequest httpServletRequest) throws MalformedURLException {
        String str;
        String str2;
        Boolean valueOf = Boolean.valueOf(httpServletRequest.mo3907a(RequestDispatcher.f59331f) != null);
        if (valueOf == null || !valueOf.booleanValue()) {
            str2 = httpServletRequest.mo3908O();
            str = httpServletRequest.mo3909F();
        } else {
            str2 = (String) httpServletRequest.mo3907a(RequestDispatcher.f59334i);
            str = (String) httpServletRequest.mo3907a(RequestDispatcher.f59333h);
            if (str2 == null && str == null) {
                str2 = httpServletRequest.mo3908O();
                str = httpServletRequest.mo3909F();
            }
        }
        return m4322d(C20977w.m2928a(str2, str));
    }

    /* renamed from: i */
    public String[] m4317i() {
        return this.f64608e;
    }

    /* renamed from: a */
    public void m4331a(String[] strArr) {
        this.f64608e = strArr;
    }

    /* renamed from: b */
    protected AbstractC20925e m4328b(AbstractC20925e eVar) throws MalformedURLException, IOException {
        int i = 0;
        while (true) {
            String[] strArr = this.f64608e;
            if (i >= strArr.length) {
                return null;
            }
            AbstractC20925e a = eVar.mo3329a(strArr[i]);
            if (a.mo3330a() && !a.mo3326c()) {
                return a;
            }
            i++;
        }
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        boolean z;
        AbstractC20925e eVar;
        String str2;
        OutputStream uVar;
        if (!sVar.m4149as()) {
            if ("GET".equals(httpServletRequest.mo3989E())) {
                z = false;
            } else if (!"HEAD".equals(httpServletRequest.mo3989E())) {
                super.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                return;
            } else {
                z = true;
            }
            AbstractC20925e a = m4337a(httpServletRequest);
            if (a == null || !a.mo3330a()) {
                if (str.endsWith("/jetty-dir.css")) {
                    a = m4319g();
                    if (a != null) {
                        httpServletResponse.mo4046b("text/css");
                    } else {
                        return;
                    }
                } else {
                    super.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                    return;
                }
            }
            if (this.f64611i || a.mo3340k() == null) {
                sVar.m4139c(true);
                if (!a.mo3326c()) {
                    eVar = a;
                } else if (!httpServletRequest.mo3909F().endsWith("/")) {
                    httpServletResponse.mo3947h(httpServletResponse.mo3950e(C20977w.m2928a(httpServletRequest.mo3982M(), "/")));
                    return;
                } else {
                    AbstractC20925e b = m4328b(a);
                    if (b == null || !b.mo3330a()) {
                        m4336a(httpServletRequest, httpServletResponse, a);
                        sVar.m4139c(true);
                        return;
                    }
                    eVar = b;
                }
                long b2 = eVar.mo3327b();
                String str3 = null;
                if (this.f64613k) {
                    String i = httpServletRequest.mo3969i("If-None-Match");
                    str2 = eVar.m3336s();
                    if (!(i == null || eVar == null || !i.equals(str2))) {
                        httpServletResponse.mo3952d(304);
                        sVar.m4161ag().m4028v().m5720a(C20552k.f63603cp, str2);
                        return;
                    }
                } else {
                    str2 = null;
                }
                if (b2 > 0) {
                    long h = httpServletRequest.mo3970h("If-Modified-Since");
                    if (h > 0 && b2 / 1000 <= h / 1000) {
                        httpServletResponse.mo3952d(304);
                        return;
                    }
                }
                AbstractC20592e a2 = this.f64609g.m5604a(eVar.toString());
                if (a2 == null) {
                    a2 = this.f64609g.m5604a(httpServletRequest.mo3909F());
                }
                if (a2 != null) {
                    str3 = a2.toString();
                }
                m4335a(httpServletResponse, eVar, str3);
                httpServletResponse.mo3961a("Last-Modified", b2);
                if (this.f64613k) {
                    sVar.m4161ag().m4028v().m5720a(C20552k.f63603cp, str2);
                }
                if (!z) {
                    try {
                        uVar = httpServletResponse.mo4045c();
                    } catch (IllegalStateException unused) {
                        uVar = new C20615u(httpServletResponse.mo4044d());
                    }
                    OutputStream outputStream = uVar;
                    if (outputStream instanceof AbstractC20675b.C20677a) {
                        ((AbstractC20675b.C20677a) outputStream).m5029a(eVar.mo3322f());
                    } else {
                        eVar.m3358a(outputStream, 0L, eVar.mo3324d());
                    }
                }
            } else {
                f64603l.mo3400b(a + " aliased to " + a.mo3340k(), new Object[0]);
            }
        }
    }

    /* renamed from: a */
    protected void m4336a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AbstractC20925e eVar) throws IOException {
        if (this.f64612j) {
            String b = eVar.m3348b(httpServletRequest.mo3982M(), httpServletRequest.mo3909F().lastIndexOf("/") > 0);
            httpServletResponse.mo4046b("text/html; charset=UTF-8");
            httpServletResponse.mo4044d().println(b);
            return;
        }
        httpServletResponse.mo3954c(403);
    }

    /* renamed from: a */
    protected void m4335a(HttpServletResponse httpServletResponse, AbstractC20925e eVar, String str) {
        if (str != null) {
            httpServletResponse.mo4046b(str);
        }
        long d = eVar.mo3324d();
        if (httpServletResponse instanceof C20808v) {
            C20538h v = ((C20808v) httpServletResponse).m4028v();
            if (d > 0) {
                v.m5721a(C20552k.f63583bz, d);
            }
            if (this.f64610h != null) {
                v.m5719a(C20552k.f63533bB, this.f64610h);
                return;
            }
            return;
        }
        if (d > 0) {
            httpServletResponse.mo3960a("Content-Length", Long.toString(d));
        }
        C20599j jVar = this.f64610h;
        if (jVar != null) {
            httpServletResponse.mo3960a("Cache-Control", jVar.toString());
        }
    }
}
