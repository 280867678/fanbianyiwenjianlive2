package p446h.p447i0.p451f;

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
import p421f.p424c0.C7113i;
import p421f.p424c0.C7122p;
import p421f.p425s.C7171m;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.AbstractC7318e;
import p446h.AbstractC7522j;
import p446h.AbstractC7538s;
import p446h.C7291a;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7327g;
import p446h.C7332g0;
import p446h.C7524l;
import p446h.C7545u;
import p446h.C7553w;
import p446h.EnumC7298b0;
import p446h.p447i0.C7340b;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p452g.AbstractC7399d;
import p446h.p447i0.p452g.C7403g;
import p446h.p447i0.p453h.C7412b;
import p446h.p447i0.p454i.C7420a;
import p446h.p447i0.p454i.C7429f;
import p446h.p447i0.p454i.C7448g;
import p446h.p447i0.p454i.C7454i;
import p446h.p447i0.p454i.C7466m;
import p446h.p447i0.p454i.C7468n;
import p446h.p447i0.p454i.EnumC7421b;
import p446h.p447i0.p456k.C7489h;
import p446h.p447i0.p459m.AbstractC7518c;
import p446h.p447i0.p459m.C7520d;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.C7597p;

/* renamed from: h.i0.f.f */
/* loaded from: classes2.dex */
public final class C7381f extends C7429f.AbstractC7433d implements AbstractC7522j {

    /* renamed from: c */
    public static final C7382a f29729c = new C7382a(null);

    /* renamed from: d */
    private Socket f29730d;

    /* renamed from: e */
    private Socket f29731e;

    /* renamed from: f */
    private C7545u f29732f;

    /* renamed from: g */
    private EnumC7298b0 f29733g;

    /* renamed from: h */
    private C7429f f29734h;

    /* renamed from: i */
    private AbstractC7588h f29735i;

    /* renamed from: j */
    private AbstractC7587g f29736j;

    /* renamed from: k */
    private boolean f29737k;

    /* renamed from: l */
    private boolean f29738l;

    /* renamed from: m */
    private int f29739m;

    /* renamed from: n */
    private int f29740n;

    /* renamed from: o */
    private int f29741o;

    /* renamed from: p */
    private int f29742p = 1;

    /* renamed from: q */
    private final List<Reference<C7377e>> f29743q = new ArrayList();

    /* renamed from: r */
    private long f29744r = Long.MAX_VALUE;

    /* renamed from: s */
    private final C7386h f29745s;

    /* renamed from: t */
    private final C7332g0 f29746t;

    /* renamed from: h.i0.f.f$a */
    /* loaded from: classes2.dex */
    public static final class C7382a {
        private C7382a() {
        }

        public /* synthetic */ C7382a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: h.i0.f.f$b */
    /* loaded from: classes2.dex */
    public static final class C7383b extends AbstractC7263m implements AbstractC7225a<List<? extends Certificate>> {

        /* renamed from: b */
        final /* synthetic */ C7327g f29747b;

        /* renamed from: c */
        final /* synthetic */ C7545u f29748c;

        /* renamed from: d */
        final /* synthetic */ C7291a f29749d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7383b(C7327g c7327g, C7545u c7545u, C7291a c7291a) {
            super(0);
            this.f29747b = c7327g;
            this.f29748c = c7545u;
            this.f29749d = c7291a;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: d */
        public final List<Certificate> mo803b() {
            AbstractC7518c m1569d = this.f29747b.m1569d();
            C7261l.m1865c(m1569d);
            return m1569d.mo872a(this.f29748c.m810d(), this.f29749d.m1781l().m770i());
        }
    }

    /* renamed from: h.i0.f.f$c */
    /* loaded from: classes2.dex */
    public static final class C7384c extends AbstractC7263m implements AbstractC7225a<List<? extends X509Certificate>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7384c() {
            super(0);
            C7381f.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: d */
        public final List<X509Certificate> mo803b() {
            int m1971p;
            C7545u c7545u = C7381f.this.f29732f;
            C7261l.m1865c(c7545u);
            List<Certificate> m810d = c7545u.m810d();
            m1971p = C7171m.m1971p(m810d, 10);
            ArrayList arrayList = new ArrayList(m1971p);
            for (Certificate certificate : m810d) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C7381f(C7386h c7386h, C7332g0 c7332g0) {
        C7261l.m1863e(c7386h, "connectionPool");
        C7261l.m1863e(c7332g0, "route");
        this.f29745s = c7386h;
        this.f29746t = c7332g0;
    }

    /* renamed from: A */
    private final boolean m1304A(List<C7332g0> list) {
        boolean z;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (C7332g0 c7332g0 : list) {
                if (c7332g0.m1558b().type() == Proxy.Type.DIRECT && this.f29746t.m1558b().type() == Proxy.Type.DIRECT && C7261l.m1867a(this.f29746t.m1556d(), c7332g0.m1556d())) {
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

    /* renamed from: E */
    private final void m1300E(int i) {
        Socket socket = this.f29731e;
        C7261l.m1865c(socket);
        AbstractC7588h abstractC7588h = this.f29735i;
        C7261l.m1865c(abstractC7588h);
        AbstractC7587g abstractC7587g = this.f29736j;
        C7261l.m1865c(abstractC7587g);
        socket.setSoTimeout(0);
        C7429f m1099a = new C7429f.C7431b(true, C7366e.f29662a).m1087m(socket, this.f29746t.m1559a().m1781l().m770i(), abstractC7588h, abstractC7587g).m1089k(this).m1088l(i).m1099a();
        this.f29734h = m1099a;
        this.f29742p = C7429f.f29870b.m1086a().m966d();
        C7429f.m1107r0(m1099a, false, null, 3, null);
    }

    /* renamed from: F */
    private final boolean m1299F(C7553w c7553w) {
        C7545u c7545u;
        if (C7340b.f29560h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7553w m1781l = this.f29746t.m1559a().m1781l();
        if (c7553w.m765n() != m1781l.m765n()) {
            return false;
        }
        if (C7261l.m1867a(c7553w.m770i(), m1781l.m770i())) {
            return true;
        }
        if (this.f29738l || (c7545u = this.f29732f) == null) {
            return false;
        }
        C7261l.m1865c(c7545u);
        return m1295e(c7553w, c7545u);
    }

    /* renamed from: e */
    private final boolean m1295e(C7553w c7553w, C7545u c7545u) {
        List<Certificate> m810d = c7545u.m810d();
        if (!m810d.isEmpty()) {
            C7520d c7520d = C7520d.f30116a;
            String m770i = c7553w.m770i();
            Certificate certificate = m810d.get(0);
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (c7520d.m868c(m770i, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private final void m1292h(int i, int i2, AbstractC7318e abstractC7318e, AbstractC7538s abstractC7538s) {
        Socket socket;
        int i3;
        Proxy m1558b = this.f29746t.m1558b();
        C7291a m1559a = this.f29746t.m1559a();
        Proxy.Type type = m1558b.type();
        if (type != null && ((i3 = C7385g.f29751a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = m1559a.m1783j().createSocket();
            C7261l.m1865c(socket);
        } else {
            socket = new Socket(m1558b);
        }
        this.f29730d = socket;
        abstractC7538s.connectStart(abstractC7318e, this.f29746t.m1556d(), m1558b);
        socket.setSoTimeout(i2);
        try {
            C7489h.f30081c.m908g().mo925f(socket, this.f29746t.m1556d(), i);
            try {
                this.f29735i = C7597p.m568d(C7597p.m560l(socket));
                this.f29736j = C7597p.m569c(C7597p.m564h(socket));
            } catch (NullPointerException e) {
                if (C7261l.m1867a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f29746t.m1556d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: i */
    private final void m1291i(C7372b c7372b) {
        String m2152h;
        C7291a m1559a = this.f29746t.m1559a();
        SSLSocketFactory m1782k = m1559a.m1782k();
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            C7261l.m1865c(m1782k);
            Socket createSocket = m1782k.createSocket(this.f29730d, m1559a.m1781l().m770i(), m1559a.m1781l().m765n(), true);
            if (createSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                C7524l m1373a = c7372b.m1373a(sSLSocket2);
                if (m1373a.m855h()) {
                    C7489h.f30081c.m908g().mo926e(sSLSocket2, m1559a.m1781l().m770i(), m1559a.m1787f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                C7545u.C7546a c7546a = C7545u.f30166a;
                C7261l.m1864d(session, "sslSocketSession");
                C7545u m808a = c7546a.m808a(session);
                HostnameVerifier m1788e = m1559a.m1788e();
                C7261l.m1865c(m1788e);
                if (m1788e.verify(m1559a.m1781l().m770i(), session)) {
                    C7327g m1792a = m1559a.m1792a();
                    C7261l.m1865c(m1792a);
                    this.f29732f = new C7545u(m808a.m809e(), m808a.m813a(), m808a.m811c(), new C7383b(m1792a, m808a, m1559a));
                    m1792a.m1571b(m1559a.m1781l().m770i(), new C7384c());
                    if (m1373a.m855h()) {
                        str = C7489h.f30081c.m908g().mo923h(sSLSocket2);
                    }
                    this.f29731e = sSLSocket2;
                    this.f29735i = C7597p.m568d(C7597p.m560l(sSLSocket2));
                    this.f29736j = C7597p.m569c(C7597p.m564h(sSLSocket2));
                    this.f29733g = str != null ? EnumC7298b0.Companion.m1702a(str) : EnumC7298b0.HTTP_1_1;
                    C7489h.f30081c.m908g().mo929b(sSLSocket2);
                    return;
                }
                List<Certificate> m810d = m808a.m810d();
                if (!(!m810d.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + m1559a.m1781l().m770i() + " not verified (no certificates)");
                }
                Certificate certificate = m810d.get(0);
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb = new StringBuilder();
                sb.append("\n              |Hostname ");
                sb.append(m1559a.m1781l().m770i());
                sb.append(" not verified:\n              |    certificate: ");
                sb.append(C7327g.f29415b.m1566a(x509Certificate));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                C7261l.m1864d(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(C7520d.f30116a.m870a(x509Certificate));
                sb.append("\n              ");
                m2152h = C7113i.m2152h(sb.toString(), null, 1, null);
                throw new SSLPeerUnverifiedException(m2152h);
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C7489h.f30081c.m908g().mo929b(sSLSocket);
                }
                if (sSLSocket != null) {
                    C7340b.m1505k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: j */
    private final void m1290j(int i, int i2, int i3, AbstractC7318e abstractC7318e, AbstractC7538s abstractC7538s) {
        C7308c0 m1288l = m1288l();
        C7553w m1663k = m1288l.m1663k();
        for (int i4 = 0; i4 < 21; i4++) {
            m1292h(i, i2, abstractC7318e, abstractC7538s);
            m1288l = m1289k(i2, i3, m1288l, m1663k);
            if (m1288l == null) {
                return;
            }
            Socket socket = this.f29730d;
            if (socket != null) {
                C7340b.m1505k(socket);
            }
            this.f29730d = null;
            this.f29736j = null;
            this.f29735i = null;
            abstractC7538s.connectEnd(abstractC7318e, this.f29746t.m1556d(), this.f29746t.m1558b(), null);
        }
    }

    /* renamed from: k */
    private final C7308c0 m1289k(int i, int i2, C7308c0 c7308c0, C7553w c7553w) {
        boolean m2145m;
        String str = "CONNECT " + C7340b.m1525M(c7553w, true) + " HTTP/1.1";
        while (true) {
            AbstractC7588h abstractC7588h = this.f29735i;
            C7261l.m1865c(abstractC7588h);
            AbstractC7587g abstractC7587g = this.f29736j;
            C7261l.m1865c(abstractC7587g);
            C7412b c7412b = new C7412b(null, this, abstractC7588h, abstractC7587g);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            abstractC7588h.mo522f().mo581g(i, timeUnit);
            abstractC7587g.mo485f().mo581g(i2, timeUnit);
            c7412b.m1210A(c7308c0.m1668f(), str);
            c7412b.mo1080a();
            C7320e0.C7321a mo1077d = c7412b.mo1077d(false);
            C7261l.m1865c(mo1077d);
            C7320e0 m1599c = mo1077d.m1583s(c7308c0).m1599c();
            c7412b.m1192z(m1599c);
            int m1620C = m1599c.m1620C();
            if (m1620C == 200) {
                if (abstractC7588h.mo523e().mo520h() && abstractC7587g.mo523e().mo520h()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            } else if (m1620C != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + m1599c.m1620C());
            } else {
                C7308c0 mo1489a = this.f29746t.m1559a().m1785h().mo1489a(this.f29746t, m1599c);
                if (mo1489a == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                m2145m = C7122p.m2145m("close", C7320e0.m1615H(m1599c, "Connection", null, 2, null), true);
                if (m2145m) {
                    return mo1489a;
                }
                c7308c0 = mo1489a;
            }
        }
    }

    /* renamed from: l */
    private final C7308c0 m1288l() {
        C7308c0 m1662a = new C7308c0.C7309a().m1653j(this.f29746t.m1559a().m1781l()).m1658e("CONNECT", null).m1660c("Host", C7340b.m1525M(this.f29746t.m1559a().m1781l(), true)).m1660c("Proxy-Connection", "Keep-Alive").m1660c("User-Agent", "okhttp/4.9.1").m1662a();
        C7308c0 mo1489a = this.f29746t.m1559a().m1785h().mo1489a(this.f29746t, new C7320e0.C7321a().m1583s(m1662a).m1586p(EnumC7298b0.HTTP_1_1).m1595g(407).m1589m("Preemptive Authenticate").m1600b(C7340b.f29555c).m1582t(-1L).m1585q(-1L).m1592j("Proxy-Authenticate", "OkHttp-Preemptive").m1599c());
        return mo1489a != null ? mo1489a : m1662a;
    }

    /* renamed from: m */
    private final void m1287m(C7372b c7372b, int i, AbstractC7318e abstractC7318e, AbstractC7538s abstractC7538s) {
        if (this.f29746t.m1559a().m1782k() != null) {
            abstractC7538s.secureConnectStart(abstractC7318e);
            m1291i(c7372b);
            abstractC7538s.secureConnectEnd(abstractC7318e, this.f29732f);
            if (this.f29733g != EnumC7298b0.HTTP_2) {
                return;
            }
            m1300E(i);
            return;
        }
        List<EnumC7298b0> m1787f = this.f29746t.m1559a().m1787f();
        EnumC7298b0 enumC7298b0 = EnumC7298b0.H2_PRIOR_KNOWLEDGE;
        if (!m1787f.contains(enumC7298b0)) {
            this.f29731e = this.f29730d;
            this.f29733g = EnumC7298b0.HTTP_1_1;
            return;
        }
        this.f29731e = this.f29730d;
        this.f29733g = enumC7298b0;
        m1300E(i);
    }

    /* renamed from: B */
    public final void m1303B(long j) {
        this.f29744r = j;
    }

    /* renamed from: C */
    public final void m1302C(boolean z) {
        this.f29737k = z;
    }

    /* renamed from: D */
    public Socket m1301D() {
        Socket socket = this.f29731e;
        C7261l.m1865c(socket);
        return socket;
    }

    /* renamed from: G */
    public final synchronized void m1298G(C7377e c7377e, IOException iOException) {
        int i;
        C7261l.m1863e(c7377e, "call");
        if (iOException instanceof C7468n) {
            if (((C7468n) iOException).f30046a == EnumC7421b.REFUSED_STREAM) {
                int i2 = this.f29741o + 1;
                this.f29741o = i2;
                if (i2 > 1) {
                    this.f29737k = true;
                    i = this.f29739m;
                    this.f29739m = i + 1;
                }
            } else if (((C7468n) iOException).f30046a != EnumC7421b.CANCEL || !c7377e.mo1338T()) {
                this.f29737k = true;
                i = this.f29739m;
                this.f29739m = i + 1;
            }
        } else if (!m1278v() || (iOException instanceof C7420a)) {
            this.f29737k = true;
            if (this.f29740n == 0) {
                if (iOException != null) {
                    m1293g(c7377e.m1326j(), this.f29746t, iOException);
                }
                i = this.f29739m;
                this.f29739m = i + 1;
            }
        }
    }

    @Override // p446h.p447i0.p454i.C7429f.AbstractC7433d
    /* renamed from: a */
    public synchronized void mo1085a(C7429f c7429f, C7466m c7466m) {
        C7261l.m1863e(c7429f, "connection");
        C7261l.m1863e(c7466m, "settings");
        this.f29742p = c7466m.m966d();
    }

    @Override // p446h.p447i0.p454i.C7429f.AbstractC7433d
    /* renamed from: b */
    public void mo1084b(C7454i c7454i) {
        C7261l.m1863e(c7454i, "stream");
        c7454i.m1027d(EnumC7421b.REFUSED_STREAM, null);
    }

    /* renamed from: d */
    public final void m1296d() {
        Socket socket = this.f29730d;
        if (socket != null) {
            C7340b.m1505k(socket);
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
    public final void m1294f(int i, int i2, int i3, int i4, boolean z, AbstractC7318e abstractC7318e, AbstractC7538s abstractC7538s) {
        Socket socket;
        Socket socket2;
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(abstractC7538s, "eventListener");
        if (this.f29733g == null) {
            List<C7524l> m1791b = this.f29746t.m1559a().m1791b();
            C7372b c7372b = new C7372b(m1791b);
            if (this.f29746t.m1559a().m1782k() == null) {
                if (!m1791b.contains(C7524l.f30123f)) {
                    throw new C7390j(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
                String m770i = this.f29746t.m1559a().m1781l().m770i();
                if (!C7489h.f30081c.m908g().mo921j(m770i)) {
                    throw new C7390j(new UnknownServiceException("CLEARTEXT communication to " + m770i + " not permitted by network security policy"));
                }
            } else if (this.f29746t.m1559a().m1787f().contains(EnumC7298b0.H2_PRIOR_KNOWLEDGE)) {
                throw new C7390j(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            C7390j c7390j = null;
            do {
                try {
                    try {
                        if (this.f29746t.m1557c()) {
                            m1290j(i, i2, i3, abstractC7318e, abstractC7538s);
                            if (this.f29730d == null) {
                                if (!this.f29746t.m1557c() && this.f29730d == null) {
                                    throw new C7390j(new ProtocolException("Too many tunnel connections attempted: 21"));
                                }
                                this.f29744r = System.nanoTime();
                                return;
                            }
                        } else {
                            try {
                                m1292h(i, i2, abstractC7318e, abstractC7538s);
                            } catch (IOException e) {
                                e = e;
                                socket = this.f29731e;
                                if (socket != null) {
                                }
                                socket2 = this.f29730d;
                                if (socket2 != null) {
                                }
                                this.f29731e = null;
                                this.f29730d = null;
                                this.f29735i = null;
                                this.f29736j = null;
                                this.f29732f = null;
                                this.f29733g = null;
                                this.f29734h = null;
                                this.f29742p = 1;
                                abstractC7538s.connectFailed(abstractC7318e, this.f29746t.m1556d(), this.f29746t.m1558b(), null, e);
                                if (c7390j != null) {
                                }
                                if (!z || c7372b.m1372b(e)) {
                                }
                                do {
                                    if (this.f29746t.m1557c()) {
                                    }
                                    m1287m(c7372b, i4, abstractC7318e, abstractC7538s);
                                    abstractC7538s.connectEnd(abstractC7318e, this.f29746t.m1556d(), this.f29746t.m1558b(), this.f29733g);
                                    if (!this.f29746t.m1557c()) {
                                    }
                                    this.f29744r = System.nanoTime();
                                    return;
                                } while (c7372b.m1372b(e));
                                throw c7390j;
                            }
                        }
                        m1287m(c7372b, i4, abstractC7318e, abstractC7538s);
                        abstractC7538s.connectEnd(abstractC7318e, this.f29746t.m1556d(), this.f29746t.m1558b(), this.f29733g);
                        if (!this.f29746t.m1557c()) {
                        }
                        this.f29744r = System.nanoTime();
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        socket = this.f29731e;
                        if (socket != null) {
                            C7340b.m1505k(socket);
                        }
                        socket2 = this.f29730d;
                        if (socket2 != null) {
                            C7340b.m1505k(socket2);
                        }
                        this.f29731e = null;
                        this.f29730d = null;
                        this.f29735i = null;
                        this.f29736j = null;
                        this.f29732f = null;
                        this.f29733g = null;
                        this.f29734h = null;
                        this.f29742p = 1;
                        abstractC7538s.connectFailed(abstractC7318e, this.f29746t.m1556d(), this.f29746t.m1558b(), null, e);
                        if (c7390j != null) {
                            c7390j = new C7390j(e);
                        } else {
                            c7390j.m1263a(e);
                        }
                        if (!z || c7372b.m1372b(e)) {
                            throw c7390j;
                        }
                        do {
                            if (this.f29746t.m1557c()) {
                            }
                            m1287m(c7372b, i4, abstractC7318e, abstractC7538s);
                            abstractC7538s.connectEnd(abstractC7318e, this.f29746t.m1556d(), this.f29746t.m1558b(), this.f29733g);
                            if (!this.f29746t.m1557c()) {
                            }
                            this.f29744r = System.nanoTime();
                            return;
                        } while (c7372b.m1372b(e));
                        throw c7390j;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } while (c7372b.m1372b(e));
            throw c7390j;
        }
        throw new IllegalStateException("already connected".toString());
    }

    /* renamed from: g */
    public final void m1293g(C7292a0 c7292a0, C7332g0 c7332g0, IOException iOException) {
        C7261l.m1863e(c7292a0, "client");
        C7261l.m1863e(c7332g0, "failedRoute");
        C7261l.m1863e(iOException, "failure");
        if (c7332g0.m1558b().type() != Proxy.Type.DIRECT) {
            C7291a m1559a = c7332g0.m1559a();
            m1559a.m1784i().connectFailed(m1559a.m1781l().m760s(), c7332g0.m1558b().address(), iOException);
        }
        c7292a0.m1752t().m1265b(c7332g0);
    }

    /* renamed from: n */
    public final List<Reference<C7377e>> m1286n() {
        return this.f29743q;
    }

    /* renamed from: o */
    public final long m1285o() {
        return this.f29744r;
    }

    /* renamed from: p */
    public final boolean m1284p() {
        return this.f29737k;
    }

    /* renamed from: q */
    public final int m1283q() {
        return this.f29739m;
    }

    /* renamed from: r */
    public C7545u m1282r() {
        return this.f29732f;
    }

    /* renamed from: s */
    public final synchronized void m1281s() {
        this.f29740n++;
    }

    /* renamed from: t */
    public final boolean m1280t(C7291a c7291a, List<C7332g0> list) {
        C7261l.m1863e(c7291a, "address");
        if (C7340b.f29560h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        } else if (this.f29743q.size() >= this.f29742p || this.f29737k || !this.f29746t.m1559a().m1789d(c7291a)) {
            return false;
        } else {
            if (C7261l.m1867a(c7291a.m1781l().m770i(), m1274z().m1559a().m1781l().m770i())) {
                return true;
            }
            if (this.f29734h == null || list == null || !m1304A(list) || c7291a.m1788e() != C7520d.f30116a || !m1299F(c7291a.m1781l())) {
                return false;
            }
            try {
                C7327g m1792a = c7291a.m1792a();
                C7261l.m1865c(m1792a);
                String m770i = c7291a.m1781l().m770i();
                C7545u m1282r = m1282r();
                C7261l.m1865c(m1282r);
                m1792a.m1572a(m770i, m1282r.m810d());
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
        sb.append(this.f29746t.m1559a().m1781l().m770i());
        sb.append(':');
        sb.append(this.f29746t.m1559a().m1781l().m765n());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.f29746t.m1558b());
        sb.append(" hostAddress=");
        sb.append(this.f29746t.m1556d());
        sb.append(" cipherSuite=");
        C7545u c7545u = this.f29732f;
        if (c7545u == null || (obj = c7545u.m813a()) == null) {
            obj = Constants.CP_NONE;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f29733g);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public final boolean m1279u(boolean z) {
        long j;
        if (C7340b.f29560h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        long nanoTime = System.nanoTime();
        Socket socket = this.f29730d;
        C7261l.m1865c(socket);
        Socket socket2 = this.f29731e;
        C7261l.m1865c(socket2);
        AbstractC7588h abstractC7588h = this.f29735i;
        C7261l.m1865c(abstractC7588h);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C7429f c7429f = this.f29734h;
        if (c7429f != null) {
            return c7429f.m1122d0(nanoTime);
        }
        synchronized (this) {
            j = nanoTime - this.f29744r;
        }
        if (j >= 10000000000L && z) {
            return C7340b.m1534D(socket2, abstractC7588h);
        }
        return true;
    }

    /* renamed from: v */
    public final boolean m1278v() {
        return this.f29734h != null;
    }

    /* renamed from: w */
    public final AbstractC7399d m1277w(C7292a0 c7292a0, C7403g c7403g) {
        C7261l.m1863e(c7292a0, "client");
        C7261l.m1863e(c7403g, "chain");
        Socket socket = this.f29731e;
        C7261l.m1865c(socket);
        AbstractC7588h abstractC7588h = this.f29735i;
        C7261l.m1865c(abstractC7588h);
        AbstractC7587g abstractC7587g = this.f29736j;
        C7261l.m1865c(abstractC7587g);
        C7429f c7429f = this.f29734h;
        if (c7429f != null) {
            return new C7448g(c7292a0, this, c7403g, c7429f);
        }
        socket.setSoTimeout(c7403g.m1223k());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        abstractC7588h.mo522f().mo581g(c7403g.m1226h(), timeUnit);
        abstractC7587g.mo485f().mo581g(c7403g.m1224j(), timeUnit);
        return new C7412b(c7292a0, this, abstractC7588h, abstractC7587g);
    }

    /* renamed from: x */
    public final synchronized void m1276x() {
        this.f29738l = true;
    }

    /* renamed from: y */
    public final synchronized void m1275y() {
        this.f29737k = true;
    }

    /* renamed from: z */
    public C7332g0 m1274z() {
        return this.f29746t;
    }
}
