package okhttp3;

import com.umeng.commonsdk.proguard.C16041ao;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.AbstractC19983ag;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20147r;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20034c;
import okhttp3.internal.connection.C20036d;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p527b.AbstractC20025f;
import okhttp3.internal.p532g.C20075f;
import okhttp3.internal.p533h.C20076a;
import okhttp3.internal.p534i.AbstractC20115c;
import okhttp3.internal.p534i.C20117e;
import okhttp3.internal.p535j.C20119a;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okhttp3.z */
/* loaded from: classes3.dex */
public class C20164z implements Cloneable, AbstractC19983ag.AbstractC19984a, AbstractC19999e.AbstractC20000a {

    /* renamed from: a */
    static final List<Protocol> f62319a = C20026c.m8313a(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: b */
    static final List<C20135l> f62320b = C20026c.m8313a(C20135l.f62199b, C20135l.f62201d);

    /* renamed from: A */
    final int f62321A;

    /* renamed from: B */
    final int f62322B;

    /* renamed from: C */
    final int f62323C;

    /* renamed from: D */
    final int f62324D;

    /* renamed from: c */
    final C20144p f62325c;
    @Nullable

    /* renamed from: d */
    final Proxy f62326d;

    /* renamed from: e */
    final List<Protocol> f62327e;

    /* renamed from: f */
    final List<C20135l> f62328f;

    /* renamed from: g */
    final List<AbstractC20158w> f62329g;

    /* renamed from: h */
    final List<AbstractC20158w> f62330h;

    /* renamed from: i */
    final AbstractC20147r.AbstractC20150a f62331i;

    /* renamed from: j */
    final ProxySelector f62332j;

    /* renamed from: k */
    final AbstractC20141n f62333k;
    @Nullable

    /* renamed from: l */
    final C19989c f62334l;
    @Nullable

    /* renamed from: m */
    final AbstractC20025f f62335m;

    /* renamed from: n */
    final SocketFactory f62336n;

    /* renamed from: o */
    final SSLSocketFactory f62337o;

    /* renamed from: p */
    final AbstractC20115c f62338p;

    /* renamed from: q */
    final HostnameVerifier f62339q;

    /* renamed from: r */
    final C20002g f62340r;

    /* renamed from: s */
    final AbstractC19987b f62341s;

    /* renamed from: t */
    final AbstractC19987b f62342t;

    /* renamed from: u */
    final C20133k f62343u;

    /* renamed from: v */
    final AbstractC20145q f62344v;

    /* renamed from: w */
    final boolean f62345w;

    /* renamed from: x */
    final boolean f62346x;

    /* renamed from: y */
    final boolean f62347y;

    /* renamed from: z */
    final int f62348z;

    static {
        AbstractC20008a.f61594a = new AbstractC20008a() { // from class: okhttp3.z.1
            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public void mo7559a(C20154u.C20155a aVar, String str) {
                aVar.m7734a(str);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public void mo7558a(C20154u.C20155a aVar, String str, String str2) {
                aVar.m7726c(str, str2);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public void mo7557a(C20166a aVar, AbstractC20025f fVar) {
                aVar.m7541a(fVar);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public boolean mo7561a(C20133k kVar, C20034c cVar) {
                return kVar.m7864b(cVar);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public C20034c mo7562a(C20133k kVar, C19967a aVar, C20039f fVar, C19982af afVar) {
                return kVar.m7868a(aVar, fVar, afVar);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public boolean mo7568a(C19967a aVar, C19967a aVar2) {
                return aVar.m8596a(aVar2);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public Socket mo7563a(C20133k kVar, C19967a aVar, C20039f fVar) {
                return kVar.m7869a(aVar, fVar);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: b */
            public void mo7555b(C20133k kVar, C20034c cVar) {
                kVar.m7867a(cVar);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public C20036d mo7564a(C20133k kVar) {
                return kVar.f62191a;
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public int mo7567a(C19977ad.C19978a aVar) {
                return aVar.f61374c;
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public void mo7560a(C20135l lVar, SSLSocket sSLSocket, boolean z) {
                lVar.m7860a(sSLSocket, z);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public boolean mo7569a(IllegalArgumentException illegalArgumentException) {
                return illegalArgumentException.getMessage().startsWith("Invalid URL host");
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public C20039f mo7566a(AbstractC19999e eVar) {
                return ((C19968aa) eVar).m8581i();
            }

            @Override // okhttp3.internal.AbstractC20008a
            @Nullable
            /* renamed from: a */
            public IOException mo7565a(AbstractC19999e eVar, @Nullable IOException iOException) {
                return ((C19968aa) eVar).m8585a(iOException);
            }

            @Override // okhttp3.internal.AbstractC20008a
            /* renamed from: a */
            public AbstractC19999e mo7556a(C20164z zVar, C19971ab abVar) {
                return C19968aa.m8583a(zVar, abVar, true);
            }
        };
    }

    public C20164z() {
        this(new C20166a());
    }

    C20164z(C20166a aVar) {
        boolean z;
        this.f62325c = aVar.f62351a;
        this.f62326d = aVar.f62352b;
        this.f62327e = aVar.f62353c;
        this.f62328f = aVar.f62354d;
        this.f62329g = C20026c.m8319a(aVar.f62355e);
        this.f62330h = C20026c.m8319a(aVar.f62356f);
        this.f62331i = aVar.f62357g;
        this.f62332j = aVar.f62358h;
        this.f62333k = aVar.f62359i;
        this.f62334l = aVar.f62360j;
        this.f62335m = aVar.f62361k;
        this.f62336n = aVar.f62362l;
        loop0: while (true) {
            z = false;
            for (C20135l lVar : this.f62328f) {
                z = (z || lVar.m7862a()) ? true : z;
            }
        }
        if (aVar.f62363m != null || !z) {
            this.f62337o = aVar.f62363m;
            this.f62338p = aVar.f62364n;
        } else {
            X509TrustManager a = C20026c.m8339a();
            this.f62337o = m7597a(a);
            this.f62338p = AbstractC20115c.m7943a(a);
        }
        if (this.f62337o != null) {
            C20075f.m8134c().mo8136b(this.f62337o);
        }
        this.f62339q = aVar.f62365o;
        this.f62340r = aVar.f62366p.m8418a(this.f62338p);
        this.f62341s = aVar.f62367q;
        this.f62342t = aVar.f62368r;
        this.f62343u = aVar.f62369s;
        this.f62344v = aVar.f62370t;
        this.f62345w = aVar.f62371u;
        this.f62346x = aVar.f62372v;
        this.f62347y = aVar.f62373w;
        this.f62348z = aVar.f62374x;
        this.f62321A = aVar.f62375y;
        this.f62322B = aVar.f62376z;
        this.f62323C = aVar.f62349A;
        this.f62324D = aVar.f62350B;
        if (this.f62329g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f62329g);
        } else if (this.f62330h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f62330h);
        }
    }

    /* renamed from: a */
    private static SSLSocketFactory m7597a(X509TrustManager x509TrustManager) {
        try {
            SSLContext b = C20075f.m8134c().mo8140b();
            b.init(null, new TrustManager[]{x509TrustManager}, null);
            return b.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw C20026c.m8327a("No System TLS", (Exception) e);
        }
    }

    /* renamed from: a */
    public int m7598a() {
        return this.f62348z;
    }

    /* renamed from: b */
    public int m7594b() {
        return this.f62321A;
    }

    /* renamed from: c */
    public int m7593c() {
        return this.f62322B;
    }

    /* renamed from: d */
    public int m7592d() {
        return this.f62323C;
    }

    /* renamed from: e */
    public int m7591e() {
        return this.f62324D;
    }

    @Nullable
    /* renamed from: f */
    public Proxy m7590f() {
        return this.f62326d;
    }

    /* renamed from: g */
    public ProxySelector m7589g() {
        return this.f62332j;
    }

    /* renamed from: h */
    public AbstractC20141n m7588h() {
        return this.f62333k;
    }

    @Nullable
    /* renamed from: i */
    public C19989c m7587i() {
        return this.f62334l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public AbstractC20025f m7586j() {
        C19989c cVar = this.f62334l;
        return cVar != null ? cVar.f61400a : this.f62335m;
    }

    /* renamed from: k */
    public AbstractC20145q m7585k() {
        return this.f62344v;
    }

    /* renamed from: l */
    public SocketFactory m7584l() {
        return this.f62336n;
    }

    /* renamed from: m */
    public SSLSocketFactory m7583m() {
        return this.f62337o;
    }

    /* renamed from: n */
    public HostnameVerifier m7582n() {
        return this.f62339q;
    }

    /* renamed from: o */
    public C20002g m7581o() {
        return this.f62340r;
    }

    /* renamed from: p */
    public AbstractC19987b m7580p() {
        return this.f62342t;
    }

    /* renamed from: q */
    public AbstractC19987b m7579q() {
        return this.f62341s;
    }

    /* renamed from: r */
    public C20133k m7578r() {
        return this.f62343u;
    }

    /* renamed from: s */
    public boolean m7577s() {
        return this.f62345w;
    }

    /* renamed from: t */
    public boolean m7576t() {
        return this.f62346x;
    }

    /* renamed from: u */
    public boolean m7575u() {
        return this.f62347y;
    }

    /* renamed from: v */
    public C20144p m7574v() {
        return this.f62325c;
    }

    /* renamed from: w */
    public List<Protocol> m7573w() {
        return this.f62327e;
    }

    /* renamed from: x */
    public List<C20135l> m7572x() {
        return this.f62328f;
    }

    /* renamed from: y */
    public List<AbstractC20158w> m7571y() {
        return this.f62329g;
    }

    /* renamed from: z */
    public List<AbstractC20158w> m7570z() {
        return this.f62330h;
    }

    /* renamed from: A */
    public AbstractC20147r.AbstractC20150a m7600A() {
        return this.f62331i;
    }

    @Override // okhttp3.AbstractC19999e.AbstractC20000a
    /* renamed from: a */
    public AbstractC19999e mo7596a(C19971ab abVar) {
        return C19968aa.m8583a(this, abVar, false);
    }

    @Override // okhttp3.AbstractC19983ag.AbstractC19984a
    /* renamed from: a */
    public AbstractC19983ag mo7595a(C19971ab abVar, AbstractC19985ah ahVar) {
        C20119a aVar = new C20119a(abVar, ahVar, new Random(), this.f62324D);
        aVar.m7918a(this);
        return aVar;
    }

    /* renamed from: B */
    public C20166a m7599B() {
        return new C20166a(this);
    }

    /* renamed from: okhttp3.z$a */
    /* loaded from: classes3.dex */
    public static final class C20166a {

        /* renamed from: A */
        int f62349A;

        /* renamed from: B */
        int f62350B;

        /* renamed from: a */
        C20144p f62351a;
        @Nullable

        /* renamed from: b */
        Proxy f62352b;

        /* renamed from: c */
        List<Protocol> f62353c;

        /* renamed from: d */
        List<C20135l> f62354d;

        /* renamed from: e */
        final List<AbstractC20158w> f62355e;

        /* renamed from: f */
        final List<AbstractC20158w> f62356f;

        /* renamed from: g */
        AbstractC20147r.AbstractC20150a f62357g;

        /* renamed from: h */
        ProxySelector f62358h;

        /* renamed from: i */
        AbstractC20141n f62359i;
        @Nullable

        /* renamed from: j */
        C19989c f62360j;
        @Nullable

        /* renamed from: k */
        AbstractC20025f f62361k;

        /* renamed from: l */
        SocketFactory f62362l;
        @Nullable

        /* renamed from: m */
        SSLSocketFactory f62363m;
        @Nullable

        /* renamed from: n */
        AbstractC20115c f62364n;

        /* renamed from: o */
        HostnameVerifier f62365o;

        /* renamed from: p */
        C20002g f62366p;

        /* renamed from: q */
        AbstractC19987b f62367q;

        /* renamed from: r */
        AbstractC19987b f62368r;

        /* renamed from: s */
        C20133k f62369s;

        /* renamed from: t */
        AbstractC20145q f62370t;

        /* renamed from: u */
        boolean f62371u;

        /* renamed from: v */
        boolean f62372v;

        /* renamed from: w */
        boolean f62373w;

        /* renamed from: x */
        int f62374x;

        /* renamed from: y */
        int f62375y;

        /* renamed from: z */
        int f62376z;

        public C20166a() {
            this.f62355e = new ArrayList();
            this.f62356f = new ArrayList();
            this.f62351a = new C20144p();
            this.f62353c = C20164z.f62319a;
            this.f62354d = C20164z.f62320b;
            this.f62357g = AbstractC20147r.m7777a(AbstractC20147r.f62249a);
            this.f62358h = ProxySelector.getDefault();
            if (this.f62358h == null) {
                this.f62358h = new C20076a();
            }
            this.f62359i = AbstractC20141n.f62239a;
            this.f62362l = SocketFactory.getDefault();
            this.f62365o = C20117e.f62087a;
            this.f62366p = C20002g.f61461a;
            this.f62367q = AbstractC19987b.f61395a;
            this.f62368r = AbstractC19987b.f61395a;
            this.f62369s = new C20133k();
            this.f62370t = AbstractC20145q.f62248a;
            this.f62371u = true;
            this.f62372v = true;
            this.f62373w = true;
            this.f62374x = 0;
            this.f62375y = 10000;
            this.f62376z = 10000;
            this.f62349A = 10000;
            this.f62350B = 0;
        }

        C20166a(C20164z zVar) {
            this.f62355e = new ArrayList();
            this.f62356f = new ArrayList();
            this.f62351a = zVar.f62325c;
            this.f62352b = zVar.f62326d;
            this.f62353c = zVar.f62327e;
            this.f62354d = zVar.f62328f;
            this.f62355e.addAll(zVar.f62329g);
            this.f62356f.addAll(zVar.f62330h);
            this.f62357g = zVar.f62331i;
            this.f62358h = zVar.f62332j;
            this.f62359i = zVar.f62333k;
            this.f62361k = zVar.f62335m;
            this.f62360j = zVar.f62334l;
            this.f62362l = zVar.f62336n;
            this.f62363m = zVar.f62337o;
            this.f62364n = zVar.f62338p;
            this.f62365o = zVar.f62339q;
            this.f62366p = zVar.f62340r;
            this.f62367q = zVar.f62341s;
            this.f62368r = zVar.f62342t;
            this.f62369s = zVar.f62343u;
            this.f62370t = zVar.f62344v;
            this.f62371u = zVar.f62345w;
            this.f62372v = zVar.f62346x;
            this.f62373w = zVar.f62347y;
            this.f62374x = zVar.f62348z;
            this.f62375y = zVar.f62321A;
            this.f62376z = zVar.f62322B;
            this.f62349A = zVar.f62323C;
            this.f62350B = zVar.f62324D;
        }

        /* renamed from: a */
        public C20166a m7553a(long j, TimeUnit timeUnit) {
            this.f62374x = C20026c.m8328a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: a */
        public C20166a m7550a(Duration duration) {
            this.f62374x = C20026c.m8328a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: b */
        public C20166a m7531b(long j, TimeUnit timeUnit) {
            this.f62375y = C20026c.m8328a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: b */
        public C20166a m7530b(Duration duration) {
            this.f62375y = C20026c.m8328a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: c */
        public C20166a m7524c(long j, TimeUnit timeUnit) {
            this.f62376z = C20026c.m8328a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: c */
        public C20166a m7523c(Duration duration) {
            this.f62376z = C20026c.m8328a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: d */
        public C20166a m7521d(long j, TimeUnit timeUnit) {
            this.f62349A = C20026c.m8328a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: d */
        public C20166a m7520d(Duration duration) {
            this.f62349A = C20026c.m8328a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: e */
        public C20166a m7519e(long j, TimeUnit timeUnit) {
            this.f62350B = C20026c.m8328a(C16041ao.f49873az, j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: e */
        public C20166a m7518e(Duration duration) {
            this.f62350B = C20026c.m8328a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: a */
        public C20166a m7552a(@Nullable Proxy proxy) {
            this.f62352b = proxy;
            return this;
        }

        /* renamed from: a */
        public C20166a m7551a(ProxySelector proxySelector) {
            if (proxySelector != null) {
                this.f62358h = proxySelector;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        /* renamed from: a */
        public C20166a m7539a(AbstractC20141n nVar) {
            if (nVar != null) {
                this.f62359i = nVar;
                return this;
            }
            throw new NullPointerException("cookieJar == null");
        }

        /* renamed from: a */
        void m7541a(@Nullable AbstractC20025f fVar) {
            this.f62361k = fVar;
            this.f62360j = null;
        }

        /* renamed from: a */
        public C20166a m7543a(@Nullable C19989c cVar) {
            this.f62360j = cVar;
            this.f62361k = null;
            return this;
        }

        /* renamed from: a */
        public C20166a m7537a(AbstractC20145q qVar) {
            if (qVar != null) {
                this.f62370t = qVar;
                return this;
            }
            throw new NullPointerException("dns == null");
        }

        /* renamed from: a */
        public C20166a m7548a(SocketFactory socketFactory) {
            if (socketFactory != null) {
                this.f62362l = socketFactory;
                return this;
            }
            throw new NullPointerException("socketFactory == null");
        }

        /* renamed from: a */
        public C20166a m7546a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.f62363m = sSLSocketFactory;
                this.f62364n = C20075f.m8134c().m8133c(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        /* renamed from: a */
        public C20166a m7545a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.f62363m = sSLSocketFactory;
                this.f62364n = AbstractC20115c.m7943a(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        /* renamed from: a */
        public C20166a m7547a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f62365o = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        /* renamed from: a */
        public C20166a m7542a(C20002g gVar) {
            if (gVar != null) {
                this.f62366p = gVar;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        /* renamed from: a */
        public C20166a m7544a(AbstractC19987b bVar) {
            if (bVar != null) {
                this.f62368r = bVar;
                return this;
            }
            throw new NullPointerException("authenticator == null");
        }

        /* renamed from: b */
        public C20166a m7528b(AbstractC19987b bVar) {
            if (bVar != null) {
                this.f62367q = bVar;
                return this;
            }
            throw new NullPointerException("proxyAuthenticator == null");
        }

        /* renamed from: a */
        public C20166a m7540a(C20133k kVar) {
            if (kVar != null) {
                this.f62369s = kVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        /* renamed from: a */
        public C20166a m7533a(boolean z) {
            this.f62371u = z;
            return this;
        }

        /* renamed from: b */
        public C20166a m7526b(boolean z) {
            this.f62372v = z;
            return this;
        }

        /* renamed from: c */
        public C20166a m7522c(boolean z) {
            this.f62373w = z;
            return this;
        }

        /* renamed from: a */
        public C20166a m7538a(C20144p pVar) {
            if (pVar != null) {
                this.f62351a = pVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        /* renamed from: a */
        public C20166a m7549a(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            } else if (arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            } else if (arrayList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            } else if (!arrayList.contains(null)) {
                arrayList.remove(Protocol.SPDY_3);
                this.f62353c = Collections.unmodifiableList(arrayList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null");
            }
        }

        /* renamed from: b */
        public C20166a m7529b(List<C20135l> list) {
            this.f62354d = C20026c.m8319a(list);
            return this;
        }

        /* renamed from: a */
        public List<AbstractC20158w> m7554a() {
            return this.f62355e;
        }

        /* renamed from: a */
        public C20166a m7534a(AbstractC20158w wVar) {
            if (wVar != null) {
                this.f62355e.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: b */
        public List<AbstractC20158w> m7532b() {
            return this.f62356f;
        }

        /* renamed from: b */
        public C20166a m7527b(AbstractC20158w wVar) {
            if (wVar != null) {
                this.f62356f.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: a */
        public C20166a m7535a(AbstractC20147r rVar) {
            if (rVar != null) {
                this.f62357g = AbstractC20147r.m7777a(rVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        /* renamed from: a */
        public C20166a m7536a(AbstractC20147r.AbstractC20150a aVar) {
            if (aVar != null) {
                this.f62357g = aVar;
                return this;
            }
            throw new NullPointerException("eventListenerFactory == null");
        }

        /* renamed from: c */
        public C20164z m7525c() {
            return new C20164z(this);
        }
    }
}
