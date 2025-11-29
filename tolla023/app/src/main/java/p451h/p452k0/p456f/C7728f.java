package p451h.p452k0.p456f;

import com.efs.sdk.base.Constants;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p426f.p429c0.C7455i;
import p426f.p429c0.C7464p;
import p426f.p430s.C7513m;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7661e;
import p451h.AbstractC7683j;
import p451h.AbstractC7902s;
import p451h.C7634a;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7670g;
import p451h.C7675g0;
import p451h.C7888l;
import p451h.C7909u;
import p451h.C7917w;
import p451h.EnumC7641b0;
import p451h.p452k0.C7687b;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p457g.AbstractC7747d;
import p451h.p452k0.p457g.C7751g;
import p451h.p452k0.p458h.C7760b;
import p451h.p452k0.p459i.C7768a;
import p451h.p452k0.p459i.C7777f;
import p451h.p452k0.p459i.C7796g;
import p451h.p452k0.p459i.C7802i;
import p451h.p452k0.p459i.C7814m;
import p451h.p452k0.p459i.C7816n;
import p451h.p452k0.p459i.EnumC7769b;
import p451h.p452k0.p461k.C7837h;
import p451h.p452k0.p464m.AbstractC7866c;
import p451h.p452k0.p464m.C7868d;
import p451h.p452k0.p465n.C7873d;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7964q;

/* renamed from: h.k0.f.f */
/* loaded from: classes2.dex */
public final class C7728f extends C7777f.AbstractC7781d implements AbstractC7683j {

    /* renamed from: c */
    public static final C7729a f30489c = new C7729a(null);

    /* renamed from: d */
    private Socket f30490d;

    /* renamed from: e */
    private Socket f30491e;

    /* renamed from: f */
    private C7909u f30492f;

    /* renamed from: g */
    private EnumC7641b0 f30493g;

    /* renamed from: h */
    private C7777f f30494h;

    /* renamed from: i */
    private AbstractC7954h f30495i;

    /* renamed from: j */
    private AbstractC7953g f30496j;

    /* renamed from: k */
    private boolean f30497k;

    /* renamed from: l */
    private boolean f30498l;

    /* renamed from: m */
    private int f30499m;

    /* renamed from: n */
    private int f30500n;

    /* renamed from: o */
    private int f30501o;

    /* renamed from: p */
    private int f30502p = 1;

    /* renamed from: q */
    private final List<Reference<C7724e>> f30503q = new ArrayList();

    /* renamed from: r */
    private long f30504r = Long.MAX_VALUE;

    /* renamed from: s */
    private final C7734h f30505s;

    /* renamed from: t */
    private final C7675g0 f30506t;

    /* renamed from: h.k0.f.f$a */
    /* loaded from: classes2.dex */
    public static final class C7729a {
        private C7729a() {
        }

        public /* synthetic */ C7729a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: h.k0.f.f$b */
    /* loaded from: classes2.dex */
    public static final class C7730b extends AbstractC7605m implements AbstractC7567a<List<? extends Certificate>> {

        /* renamed from: b */
        final /* synthetic */ C7670g f30507b;

        /* renamed from: c */
        final /* synthetic */ C7909u f30508c;

        /* renamed from: d */
        final /* synthetic */ C7634a f30509d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7730b(C7670g c7670g, C7909u c7909u, C7634a c7634a) {
            super(0);
            this.f30507b = c7670g;
            this.f30508c = c7909u;
            this.f30509d = c7634a;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final List<Certificate> mo851b() {
            AbstractC7866c m1680d = this.f30507b.m1680d();
            C7603l.m1982c(m1680d);
            return m1680d.mo972a(this.f30508c.m858d(), this.f30509d.m1898l().m818i());
        }
    }

    /* renamed from: h.k0.f.f$c */
    /* loaded from: classes2.dex */
    public static final class C7731c extends AbstractC7605m implements AbstractC7567a<List<? extends X509Certificate>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7731c() {
            super(0);
            C7728f.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: d */
        public final List<X509Certificate> mo851b() {
            int m2090q;
            C7909u c7909u = C7728f.this.f30492f;
            C7603l.m1982c(c7909u);
            List<Certificate> m858d = c7909u.m858d();
            m2090q = C7513m.m2090q(m858d, 10);
            ArrayList arrayList = new ArrayList(m2090q);
            for (Certificate certificate : m858d) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    /* renamed from: h.k0.f.f$d */
    /* loaded from: classes2.dex */
    public static final class C7732d extends C7873d.AbstractC7877d {

        /* renamed from: d */
        final /* synthetic */ C7720c f30511d;

        /* renamed from: e */
        final /* synthetic */ AbstractC7954h f30512e;

        /* renamed from: f */
        final /* synthetic */ AbstractC7953g f30513f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7732d(C7720c c7720c, AbstractC7954h abstractC7954h, AbstractC7953g abstractC7953g, boolean z, AbstractC7954h abstractC7954h2, AbstractC7953g abstractC7953g2) {
            super(z, abstractC7954h2, abstractC7953g2);
            this.f30511d = c7720c;
            this.f30512e = abstractC7954h;
            this.f30513f = abstractC7953g;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f30511d.m1472a(-1L, true, true, null);
        }
    }

    public C7728f(C7734h c7734h, C7675g0 c7675g0) {
        C7603l.m1980e(c7734h, "connectionPool");
        C7603l.m1980e(c7675g0, "route");
        this.f30505s = c7734h;
        this.f30506t = c7675g0;
    }

    /* renamed from: B */
    private final boolean m1403B(List<C7675g0> list) {
        boolean z;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (C7675g0 c7675g0 : list) {
                if (c7675g0.m1669b().type() == Proxy.Type.DIRECT && this.f30506t.m1669b().type() == Proxy.Type.DIRECT && C7603l.m1984a(this.f30506t.m1667d(), c7675g0.m1667d())) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: F */
    private final void m1399F(int i) {
        Socket socket = this.f30491e;
        C7603l.m1982c(socket);
        AbstractC7954h abstractC7954h = this.f30495i;
        C7603l.m1982c(abstractC7954h);
        AbstractC7953g abstractC7953g = this.f30496j;
        C7603l.m1982c(abstractC7953g);
        socket.setSoTimeout(0);
        C7777f m1198a = new C7777f.C7779b(true, C7713e.f30422a).m1186m(socket, this.f30506t.m1670a().m1898l().m818i(), abstractC7954h, abstractC7953g).m1188k(this).m1187l(i).m1198a();
        this.f30494h = m1198a;
        this.f30502p = C7777f.f30633b.m1185a().m1066d();
        C7777f.m1205t0(m1198a, false, null, 3, null);
    }

    /* renamed from: G */
    private final boolean m1398G(C7917w c7917w) {
        C7909u c7909u;
        if (C7687b.f30320h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7917w m1898l = this.f30506t.m1670a().m1898l();
        if (c7917w.m813n() != m1898l.m813n()) {
            return false;
        }
        if (C7603l.m1984a(c7917w.m818i(), m1898l.m818i())) {
            return true;
        }
        if (this.f30498l || (c7909u = this.f30492f) == null) {
            return false;
        }
        C7603l.m1982c(c7909u);
        return m1394e(c7917w, c7909u);
    }

    /* renamed from: e */
    private final boolean m1394e(C7917w c7917w, C7909u c7909u) {
        List<Certificate> m858d = c7909u.m858d();
        if (!m858d.isEmpty()) {
            C7868d c7868d = C7868d.f30879a;
            String m818i = c7917w.m818i();
            Certificate certificate = m858d.get(0);
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (c7868d.m968c(m818i, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private final void m1391h(int i, int i2, AbstractC7661e abstractC7661e, AbstractC7902s abstractC7902s) {
        Socket socket;
        int i3;
        Proxy m1669b = this.f30506t.m1669b();
        C7634a m1670a = this.f30506t.m1670a();
        Proxy.Type type = m1669b.type();
        if (type != null && ((i3 = C7733g.f30514a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = m1670a.m1900j().createSocket();
            C7603l.m1982c(socket);
        } else {
            socket = new Socket(m1669b);
        }
        this.f30490d = socket;
        abstractC7902s.connectStart(abstractC7661e, this.f30506t.m1667d(), m1669b);
        socket.setSoTimeout(i2);
        try {
            C7837h.f30844c.m1008g().mo1025f(socket, this.f30506t.m1667d(), i);
            try {
                this.f30495i = C7964q.m603d(C7964q.m595l(socket));
                this.f30496j = C7964q.m604c(C7964q.m599h(socket));
            } catch (NullPointerException e) {
                if (C7603l.m1984a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f30506t.m1667d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: i */
    private final void m1390i(C7719b c7719b) {
        String m2279h;
        C7634a m1670a = this.f30506t.m1670a();
        SSLSocketFactory m1899k = m1670a.m1899k();
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            C7603l.m1982c(m1899k);
            Socket createSocket = m1899k.createSocket(this.f30490d, m1670a.m1898l().m818i(), m1670a.m1898l().m813n(), true);
            if (createSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                C7888l m1475a = c7719b.m1475a(sSLSocket2);
                if (m1475a.m903h()) {
                    C7837h.f30844c.m1008g().mo1026e(sSLSocket2, m1670a.m1898l().m818i(), m1670a.m1904f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                C7909u.C7910a c7910a = C7909u.f31028a;
                C7603l.m1981d(session, "sslSocketSession");
                C7909u m856a = c7910a.m856a(session);
                HostnameVerifier m1905e = m1670a.m1905e();
                C7603l.m1982c(m1905e);
                if (m1905e.verify(m1670a.m1898l().m818i(), session)) {
                    C7670g m1909a = m1670a.m1909a();
                    C7603l.m1982c(m1909a);
                    this.f30492f = new C7909u(m856a.m857e(), m856a.m861a(), m856a.m859c(), new C7730b(m1909a, m856a, m1670a));
                    m1909a.m1682b(m1670a.m1898l().m818i(), new C7731c());
                    if (m1475a.m903h()) {
                        str = C7837h.f30844c.m1008g().mo1023h(sSLSocket2);
                    }
                    this.f30491e = sSLSocket2;
                    this.f30495i = C7964q.m603d(C7964q.m595l(sSLSocket2));
                    this.f30496j = C7964q.m604c(C7964q.m599h(sSLSocket2));
                    this.f30493g = str != null ? EnumC7641b0.Companion.m1816a(str) : EnumC7641b0.HTTP_1_1;
                    C7837h.f30844c.m1008g().mo1029b(sSLSocket2);
                    return;
                }
                List<Certificate> m858d = m856a.m858d();
                if (!(!m858d.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + m1670a.m1898l().m818i() + " not verified (no certificates)");
                }
                Certificate certificate = m858d.get(0);
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb = new StringBuilder();
                sb.append("\n              |Hostname ");
                sb.append(m1670a.m1898l().m818i());
                sb.append(" not verified:\n              |    certificate: ");
                sb.append(C7670g.f30174b.m1677a(x509Certificate));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                C7603l.m1981d(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(C7868d.f30879a.m970a(x509Certificate));
                sb.append("\n              ");
                m2279h = C7455i.m2279h(sb.toString(), null, 1, null);
                throw new SSLPeerUnverifiedException(m2279h);
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C7837h.f30844c.m1008g().mo1029b(sSLSocket);
                }
                if (sSLSocket != null) {
                    C7687b.m1607k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: j */
    private final void m1389j(int i, int i2, int i3, AbstractC7661e abstractC7661e, AbstractC7902s abstractC7902s) {
        C7651c0 m1387l = m1387l();
        C7917w m1777k = m1387l.m1777k();
        for (int i4 = 0; i4 < 21; i4++) {
            m1391h(i, i2, abstractC7661e, abstractC7902s);
            m1387l = m1388k(i2, i3, m1387l, m1777k);
            if (m1387l == null) {
                return;
            }
            Socket socket = this.f30490d;
            if (socket != null) {
                C7687b.m1607k(socket);
            }
            this.f30490d = null;
            this.f30496j = null;
            this.f30495i = null;
            abstractC7902s.connectEnd(abstractC7661e, this.f30506t.m1667d(), this.f30506t.m1669b(), null);
        }
    }

    /* renamed from: k */
    private final C7651c0 m1388k(int i, int i2, C7651c0 c7651c0, C7917w c7917w) {
        boolean m2271m;
        String str = "CONNECT " + C7687b.m1627O(c7917w, true) + " HTTP/1.1";
        while (true) {
            AbstractC7954h abstractC7954h = this.f30495i;
            C7603l.m1982c(abstractC7954h);
            AbstractC7953g abstractC7953g = this.f30496j;
            C7603l.m1982c(abstractC7953g);
            C7760b c7760b = new C7760b(null, this, abstractC7954h, abstractC7953g);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            abstractC7954h.mo552f().mo617g(i, timeUnit);
            abstractC7953g.mo570f().mo617g(i2, timeUnit);
            c7760b.m1309A(c7651c0.m1782f(), str);
            c7760b.mo1180a();
            C7663e0.C7664a mo1177d = c7760b.mo1177d(false);
            C7603l.m1982c(mo1177d);
            C7663e0 m1710c = mo1177d.m1694s(c7651c0).m1710c();
            c7760b.m1291z(m1710c);
            int m1731E = m1710c.m1731E();
            if (m1731E == 200) {
                if (abstractC7954h.mo553e().mo550i() && abstractC7953g.mo553e().mo550i()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            } else if (m1731E != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + m1710c.m1731E());
            } else {
                C7651c0 mo1591a = this.f30506t.m1670a().m1902h().mo1591a(this.f30506t, m1710c);
                if (mo1591a == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                m2271m = C7464p.m2271m("close", C7663e0.m1726J(m1710c, "Connection", null, 2, null), true);
                if (m2271m) {
                    return mo1591a;
                }
                c7651c0 = mo1591a;
            }
        }
    }

    /* renamed from: l */
    private final C7651c0 m1387l() {
        C7651c0 m1776a = new C7651c0.C7652a().m1767j(this.f30506t.m1670a().m1898l()).m1772e("CONNECT", null).m1774c("Host", C7687b.m1627O(this.f30506t.m1670a().m1898l(), true)).m1774c("Proxy-Connection", "Keep-Alive").m1774c("User-Agent", "okhttp/4.9.1").m1776a();
        C7651c0 mo1591a = this.f30506t.m1670a().m1902h().mo1591a(this.f30506t, new C7663e0.C7664a().m1694s(m1776a).m1697p(EnumC7641b0.HTTP_1_1).m1706g(407).m1700m("Preemptive Authenticate").m1711b(C7687b.f30315c).m1693t(-1L).m1696q(-1L).m1703j("Proxy-Authenticate", "OkHttp-Preemptive").m1710c());
        return mo1591a != null ? mo1591a : m1776a;
    }

    /* renamed from: m */
    private final void m1386m(C7719b c7719b, int i, AbstractC7661e abstractC7661e, AbstractC7902s abstractC7902s) {
        if (this.f30506t.m1670a().m1899k() != null) {
            abstractC7902s.secureConnectStart(abstractC7661e);
            m1390i(c7719b);
            abstractC7902s.secureConnectEnd(abstractC7661e, this.f30492f);
            if (this.f30493g != EnumC7641b0.HTTP_2) {
                return;
            }
            m1399F(i);
            return;
        }
        List<EnumC7641b0> m1904f = this.f30506t.m1670a().m1904f();
        EnumC7641b0 enumC7641b0 = EnumC7641b0.H2_PRIOR_KNOWLEDGE;
        if (!m1904f.contains(enumC7641b0)) {
            this.f30491e = this.f30490d;
            this.f30493g = EnumC7641b0.HTTP_1_1;
            return;
        }
        this.f30491e = this.f30490d;
        this.f30493g = enumC7641b0;
        m1399F(i);
    }

    /* renamed from: A */
    public C7675g0 m1404A() {
        return this.f30506t;
    }

    /* renamed from: C */
    public final void m1402C(long j) {
        this.f30504r = j;
    }

    /* renamed from: D */
    public final void m1401D(boolean z) {
        this.f30497k = z;
    }

    /* renamed from: E */
    public Socket m1400E() {
        Socket socket = this.f30491e;
        C7603l.m1982c(socket);
        return socket;
    }

    /* renamed from: H */
    public final synchronized void m1397H(C7724e c7724e, IOException iOException) {
        int i;
        C7603l.m1980e(c7724e, "call");
        if (iOException instanceof C7816n) {
            if (((C7816n) iOException).f30809a == EnumC7769b.REFUSED_STREAM) {
                int i2 = this.f30501o + 1;
                this.f30501o = i2;
                if (i2 > 1) {
                    this.f30497k = true;
                    i = this.f30499m;
                    this.f30499m = i + 1;
                }
            } else if (((C7816n) iOException).f30809a != EnumC7769b.CANCEL || !c7724e.mo1438T()) {
                this.f30497k = true;
                i = this.f30499m;
                this.f30499m = i + 1;
            }
        } else if (!m1377v() || (iOException instanceof C7768a)) {
            this.f30497k = true;
            if (this.f30500n == 0) {
                if (iOException != null) {
                    m1392g(c7724e.m1426j(), this.f30506t, iOException);
                }
                i = this.f30499m;
                this.f30499m = i + 1;
            }
        }
    }

    @Override // p451h.p452k0.p459i.C7777f.AbstractC7781d
    /* renamed from: a */
    public synchronized void mo1184a(C7777f c7777f, C7814m c7814m) {
        C7603l.m1980e(c7777f, "connection");
        C7603l.m1980e(c7814m, "settings");
        this.f30502p = c7814m.m1066d();
    }

    @Override // p451h.p452k0.p459i.C7777f.AbstractC7781d
    /* renamed from: b */
    public void mo1183b(C7802i c7802i) {
        C7603l.m1980e(c7802i, "stream");
        c7802i.m1127d(EnumC7769b.REFUSED_STREAM, null);
    }

    /* renamed from: d */
    public final void m1395d() {
        Socket socket = this.f30490d;
        if (socket != null) {
            C7687b.m1607k(socket);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2 A[Catch: IOException -> 0x00fd, TRY_LEAVE, TryCatch #1 {IOException -> 0x00fd, blocks: (B:16:0x009a, B:18:0x00a2), top: B:15:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014c A[EDGE_INSN: B:49:0x014c->B:48:0x014c ?: BREAK  ] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1393f(int i, int i2, int i3, int i4, boolean z, AbstractC7661e abstractC7661e, AbstractC7902s abstractC7902s) {
        Socket socket;
        Socket socket2;
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(abstractC7902s, "eventListener");
        if (this.f30493g == null) {
            List<C7888l> m1908b = this.f30506t.m1670a().m1908b();
            C7719b c7719b = new C7719b(m1908b);
            if (this.f30506t.m1670a().m1899k() == null) {
                if (!m1908b.contains(C7888l.f30985f)) {
                    throw new C7738j(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
                String m818i = this.f30506t.m1670a().m1898l().m818i();
                if (!C7837h.f30844c.m1008g().mo1021j(m818i)) {
                    throw new C7738j(new UnknownServiceException("CLEARTEXT communication to " + m818i + " not permitted by network security policy"));
                }
            } else if (this.f30506t.m1670a().m1904f().contains(EnumC7641b0.H2_PRIOR_KNOWLEDGE)) {
                throw new C7738j(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            C7738j c7738j = null;
            do {
                try {
                    try {
                        if (this.f30506t.m1668c()) {
                            m1389j(i, i2, i3, abstractC7661e, abstractC7902s);
                            if (this.f30490d == null) {
                                if (!this.f30506t.m1668c() && this.f30490d == null) {
                                    throw new C7738j(new ProtocolException("Too many tunnel connections attempted: 21"));
                                }
                                this.f30504r = System.nanoTime();
                                return;
                            }
                        } else {
                            try {
                                m1391h(i, i2, abstractC7661e, abstractC7902s);
                            } catch (IOException e) {
                                e = e;
                                socket = this.f30491e;
                                if (socket != null) {
                                }
                                socket2 = this.f30490d;
                                if (socket2 != null) {
                                }
                                this.f30491e = null;
                                this.f30490d = null;
                                this.f30495i = null;
                                this.f30496j = null;
                                this.f30492f = null;
                                this.f30493g = null;
                                this.f30494h = null;
                                this.f30502p = 1;
                                abstractC7902s.connectFailed(abstractC7661e, this.f30506t.m1667d(), this.f30506t.m1669b(), null, e);
                                if (c7738j != null) {
                                }
                                if (!z || c7719b.m1474b(e)) {
                                }
                                do {
                                    if (this.f30506t.m1668c()) {
                                    }
                                    m1386m(c7719b, i4, abstractC7661e, abstractC7902s);
                                    abstractC7902s.connectEnd(abstractC7661e, this.f30506t.m1667d(), this.f30506t.m1669b(), this.f30493g);
                                    if (!this.f30506t.m1668c()) {
                                    }
                                    this.f30504r = System.nanoTime();
                                    return;
                                } while (c7719b.m1474b(e));
                                throw c7738j;
                            }
                        }
                        m1386m(c7719b, i4, abstractC7661e, abstractC7902s);
                        abstractC7902s.connectEnd(abstractC7661e, this.f30506t.m1667d(), this.f30506t.m1669b(), this.f30493g);
                        if (!this.f30506t.m1668c()) {
                        }
                        this.f30504r = System.nanoTime();
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        socket = this.f30491e;
                        if (socket != null) {
                            C7687b.m1607k(socket);
                        }
                        socket2 = this.f30490d;
                        if (socket2 != null) {
                            C7687b.m1607k(socket2);
                        }
                        this.f30491e = null;
                        this.f30490d = null;
                        this.f30495i = null;
                        this.f30496j = null;
                        this.f30492f = null;
                        this.f30493g = null;
                        this.f30494h = null;
                        this.f30502p = 1;
                        abstractC7902s.connectFailed(abstractC7661e, this.f30506t.m1667d(), this.f30506t.m1669b(), null, e);
                        if (c7738j != null) {
                            c7738j = new C7738j(e);
                        } else {
                            c7738j.m1362a(e);
                        }
                        if (!z || c7719b.m1474b(e)) {
                            throw c7738j;
                        }
                        do {
                            if (this.f30506t.m1668c()) {
                            }
                            m1386m(c7719b, i4, abstractC7661e, abstractC7902s);
                            abstractC7902s.connectEnd(abstractC7661e, this.f30506t.m1667d(), this.f30506t.m1669b(), this.f30493g);
                            if (!this.f30506t.m1668c()) {
                            }
                            this.f30504r = System.nanoTime();
                            return;
                        } while (c7719b.m1474b(e));
                        throw c7738j;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } while (c7719b.m1474b(e));
            throw c7738j;
        }
        throw new IllegalStateException("already connected".toString());
    }

    /* renamed from: g */
    public final void m1392g(C7635a0 c7635a0, C7675g0 c7675g0, IOException iOException) {
        C7603l.m1980e(c7635a0, "client");
        C7603l.m1980e(c7675g0, "failedRoute");
        C7603l.m1980e(iOException, "failure");
        if (c7675g0.m1669b().type() != Proxy.Type.DIRECT) {
            C7634a m1670a = c7675g0.m1670a();
            m1670a.m1901i().connectFailed(m1670a.m1898l().m808s(), c7675g0.m1669b().address(), iOException);
        }
        c7635a0.m1868t().m1364b(c7675g0);
    }

    /* renamed from: n */
    public final List<Reference<C7724e>> m1385n() {
        return this.f30503q;
    }

    /* renamed from: o */
    public final long m1384o() {
        return this.f30504r;
    }

    /* renamed from: p */
    public final boolean m1383p() {
        return this.f30497k;
    }

    /* renamed from: q */
    public final int m1382q() {
        return this.f30499m;
    }

    /* renamed from: r */
    public C7909u m1381r() {
        return this.f30492f;
    }

    /* renamed from: s */
    public final synchronized void m1380s() {
        this.f30500n++;
    }

    /* renamed from: t */
    public final boolean m1379t(C7634a c7634a, List<C7675g0> list) {
        C7603l.m1980e(c7634a, "address");
        if (C7687b.f30320h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        } else if (this.f30503q.size() >= this.f30502p || this.f30497k || !this.f30506t.m1670a().m1906d(c7634a)) {
            return false;
        } else {
            if (C7603l.m1984a(c7634a.m1898l().m818i(), m1404A().m1670a().m1898l().m818i())) {
                return true;
            }
            if (this.f30494h == null || list == null || !m1403B(list) || c7634a.m1905e() != C7868d.f30879a || !m1398G(c7634a.m1898l())) {
                return false;
            }
            try {
                C7670g m1909a = c7634a.m1909a();
                C7603l.m1982c(m1909a);
                String m818i = c7634a.m1898l().m818i();
                C7909u m1381r = m1381r();
                C7603l.m1982c(m1381r);
                m1909a.m1683a(m818i, m1381r.m858d());
                return true;
            } catch (SSLPeerUnverifiedException unused) {
                return false;
            }
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f30506t.m1670a().m1898l().m818i());
        sb.append(':');
        sb.append(this.f30506t.m1670a().m1898l().m813n());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.f30506t.m1669b());
        sb.append(" hostAddress=");
        sb.append(this.f30506t.m1667d());
        sb.append(" cipherSuite=");
        C7909u c7909u = this.f30492f;
        if (c7909u == null || (obj = c7909u.m861a()) == null) {
            obj = Constants.CP_NONE;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f30493g);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public final boolean m1378u(boolean z) {
        long j;
        if (C7687b.f30320h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        long nanoTime = System.nanoTime();
        Socket socket = this.f30490d;
        C7603l.m1982c(socket);
        Socket socket2 = this.f30491e;
        C7603l.m1982c(socket2);
        AbstractC7954h abstractC7954h = this.f30495i;
        C7603l.m1982c(abstractC7954h);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C7777f c7777f = this.f30494h;
        if (c7777f != null) {
            return c7777f.m1220f0(nanoTime);
        }
        synchronized (this) {
            j = nanoTime - this.f30504r;
        }
        if (j >= 10000000000L && z) {
            return C7687b.m1638D(socket2, abstractC7954h);
        }
        return true;
    }

    /* renamed from: v */
    public final boolean m1377v() {
        return this.f30494h != null;
    }

    /* renamed from: w */
    public final AbstractC7747d m1376w(C7635a0 c7635a0, C7751g c7751g) {
        C7603l.m1980e(c7635a0, "client");
        C7603l.m1980e(c7751g, "chain");
        Socket socket = this.f30491e;
        C7603l.m1982c(socket);
        AbstractC7954h abstractC7954h = this.f30495i;
        C7603l.m1982c(abstractC7954h);
        AbstractC7953g abstractC7953g = this.f30496j;
        C7603l.m1982c(abstractC7953g);
        C7777f c7777f = this.f30494h;
        if (c7777f != null) {
            return new C7796g(c7635a0, this, c7751g, c7777f);
        }
        socket.setSoTimeout(c7751g.m1322k());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        abstractC7954h.mo552f().mo617g(c7751g.m1325h(), timeUnit);
        abstractC7953g.mo570f().mo617g(c7751g.m1323j(), timeUnit);
        return new C7760b(c7635a0, this, abstractC7954h, abstractC7953g);
    }

    /* renamed from: x */
    public final C7873d.AbstractC7877d m1375x(C7720c c7720c) {
        C7603l.m1980e(c7720c, "exchange");
        Socket socket = this.f30491e;
        C7603l.m1982c(socket);
        AbstractC7954h abstractC7954h = this.f30495i;
        C7603l.m1982c(abstractC7954h);
        AbstractC7953g abstractC7953g = this.f30496j;
        C7603l.m1982c(abstractC7953g);
        socket.setSoTimeout(0);
        m1373z();
        return new C7732d(c7720c, abstractC7954h, abstractC7953g, true, abstractC7954h, abstractC7953g);
    }

    /* renamed from: y */
    public final synchronized void m1374y() {
        this.f30498l = true;
    }

    /* renamed from: z */
    public final synchronized void m1373z() {
        this.f30497k = true;
    }
}
