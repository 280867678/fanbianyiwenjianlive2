package com.squareup.okhttp;

import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.internal.AbstractC11883d;
import com.squareup.okhttp.internal.AbstractC11884e;
import com.squareup.okhttp.internal.C11891h;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.p331a.AbstractC11861o;
import com.squareup.okhttp.internal.p331a.C11834a;
import com.squareup.okhttp.internal.p331a.C11849f;
import com.squareup.okhttp.internal.p333c.C11882b;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: com.squareup.okhttp.q */
/* loaded from: classes5.dex */
public final class C11948q implements Cloneable {

    /* renamed from: a */
    private static SSLSocketFactory f40659a;

    /* renamed from: d */
    private Proxy f40662d;

    /* renamed from: e */
    private List<Protocol> f40663e;

    /* renamed from: f */
    private ProxySelector f40664f;

    /* renamed from: g */
    private CookieHandler f40665g;

    /* renamed from: h */
    private AbstractC11884e f40666h;

    /* renamed from: i */
    private C11812c f40667i;

    /* renamed from: j */
    private SocketFactory f40668j;

    /* renamed from: k */
    private SSLSocketFactory f40669k;

    /* renamed from: l */
    private HostnameVerifier f40670l;

    /* renamed from: m */
    private AbstractC11811b f40671m;

    /* renamed from: n */
    private C11827i f40672n;

    /* renamed from: p */
    private int f40674p;

    /* renamed from: q */
    private int f40675q;

    /* renamed from: r */
    private int f40676r;

    /* renamed from: o */
    private boolean f40673o = true;

    /* renamed from: b */
    private final C11891h f40660b = new C11891h();

    /* renamed from: c */
    private C11939k f40661c = new C11939k();

    static {
        AbstractC11883d.f40381a = new AbstractC11883d() { // from class: com.squareup.okhttp.q.1
            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public AbstractC11861o mo32008a(C11826h hVar, C11849f fVar) throws IOException {
                return hVar.m32683a(fVar);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public boolean mo32012a(C11826h hVar) {
                return hVar.m32680b();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32007a(C11826h hVar, Object obj) throws IOException {
                hVar.m32678b(obj);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: b */
            public int mo32002b(C11826h hVar) {
                return hVar.m32665o();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: c */
            public Object mo31998c(C11826h hVar) {
                return hVar.m32688a();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32009a(C11826h hVar, Protocol protocol) {
                hVar.m32684a(protocol);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: b */
            public void mo32001b(C11826h hVar, C11849f fVar) {
                hVar.m32681a((Object) fVar);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32010a(C11826h hVar, int i, int i2, int i3, C11952s sVar) throws IOException {
                hVar.m32686a(i, i2, i3, sVar);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: d */
            public boolean mo31997d(C11826h hVar) {
                return hVar.m32677c();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: e */
            public boolean mo31996e(C11826h hVar) {
                return hVar.m32668l();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32011a(C11826h hVar, int i, int i2) throws IOException {
                hVar.m32687a(i, i2);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: f */
            public boolean mo31995f(C11826h hVar) {
                return hVar.m32673g();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32005a(C11942n.C11944a aVar, String str) {
                aVar.m32068a(str);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32003a(C11948q qVar, AbstractC11884e eVar) {
                qVar.m32046a(eVar);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public AbstractC11884e mo32004a(C11948q qVar) {
                return qVar.m32026g();
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: a */
            public void mo32006a(C11827i iVar, C11826h hVar) {
                iVar.m32662a(hVar);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: b */
            public void mo32000b(C11827i iVar, C11826h hVar) {
                iVar.m32659b(hVar);
            }

            @Override // com.squareup.okhttp.internal.AbstractC11883d
            /* renamed from: b */
            public C11891h mo31999b(C11948q qVar) {
                return qVar.f40660b;
            }
        };
    }

    /* renamed from: a */
    public void m32050a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0");
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis <= 2147483647L) {
                this.f40674p = (int) millis;
                return;
            }
            throw new IllegalArgumentException("Timeout too large.");
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: a */
    public int m32051a() {
        return this.f40674p;
    }

    /* renamed from: b */
    public void m32032b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0");
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis <= 2147483647L) {
                this.f40675q = (int) millis;
                return;
            }
            throw new IllegalArgumentException("Timeout too large.");
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: b */
    public int m32033b() {
        return this.f40675q;
    }

    /* renamed from: c */
    public void m32030c(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0");
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis <= 2147483647L) {
                this.f40676r = (int) millis;
                return;
            }
            throw new IllegalArgumentException("Timeout too large.");
        } else {
            throw new IllegalArgumentException("unit == null");
        }
    }

    /* renamed from: c */
    public int m32031c() {
        return this.f40676r;
    }

    /* renamed from: a */
    public C11948q m32040a(Proxy proxy) {
        this.f40662d = proxy;
        return this;
    }

    /* renamed from: d */
    public Proxy m32029d() {
        return this.f40662d;
    }

    /* renamed from: a */
    public C11948q m32039a(ProxySelector proxySelector) {
        this.f40664f = proxySelector;
        return this;
    }

    /* renamed from: e */
    public ProxySelector m32028e() {
        return this.f40664f;
    }

    /* renamed from: a */
    public C11948q m32041a(CookieHandler cookieHandler) {
        this.f40665g = cookieHandler;
        return this;
    }

    /* renamed from: f */
    public CookieHandler m32027f() {
        return this.f40665g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32046a(AbstractC11884e eVar) {
        this.f40666h = eVar;
        this.f40667i = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public AbstractC11884e m32026g() {
        return this.f40666h;
    }

    /* renamed from: a */
    public C11948q m32048a(C11812c cVar) {
        this.f40667i = cVar;
        this.f40666h = cVar != null ? cVar.f40099a : null;
        return this;
    }

    /* renamed from: h */
    public C11812c m32025h() {
        return this.f40667i;
    }

    /* renamed from: a */
    public C11948q m32037a(SocketFactory socketFactory) {
        this.f40668j = socketFactory;
        return this;
    }

    /* renamed from: i */
    public SocketFactory m32024i() {
        return this.f40668j;
    }

    /* renamed from: a */
    public C11948q m32035a(SSLSocketFactory sSLSocketFactory) {
        this.f40669k = sSLSocketFactory;
        return this;
    }

    /* renamed from: j */
    public SSLSocketFactory m32023j() {
        return this.f40669k;
    }

    /* renamed from: a */
    public C11948q m32036a(HostnameVerifier hostnameVerifier) {
        this.f40670l = hostnameVerifier;
        return this;
    }

    /* renamed from: k */
    public HostnameVerifier m32022k() {
        return this.f40670l;
    }

    /* renamed from: a */
    public C11948q m32049a(AbstractC11811b bVar) {
        this.f40671m = bVar;
        return this;
    }

    /* renamed from: l */
    public AbstractC11811b m32021l() {
        return this.f40671m;
    }

    /* renamed from: a */
    public C11948q m32047a(C11827i iVar) {
        this.f40672n = iVar;
        return this;
    }

    /* renamed from: m */
    public C11827i m32020m() {
        return this.f40672n;
    }

    /* renamed from: a */
    public C11948q m32034a(boolean z) {
        this.f40673o = z;
        return this;
    }

    /* renamed from: n */
    public boolean m32019n() {
        return this.f40673o;
    }

    /* renamed from: o */
    C11891h m32018o() {
        return this.f40660b;
    }

    /* renamed from: a */
    public C11948q m32045a(C11939k kVar) {
        if (kVar != null) {
            this.f40661c = kVar;
            return this;
        }
        throw new IllegalArgumentException("dispatcher == null");
    }

    /* renamed from: p */
    public C11939k m32017p() {
        return this.f40661c;
    }

    /* renamed from: a */
    public C11948q m32038a(List<Protocol> list) {
        List a = C11892i.m32355a(list);
        if (!a.contains(Protocol.HTTP_1_1)) {
            throw new IllegalArgumentException("protocols doesn't contain http/1.1: " + a);
        } else if (!a.contains(null)) {
            this.f40663e = C11892i.m32355a(a);
            return this;
        } else {
            throw new IllegalArgumentException("protocols must not contain null");
        }
    }

    /* renamed from: q */
    public List<Protocol> m32016q() {
        return this.f40663e;
    }

    /* renamed from: a */
    public C11820e m32043a(C11952s sVar) {
        return new C11820e(m32015r(), this.f40661c, sVar);
    }

    /* renamed from: a */
    public C11948q m32042a(Object obj) {
        this.f40661c.m32096a(obj);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public C11948q m32015r() {
        C11948q s = clone();
        if (s.f40664f == null) {
            s.f40664f = ProxySelector.getDefault();
        }
        if (s.f40665g == null) {
            s.f40665g = CookieHandler.getDefault();
        }
        if (s.f40668j == null) {
            s.f40668j = SocketFactory.getDefault();
        }
        if (s.f40669k == null) {
            s.f40669k = m32013t();
        }
        if (s.f40670l == null) {
            s.f40670l = C11882b.f40377a;
        }
        if (s.f40671m == null) {
            s.f40671m = C11834a.f40175a;
        }
        if (s.f40672n == null) {
            s.f40672n = C11827i.m32660b();
        }
        if (s.f40663e == null) {
            s.f40663e = C11892i.m32353a(Protocol.HTTP_2, Protocol.SPDY_3, Protocol.HTTP_1_1);
        }
        return s;
    }

    /* renamed from: t */
    private synchronized SSLSocketFactory m32013t() {
        if (f40659a == null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                f40659a = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException unused) {
                throw new AssertionError();
            }
        }
        return f40659a;
    }

    /* renamed from: s */
    public C11948q clone() {
        try {
            return (C11948q) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
