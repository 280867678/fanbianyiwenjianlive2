package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.AbstractC11955t;
import com.squareup.okhttp.AbstractC11961v;
import com.squareup.okhttp.C11810a;
import com.squareup.okhttp.C11826h;
import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11945o;
import com.squareup.okhttp.C11948q;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.C11962w;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.AbstractC11879c;
import com.squareup.okhttp.internal.AbstractC11883d;
import com.squareup.okhttp.internal.AbstractC11884e;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.p331a.C11835b;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.net.CacheRequest;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Date;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocketFactory;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20173c;
import okio.C20184k;
import okio.C20188o;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* renamed from: com.squareup.okhttp.internal.a.f */
/* loaded from: classes5.dex */
public final class C11849f {

    /* renamed from: a */
    public static final int f40232a = 20;

    /* renamed from: e */
    private static final AbstractC11961v f40233e = new AbstractC11961v() { // from class: com.squareup.okhttp.internal.a.f.1
        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: a */
        public C11945o mo31889a() {
            return null;
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: b */
        public long mo31888b() {
            return 0L;
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: c */
        public AbstractC20178e mo31887c() {
            return new C20173c();
        }
    };

    /* renamed from: b */
    final C11948q f40234b;

    /* renamed from: c */
    long f40235c = -1;

    /* renamed from: d */
    public final boolean f40236d;

    /* renamed from: f */
    private C11826h f40237f;

    /* renamed from: g */
    private C11857l f40238g;

    /* renamed from: h */
    private C11962w f40239h;

    /* renamed from: i */
    private final C11958u f40240i;

    /* renamed from: j */
    private AbstractC11861o f40241j;

    /* renamed from: k */
    private boolean f40242k;

    /* renamed from: l */
    private final C11952s f40243l;

    /* renamed from: m */
    private C11952s f40244m;

    /* renamed from: n */
    private C11958u f40245n;

    /* renamed from: o */
    private C11958u f40246o;

    /* renamed from: p */
    private C11958u f40247p;

    /* renamed from: q */
    private AbstractC20203v f40248q;

    /* renamed from: r */
    private AbstractC20177d f40249r;

    /* renamed from: s */
    private AbstractC20204w f40250s;

    /* renamed from: t */
    private AbstractC20178e f40251t;

    /* renamed from: u */
    private InputStream f40252u;

    /* renamed from: v */
    private CacheRequest f40253v;

    /* renamed from: w */
    private C11835b f40254w;

    public C11849f(C11948q qVar, C11952s sVar, boolean z, C11826h hVar, C11857l lVar, C11856k kVar, C11958u uVar) {
        this.f40234b = qVar;
        this.f40243l = sVar;
        this.f40236d = z;
        this.f40237f = hVar;
        this.f40238g = lVar;
        this.f40248q = kVar;
        this.f40240i = uVar;
        if (hVar != null) {
            AbstractC11883d.f40381a.mo32001b(hVar, this);
            this.f40239h = hVar.m32676d();
            return;
        }
        this.f40239h = null;
    }

    /* renamed from: a */
    public void m32589a() throws IOException {
        if (this.f40254w == null) {
            if (this.f40241j == null) {
                C11952s b = m32577b(this.f40243l);
                AbstractC11884e a = AbstractC11883d.f40381a.mo32004a(this.f40234b);
                C11958u a2 = a != null ? a.mo32390a(b) : null;
                this.f40254w = new C11835b.C11837a(System.currentTimeMillis(), b, a2).m32635a();
                this.f40244m = this.f40254w.f40176a;
                this.f40245n = this.f40254w.f40177b;
                if (a != null) {
                    a.mo32391a(this.f40254w);
                }
                if (a2 != null && this.f40245n == null) {
                    C11892i.m32366a(a2.m31926h());
                }
                C11952s sVar = this.f40244m;
                if (sVar != null) {
                    if (this.f40237f == null) {
                        m32585a(sVar);
                    }
                    if (AbstractC11883d.f40381a.mo31998c(this.f40237f) == this || AbstractC11883d.f40381a.mo31996e(this.f40237f)) {
                        this.f40241j = AbstractC11883d.f40381a.mo32008a(this.f40237f, this);
                        if (m32574c() && this.f40248q == null) {
                            this.f40248q = this.f40241j.mo32510a(b);
                            return;
                        }
                        return;
                    }
                    throw new AssertionError();
                }
                if (this.f40237f != null) {
                    AbstractC11883d.f40381a.mo32006a(this.f40234b.m32020m(), this.f40237f);
                    this.f40237f = null;
                }
                C11958u uVar = this.f40245n;
                if (uVar != null) {
                    this.f40247p = uVar.m31924i().m31910a(this.f40243l).m31898c(m32584a(this.f40240i)).m31902b(m32584a(this.f40245n)).m31915a();
                } else {
                    this.f40247p = new C11958u.C11960a().m31910a(this.f40243l).m31898c(m32584a(this.f40240i)).m31913a(Protocol.HTTP_1_1).m31914a(504).m31906a("Unsatisfiable Request (only-if-cached)").m31907a(f40233e).m31915a();
                }
                if (this.f40247p.m31926h() != null) {
                    m32579a(this.f40247p.m31926h().mo31887c());
                    return;
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private static C11958u m32584a(C11958u uVar) {
        return (uVar == null || uVar.m31926h() == null) ? uVar : uVar.m31924i().m31907a((AbstractC11961v) null).m31915a();
    }

    /* renamed from: a */
    private void m32585a(C11952s sVar) throws IOException {
        HostnameVerifier hostnameVerifier;
        if (this.f40237f == null) {
            if (this.f40238g == null) {
                String host = sVar.m31988a().getHost();
                if (host == null || host.length() == 0) {
                    throw new UnknownHostException(sVar.m31988a().toString());
                }
                SSLSocketFactory sSLSocketFactory = null;
                if (sVar.m31971j()) {
                    sSLSocketFactory = this.f40234b.m32023j();
                    hostnameVerifier = this.f40234b.m32022k();
                } else {
                    hostnameVerifier = null;
                }
                this.f40238g = new C11857l(new C11810a(host, C11892i.m32356a(sVar.m31988a()), this.f40234b.m32024i(), sSLSocketFactory, hostnameVerifier, this.f40234b.m32021l(), this.f40234b.m32029d(), this.f40234b.m32016q()), sVar.m31985b(), this.f40234b.m32028e(), this.f40234b.m32020m(), AbstractC11879c.f40369a, AbstractC11883d.f40381a.mo31999b(this.f40234b));
            }
            this.f40237f = this.f40238g.m32532a(sVar.m31980d());
            AbstractC11883d.f40381a.mo32001b(this.f40237f, this);
            if (!AbstractC11883d.f40381a.mo31997d(this.f40237f)) {
                AbstractC11883d.f40381a.mo32010a(this.f40237f, this.f40234b.m32051a(), this.f40234b.m32033b(), this.f40234b.m32031c(), m32588a(this.f40237f, sVar));
                if (AbstractC11883d.f40381a.mo31996e(this.f40237f)) {
                    AbstractC11883d.f40381a.mo32000b(this.f40234b.m32020m(), this.f40237f);
                }
                AbstractC11883d.f40381a.mo31999b(this.f40234b).m32370b(this.f40237f.m32676d());
            }
            AbstractC11883d.f40381a.mo32011a(this.f40237f, this.f40234b.m32033b(), this.f40234b.m32031c());
            this.f40239h = this.f40237f.m32676d();
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public void m32578b() {
        if (this.f40235c == -1) {
            this.f40235c = System.currentTimeMillis();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m32574c() {
        return C11851g.m32556b(this.f40243l.m31980d()) && !C11892i.m32368a().equals(this.f40248q);
    }

    /* renamed from: d */
    public AbstractC20203v m32573d() {
        if (this.f40254w != null) {
            return this.f40248q;
        }
        throw new IllegalStateException();
    }

    /* renamed from: e */
    public AbstractC20177d m32572e() {
        AbstractC20177d dVar = this.f40249r;
        if (dVar != null) {
            return dVar;
        }
        AbstractC20203v d = m32573d();
        if (d == null) {
            return null;
        }
        AbstractC20177d a = C20188o.m7402a(d);
        this.f40249r = a;
        return a;
    }

    /* renamed from: f */
    public boolean m32571f() {
        return this.f40247p != null;
    }

    /* renamed from: g */
    public C11952s m32570g() {
        return this.f40243l;
    }

    /* renamed from: h */
    public C11958u m32569h() {
        C11958u uVar = this.f40247p;
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalStateException();
    }

    /* renamed from: i */
    public AbstractC20178e m32568i() {
        if (this.f40247p != null) {
            return this.f40251t;
        }
        throw new IllegalStateException();
    }

    /* renamed from: j */
    public InputStream m32567j() {
        InputStream inputStream = this.f40252u;
        if (inputStream != null) {
            return inputStream;
        }
        InputStream g = C20188o.m7401a(m32568i()).mo7341g();
        this.f40252u = g;
        return g;
    }

    /* renamed from: k */
    public C11826h m32566k() {
        return this.f40237f;
    }

    /* renamed from: a */
    public C11849f m32581a(IOException iOException, AbstractC20203v vVar) {
        C11826h hVar;
        C11857l lVar = this.f40238g;
        if (!(lVar == null || (hVar = this.f40237f) == null)) {
            lVar.m32533a(hVar, iOException);
        }
        boolean z = vVar == null || (vVar instanceof C11856k);
        if (this.f40238g == null && this.f40237f == null) {
            return null;
        }
        C11857l lVar2 = this.f40238g;
        if ((lVar2 == null || lVar2.m32534a()) && m32576b(iOException) && z) {
            return new C11849f(this.f40234b, this.f40243l, this.f40236d, m32562o(), this.f40238g, (C11856k) vVar, this.f40240i);
        }
        return null;
    }

    /* renamed from: a */
    public C11849f m32582a(IOException iOException) {
        return m32581a(iOException, this.f40248q);
    }

    /* renamed from: b */
    private boolean m32576b(IOException iOException) {
        return !((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) && !(iOException instanceof ProtocolException);
    }

    /* renamed from: l */
    public C11962w m32565l() {
        return this.f40239h;
    }

    /* renamed from: s */
    private void m32558s() throws IOException {
        AbstractC11884e a = AbstractC11883d.f40381a.mo32004a(this.f40234b);
        if (a != null) {
            if (C11835b.m32644a(this.f40247p, this.f40244m)) {
                this.f40253v = a.mo32389a(m32584a(this.f40247p));
            } else if (C11851g.m32557a(this.f40244m.m31980d())) {
                try {
                    a.mo32387b(this.f40244m);
                } catch (IOException unused) {
                }
            }
        }
    }

    /* renamed from: m */
    public void m32564m() throws IOException {
        AbstractC11861o oVar = this.f40241j;
        if (!(oVar == null || this.f40237f == null)) {
            oVar.mo32506c();
        }
        this.f40237f = null;
    }

    /* renamed from: n */
    public void m32563n() {
        AbstractC11861o oVar = this.f40241j;
        if (oVar != null) {
            try {
                oVar.mo32512a(this);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: o */
    public C11826h m32562o() {
        AbstractC20177d dVar = this.f40249r;
        if (dVar != null) {
            C11892i.m32366a(dVar);
        } else {
            AbstractC20203v vVar = this.f40248q;
            if (vVar != null) {
                C11892i.m32366a(vVar);
            }
        }
        AbstractC20178e eVar = this.f40251t;
        if (eVar == null) {
            C11826h hVar = this.f40237f;
            if (hVar != null) {
                C11892i.m32358a(hVar.m32675e());
            }
            this.f40237f = null;
            return null;
        }
        C11892i.m32366a(eVar);
        C11892i.m32366a(this.f40252u);
        AbstractC11861o oVar = this.f40241j;
        if (oVar == null || this.f40237f == null || oVar.mo32505d()) {
            if (this.f40237f != null && !AbstractC11883d.f40381a.mo32012a(this.f40237f)) {
                this.f40237f = null;
            }
            C11826h hVar2 = this.f40237f;
            this.f40237f = null;
            return hVar2;
        }
        C11892i.m32358a(this.f40237f.m32675e());
        this.f40237f = null;
        return null;
    }

    /* renamed from: a */
    private void m32579a(AbstractC20204w wVar) throws IOException {
        this.f40250s = wVar;
        if (!this.f40242k || !"gzip".equalsIgnoreCase(this.f40247p.m31937b("Content-Encoding"))) {
            this.f40251t = C20188o.m7401a(wVar);
            return;
        }
        this.f40247p = this.f40247p.m31924i().m31901b("Content-Encoding").m31901b("Content-Length").m31915a();
        this.f40251t = C20188o.m7401a(new C20184k(wVar));
    }

    /* renamed from: p */
    public boolean m32561p() {
        if (this.f40243l.m31980d().equals("HEAD")) {
            return false;
        }
        int c = this.f40247p.m31936c();
        return (((c >= 100 && c < 200) || c == 204 || c == 304) && C11853i.m32550a(this.f40246o) == -1 && !C20551j.f63427b.equalsIgnoreCase(this.f40246o.m31937b(C20552k.f63617g))) ? false : true;
    }

    /* renamed from: b */
    private C11952s m32577b(C11952s sVar) throws IOException {
        C11952s.C11954a h = sVar.m31973h();
        if (sVar.m31986a("Host") == null) {
            h.m31963a("Host", m32580a(sVar.m31988a()));
        }
        C11826h hVar = this.f40237f;
        if ((hVar == null || hVar.m32667m() != Protocol.HTTP_1_0) && sVar.m31986a("Connection") == null) {
            h.m31963a("Connection", C20552k.f63461J);
        }
        if (sVar.m31986a("Accept-Encoding") == null) {
            this.f40242k = true;
            h.m31963a("Accept-Encoding", "gzip");
        }
        CookieHandler f = this.f40234b.m32027f();
        if (f != null) {
            C11853i.m32552a(h, f.get(sVar.m31985b(), C11853i.m32553a(h.m31953d().m31978e(), (String) null)));
        }
        return h.m31953d();
    }

    /* renamed from: a */
    public static String m32580a(URL url) {
        if (C11892i.m32356a(url) == C11892i.m32362a(url.getProtocol())) {
            return url.getHost();
        }
        return url.getHost() + C16737c.f52579I + url.getPort();
    }

    /* renamed from: q */
    public void m32560q() throws IOException {
        if (this.f40247p == null) {
            if (this.f40244m == null && this.f40245n == null) {
                throw new IllegalStateException("call sendRequest() first!");
            } else if (this.f40244m != null) {
                AbstractC20177d dVar = this.f40249r;
                if (dVar != null && dVar.mo7351b().m7488a() > 0) {
                    this.f40249r.flush();
                }
                if (this.f40235c == -1) {
                    if (C11853i.m32551a(this.f40244m) == -1) {
                        AbstractC20203v vVar = this.f40248q;
                        if (vVar instanceof C11856k) {
                            this.f40244m = this.f40244m.m31973h().m31963a("Content-Length", Long.toString(((C11856k) vVar).m32536a())).m31953d();
                        }
                    }
                    this.f40241j.mo32507b(this.f40244m);
                }
                AbstractC20203v vVar2 = this.f40248q;
                if (vVar2 != null) {
                    AbstractC20177d dVar2 = this.f40249r;
                    if (dVar2 != null) {
                        dVar2.close();
                    } else {
                        vVar2.close();
                    }
                    if ((this.f40248q instanceof C11856k) && !C11892i.m32368a().equals(this.f40248q)) {
                        this.f40241j.mo32511a((C11856k) this.f40248q);
                    }
                }
                this.f40241j.mo32513a();
                this.f40246o = this.f40241j.mo32508b().m31910a(this.f40244m).m31912a(this.f40237f.m32669k()).m31904a(C11853i.f40259b, Long.toString(this.f40235c)).m31904a(C11853i.f40260c, Long.toString(System.currentTimeMillis())).m31915a();
                AbstractC11883d.f40381a.mo32009a(this.f40237f, this.f40246o.m31939b());
                m32587a(this.f40246o.m31928g());
                C11958u uVar = this.f40245n;
                if (uVar != null) {
                    if (m32583a(uVar, this.f40246o)) {
                        this.f40247p = this.f40245n.m31924i().m31910a(this.f40243l).m31898c(m32584a(this.f40240i)).m31911a(m32586a(this.f40245n.m31928g(), this.f40246o.m31928g())).m31902b(m32584a(this.f40245n)).m31908a(m32584a(this.f40246o)).m31915a();
                        this.f40241j.mo32504e();
                        m32564m();
                        AbstractC11884e a = AbstractC11883d.f40381a.mo32004a(this.f40234b);
                        a.mo32392a();
                        a.mo32388a(this.f40245n, m32584a(this.f40247p));
                        if (this.f40245n.m31926h() != null) {
                            m32579a(this.f40245n.m31926h().mo31887c());
                            return;
                        }
                        return;
                    }
                    C11892i.m32366a(this.f40245n.m31926h());
                }
                this.f40247p = this.f40246o.m31924i().m31910a(this.f40243l).m31898c(m32584a(this.f40240i)).m31902b(m32584a(this.f40245n)).m31908a(m32584a(this.f40246o)).m31915a();
                if (!m32561p()) {
                    this.f40250s = this.f40241j.mo32509a(this.f40253v);
                    this.f40251t = C20188o.m7401a(this.f40250s);
                    return;
                }
                m32558s();
                m32579a(this.f40241j.mo32509a(this.f40253v));
            }
        }
    }

    /* renamed from: a */
    private static boolean m32583a(C11958u uVar, C11958u uVar2) {
        Date b;
        if (uVar2.m31936c() == 304) {
            return true;
        }
        Date b2 = uVar.m31928g().m32073b("Last-Modified");
        return (b2 == null || (b = uVar2.m31928g().m32073b("Last-Modified")) == null || b.getTime() >= b2.getTime()) ? false : true;
    }

    /* renamed from: a */
    private static C11942n m32586a(C11942n nVar, C11942n nVar2) throws IOException {
        C11942n.C11944a aVar = new C11942n.C11944a();
        for (int i = 0; i < nVar.m32080a(); i++) {
            String a = nVar.m32079a(i);
            String b = nVar.m32074b(i);
            if ((!C20552k.f63620j.equals(a) || !b.startsWith("1")) && (!C11853i.m32548a(a) || nVar2.m32078a(a) == null)) {
                aVar.m32067a(a, b);
            }
        }
        for (int i2 = 0; i2 < nVar2.m32080a(); i2++) {
            String a2 = nVar2.m32079a(i2);
            if (C11853i.m32548a(a2)) {
                aVar.m32067a(a2, nVar2.m32074b(i2));
            }
        }
        return aVar.m32070a();
    }

    /* renamed from: a */
    private C11952s m32588a(C11826h hVar, C11952s sVar) throws IOException {
        String str;
        if (!hVar.m32676d().m31876f()) {
            return null;
        }
        String host = sVar.m31988a().getHost();
        int a = C11892i.m32356a(sVar.m31988a());
        if (a == C11892i.m32362a("https")) {
            str = host;
        } else {
            str = host + C16737c.f52579I + a;
        }
        C11952s.C11954a a2 = new C11952s.C11954a().m31962a(new URL("https", host, a, "/")).m31963a("Host", str).m31963a(C20552k.f63615e, C20552k.f63461J);
        String a3 = sVar.m31986a("User-Agent");
        if (a3 != null) {
            a2.m31963a("User-Agent", a3);
        }
        String a4 = sVar.m31986a("Proxy-Authorization");
        if (a4 != null) {
            a2.m31963a("Proxy-Authorization", a4);
        }
        return a2.m31953d();
    }

    /* renamed from: a */
    public void m32587a(C11942n nVar) throws IOException {
        CookieHandler f = this.f40234b.m32027f();
        if (f != null) {
            f.put(this.f40243l.m31985b(), C11853i.m32553a(nVar, (String) null));
        }
    }

    /* renamed from: r */
    public C11952s m32559r() throws IOException {
        if (this.f40247p != null) {
            Proxy b = m32565l() != null ? m32565l().m31880b() : this.f40234b.m32029d();
            int c = this.f40247p.m31936c();
            if (c != 307) {
                if (c != 401) {
                    if (c != 407) {
                        switch (c) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                return null;
                        }
                    } else if (b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                }
                return C11853i.m32555a(this.f40234b.m32021l(), this.f40247p, b);
            } else if (!this.f40243l.m31980d().equals("GET") && !this.f40243l.m31980d().equals("HEAD")) {
                return null;
            }
            String b2 = this.f40247p.m31937b("Location");
            if (b2 == null) {
                return null;
            }
            URL url = new URL(this.f40243l.m31988a(), b2);
            if (!url.getProtocol().equals("https") && !url.getProtocol().equals("http")) {
                return null;
            }
            if (!url.getProtocol().equals(this.f40243l.m31988a().getProtocol()) && !this.f40234b.m32019n()) {
                return null;
            }
            C11952s.C11954a h = this.f40243l.m31973h();
            if (C11851g.m32556b(this.f40243l.m31980d())) {
                h.m31964a("GET", (AbstractC11955t) null);
                h.m31958b(C20552k.f63617g);
                h.m31958b("Content-Length");
                h.m31958b("Content-Type");
            }
            if (!m32575b(url)) {
                h.m31958b("Authorization");
            }
            return h.m31962a(url).m31953d();
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public boolean m32575b(URL url) {
        URL a = this.f40243l.m31988a();
        return a.getHost().equals(url.getHost()) && C11892i.m32356a(a) == C11892i.m32356a(url) && a.getProtocol().equals(url.getProtocol());
    }
}
