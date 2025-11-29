package p448h.p449i0.p453f;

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
import p423f.p426c0.C7086i;
import p423f.p426c0.C7095p;
import p423f.p427s.C7144m;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7291e;
import p448h.AbstractC7495j;
import p448h.AbstractC7511s;
import p448h.C7264a;
import p448h.C7265a0;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7300g;
import p448h.C7305g0;
import p448h.C7497l;
import p448h.C7518u;
import p448h.C7526w;
import p448h.EnumC7271b0;
import p448h.p449i0.C7313b;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p454g.AbstractC7372d;
import p448h.p449i0.p454g.C7376g;
import p448h.p449i0.p455h.C7385b;
import p448h.p449i0.p456i.C7393a;
import p448h.p449i0.p456i.C7402f;
import p448h.p449i0.p456i.C7421g;
import p448h.p449i0.p456i.C7427i;
import p448h.p449i0.p456i.C7439m;
import p448h.p449i0.p456i.C7441n;
import p448h.p449i0.p456i.EnumC7394b;
import p448h.p449i0.p458k.C7462h;
import p448h.p449i0.p461m.AbstractC7491c;
import p448h.p449i0.p461m.C7493d;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.C7570p;

/* renamed from: h.i0.f.f */
/* loaded from: classes2.dex */
public final class C7354f extends C7402f.AbstractC7406d implements AbstractC7495j {

    /* renamed from: c */
    public static final C7355a f26880c = new C7355a(null);

    /* renamed from: d */
    private Socket f26881d;

    /* renamed from: e */
    private Socket f26882e;

    /* renamed from: f */
    private C7518u f26883f;

    /* renamed from: g */
    private EnumC7271b0 f26884g;

    /* renamed from: h */
    private C7402f f26885h;

    /* renamed from: i */
    private AbstractC7561h f26886i;

    /* renamed from: j */
    private AbstractC7560g f26887j;

    /* renamed from: k */
    private boolean f26888k;

    /* renamed from: l */
    private boolean f26889l;

    /* renamed from: m */
    private int f26890m;

    /* renamed from: n */
    private int f26891n;

    /* renamed from: o */
    private int f26892o;

    /* renamed from: p */
    private int f26893p = 1;

    /* renamed from: q */
    private final List<Reference<C7350e>> f26894q = new ArrayList();

    /* renamed from: r */
    private long f26895r = Long.MAX_VALUE;

    /* renamed from: s */
    private final C7359h f26896s;

    /* renamed from: t */
    private final C7305g0 f26897t;

    /* renamed from: h.i0.f.f$a */
    /* loaded from: classes2.dex */
    public static final class C7355a {
        private C7355a() {
        }

        public /* synthetic */ C7355a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: h.i0.f.f$b */
    /* loaded from: classes2.dex */
    public static final class C7356b extends AbstractC7236m implements AbstractC7198a<List<? extends Certificate>> {

        /* renamed from: b */
        final /* synthetic */ C7300g f26898b;

        /* renamed from: c */
        final /* synthetic */ C7518u f26899c;

        /* renamed from: d */
        final /* synthetic */ C7264a f26900d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7356b(C7300g c7300g, C7518u c7518u, C7264a c7264a) {
            super(0);
            this.f26898b = c7300g;
            this.f26899c = c7518u;
            this.f26900d = c7264a;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: d */
        public final List<Certificate> mo21221b() {
            AbstractC7491c mo25295d = this.f26898b.mo25295d();
            C7234l.m30615c(mo25295d);
            return mo25295d.mo25774a(this.f26899c.mo25854d(), this.f26900d.mo25075l().mo25893i());
        }
    }

    /* renamed from: h.i0.f.f$c */
    /* loaded from: classes2.dex */
    public static final class C7357c extends AbstractC7236m implements AbstractC7198a<List<? extends X509Certificate>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7357c() {
            super(0);
            C7354f.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: d */
        public final List<X509Certificate> mo21221b() {
            int m30495p;
            C7518u c7518u = C7354f.this.f26883f;
            C7234l.m30615c(c7518u);
            List<Certificate> mo25854d = c7518u.mo25854d();
            m30495p = C7144m.m30495p(mo25854d, 10);
            ArrayList arrayList = new ArrayList(m30495p);
            for (Certificate certificate : mo25854d) {
                Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C7354f(C7359h c7359h, C7305g0 c7305g0) {
        C7234l.m30617e(c7359h, "connectionPool");
        C7234l.m30617e(c7305g0, "route");
        this.f26896s = c7359h;
        this.f26897t = c7305g0;
    }

    /* renamed from: A */
    private final boolean m31224A(List<C7305g0> list) {
        boolean z;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (C7305g0 c7305g0 : list) {
                if (c7305g0.mo25311b().type() == Proxy.Type.DIRECT && this.f26897t.mo25311b().type() == Proxy.Type.DIRECT && C7234l.m30613a(this.f26897t.mo25313d(), c7305g0.mo25313d())) {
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
    private final void m31225E(int i) {
        Socket socket = this.f26882e;
        C7234l.m30615c(socket);
        AbstractC7561h abstractC7561h = this.f26886i;
        C7234l.m30615c(abstractC7561h);
        AbstractC7560g abstractC7560g = this.f26887j;
        C7234l.m30615c(abstractC7560g);
        socket.setSoTimeout(0);
        C7402f mo25607a = new C7402f.C7404b(true, C7339e.f26813a).mo25619m(socket, this.f26897t.mo25310a().mo25075l().mo25893i(), abstractC7561h, abstractC7560g).mo25617k(this).mo25618l(i).mo25607a();
        this.f26885h = mo25607a;
        this.f26893p = C7402f.f27021b.mo25620a().mo25713d();
        C7402f.m31430r0(mo25607a, false, null, 3, null);
    }

    /* renamed from: F */
    private final boolean m31226F(C7526w c7526w) {
        C7518u c7518u;
        if (C7313b.f26711h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        C7526w mo25075l = this.f26897t.mo25310a().mo25075l();
        if (c7526w.mo25898n() != mo25075l.mo25898n()) {
            return false;
        }
        if (C7234l.m30613a(c7526w.mo25893i(), mo25075l.mo25893i())) {
            return true;
        }
        if (this.f26889l || (c7518u = this.f26883f) == null) {
            return false;
        }
        C7234l.m30615c(c7518u);
        return m31228e(c7526w, c7518u);
    }

    /* renamed from: e */
    private final boolean m31228e(C7526w c7526w, C7518u c7518u) {
        List<Certificate> mo25854d = c7518u.mo25854d();
        if (!mo25854d.isEmpty()) {
            C7493d c7493d = C7493d.f27267a;
            String mo25893i = c7526w.mo25893i();
            Certificate certificate = mo25854d.get(0);
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (c7493d.mo25801c(mo25893i, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    private final void m31229h(int i, int i2, AbstractC7291e abstractC7291e, AbstractC7511s abstractC7511s) {
        Socket socket;
        int i3;
        Proxy mo25311b = this.f26897t.mo25311b();
        C7264a mo25310a = this.f26897t.mo25310a();
        Proxy.Type type = mo25311b.type();
        if (type != null && ((i3 = C7358g.f26902a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = mo25310a.mo25073j().createSocket();
            C7234l.m30615c(socket);
        } else {
            socket = new Socket(mo25311b);
        }
        this.f26881d = socket;
        abstractC7511s.connectStart(abstractC7291e, this.f26897t.mo25313d(), mo25311b);
        socket.setSoTimeout(i2);
        try {
            C7462h.f27232c.mo25766g().mo25735f(socket, this.f26897t.mo25313d(), i);
            try {
                this.f26886i = C7570p.m32194d(C7570p.m32202l(socket));
                this.f26887j = C7570p.m32193c(C7570p.m32198h(socket));
            } catch (NullPointerException e) {
                if (C7234l.m30613a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f26897t.mo25313d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: i */
    private final void m31230i(C7345b c7345b) {
        String m30306h;
        C7264a mo25310a = this.f26897t.mo25310a();
        SSLSocketFactory mo25074k = mo25310a.mo25074k();
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            C7234l.m30615c(mo25074k);
            Socket createSocket = mo25074k.createSocket(this.f26881d, mo25310a.mo25075l().mo25893i(), mo25310a.mo25075l().mo25898n(), true);
            if (createSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) createSocket;
            try {
                C7497l mo25417a = c7345b.mo25417a(sSLSocket2);
                if (mo25417a.mo25809h()) {
                    C7462h.f27232c.mo25766g().mo25729e(sSLSocket2, mo25310a.mo25075l().mo25893i(), mo25310a.mo25068f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                C7518u.C7519a c7519a = C7518u.f27317a;
                C7234l.m30616d(session, "sslSocketSession");
                C7518u mo25859a = c7519a.mo25859a(session);
                HostnameVerifier mo25066e = mo25310a.mo25066e();
                C7234l.m30615c(mo25066e);
                if (mo25066e.verify(mo25310a.mo25075l().mo25893i(), session)) {
                    C7300g mo25062a = mo25310a.mo25062a();
                    C7234l.m30615c(mo25062a);
                    this.f26883f = new C7518u(mo25859a.mo25855e(), mo25859a.mo25852a(), mo25859a.mo25853c(), new C7356b(mo25062a, mo25859a, mo25310a));
                    mo25062a.mo25293b(mo25310a.mo25075l().mo25893i(), new C7357c());
                    if (mo25417a.mo25809h()) {
                        str = C7462h.f27232c.mo25766g().mo25730h(sSLSocket2);
                    }
                    this.f26882e = sSLSocket2;
                    this.f26886i = C7570p.m32194d(C7570p.m32202l(sSLSocket2));
                    this.f26887j = C7570p.m32193c(C7570p.m32198h(sSLSocket2));
                    this.f26884g = str != null ? EnumC7271b0.Companion.mo25155a(str) : EnumC7271b0.HTTP_1_1;
                    C7462h.f27232c.mo25766g().mo25752b(sSLSocket2);
                    return;
                }
                List<Certificate> mo25854d = mo25859a.mo25854d();
                if (!(!mo25854d.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + mo25310a.mo25075l().mo25893i() + " not verified (no certificates)");
                }
                Certificate certificate = mo25854d.get(0);
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb = new StringBuilder();
                sb.append("\n              |Hostname ");
                sb.append(mo25310a.mo25075l().mo25893i());
                sb.append(" not verified:\n              |    certificate: ");
                sb.append(C7300g.f26566b.mo25300a(x509Certificate));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                C7234l.m30616d(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(C7493d.f27267a.mo25800a(x509Certificate));
                sb.append("\n              ");
                m30306h = C7086i.m30306h(sb.toString(), null, 1, null);
                throw new SSLPeerUnverifiedException(m30306h);
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C7462h.f27232c.mo25766g().mo25752b(sSLSocket);
                }
                if (sSLSocket != null) {
                    C7313b.m31009k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: j */
    private final void m31231j(int i, int i2, int i3, AbstractC7291e abstractC7291e, AbstractC7511s abstractC7511s) {
        C7281c0 m31233l = m31233l();
        C7526w mo25193k = m31233l.mo25193k();
        for (int i4 = 0; i4 < 21; i4++) {
            m31229h(i, i2, abstractC7291e, abstractC7511s);
            m31233l = m31232k(i2, i3, m31233l, mo25193k);
            if (m31233l == null) {
                return;
            }
            Socket socket = this.f26881d;
            if (socket != null) {
                C7313b.m31009k(socket);
            }
            this.f26881d = null;
            this.f26887j = null;
            this.f26886i = null;
            abstractC7511s.connectEnd(abstractC7291e, this.f26897t.mo25313d(), this.f26897t.mo25311b(), null);
        }
    }

    /* renamed from: k */
    private final C7281c0 m31232k(int i, int i2, C7281c0 c7281c0, C7526w c7526w) {
        boolean m30315m;
        String str = "CONNECT " + C7313b.m30989M(c7526w, true) + " HTTP/1.1";
        while (true) {
            AbstractC7561h abstractC7561h = this.f26886i;
            C7234l.m30615c(abstractC7561h);
            AbstractC7560g abstractC7560g = this.f26887j;
            C7234l.m30615c(abstractC7560g);
            C7385b c7385b = new C7385b(null, this, abstractC7561h, abstractC7560g);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            abstractC7561h.mo25334f().mo25956g(i, timeUnit);
            abstractC7560g.mo25551f().mo25956g(i2, timeUnit);
            c7385b.mo25546A(c7281c0.mo25188f(), str);
            c7385b.mo25516a();
            C7293e0.C7294a mo25520d = c7385b.mo25520d(false);
            C7234l.m30615c(mo25520d);
            C7293e0 mo25260c = mo25520d.mo25274s(c7281c0).mo25260c();
            c7385b.mo25547z(mo25260c);
            int mo25238C = mo25260c.mo25238C();
            if (mo25238C == 200) {
                if (abstractC7561h.mo25998e().mo26004h() && abstractC7560g.mo25998e().mo26004h()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            } else if (mo25238C != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + mo25260c.mo25238C());
            } else {
                C7281c0 mo25153a = this.f26897t.mo25310a().mo25070h().mo25153a(this.f26897t, mo25260c);
                if (mo25153a == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                m30315m = C7095p.m30315m("close", C7293e0.m30890H(mo25260c, "Connection", null, 2, null), true);
                if (m30315m) {
                    return mo25153a;
                }
                c7281c0 = mo25153a;
            }
        }
    }

    /* renamed from: l */
    private final C7281c0 m31233l() {
        C7281c0 mo25195a = new C7281c0.C7282a().mo25204j(this.f26897t.mo25310a().mo25075l()).mo25199e("CONNECT", null).mo25197c("Host", C7313b.m30989M(this.f26897t.mo25310a().mo25075l(), true)).mo25197c("Proxy-Connection", "Keep-Alive").mo25197c("User-Agent", "okhttp/4.9.1").mo25195a();
        C7281c0 mo25153a = this.f26897t.mo25310a().mo25070h().mo25153a(this.f26897t, new C7293e0.C7294a().mo25274s(mo25195a).mo25271p(EnumC7271b0.HTTP_1_1).mo25262g(407).mo25268m("Preemptive Authenticate").mo25259b(C7313b.f26706c).mo25275t(-1L).mo25272q(-1L).mo25265j("Proxy-Authenticate", "OkHttp-Preemptive").mo25260c());
        return mo25153a != null ? mo25153a : mo25195a;
    }

    /* renamed from: m */
    private final void m31234m(C7345b c7345b, int i, AbstractC7291e abstractC7291e, AbstractC7511s abstractC7511s) {
        if (this.f26897t.mo25310a().mo25074k() != null) {
            abstractC7511s.secureConnectStart(abstractC7291e);
            m31230i(c7345b);
            abstractC7511s.secureConnectEnd(abstractC7291e, this.f26883f);
            if (this.f26884g != EnumC7271b0.HTTP_2) {
                return;
            }
            m31225E(i);
            return;
        }
        List<EnumC7271b0> mo25068f = this.f26897t.mo25310a().mo25068f();
        EnumC7271b0 enumC7271b0 = EnumC7271b0.H2_PRIOR_KNOWLEDGE;
        if (!mo25068f.contains(enumC7271b0)) {
            this.f26882e = this.f26881d;
            this.f26884g = EnumC7271b0.HTTP_1_1;
            return;
        }
        this.f26882e = this.f26881d;
        this.f26884g = enumC7271b0;
        m31225E(i);
    }

    /* renamed from: B */
    public final void mo25472B(long j) {
        this.f26895r = j;
    }

    /* renamed from: C */
    public final void mo25473C(boolean z) {
        this.f26888k = z;
    }

    /* renamed from: D */
    public Socket mo25474D() {
        Socket socket = this.f26882e;
        C7234l.m30615c(socket);
        return socket;
    }

    /* renamed from: G */
    public final synchronized void mo25475G(C7350e c7350e, IOException iOException) {
        int i;
        C7234l.m30617e(c7350e, "call");
        if (iOException instanceof C7441n) {
            if (((C7441n) iOException).f27197a == EnumC7394b.REFUSED_STREAM) {
                int i2 = this.f26892o + 1;
                this.f26892o = i2;
                if (i2 > 1) {
                    this.f26888k = true;
                    i = this.f26890m;
                    this.f26890m = i + 1;
                }
            } else if (((C7441n) iOException).f27197a != EnumC7394b.CANCEL || !c7350e.mo25233T()) {
                this.f26888k = true;
                i = this.f26890m;
                this.f26890m = i + 1;
            }
        } else if (!mo25490v() || (iOException instanceof C7393a)) {
            this.f26888k = true;
            if (this.f26891n == 0) {
                if (iOException != null) {
                    mo25480g(c7350e.mo25449j(), this.f26897t, iOException);
                }
                i = this.f26890m;
                this.f26890m = i + 1;
            }
        }
    }

    @Override // p448h.p449i0.p456i.C7402f.AbstractC7406d
    /* renamed from: a */
    public synchronized void mo25476a(C7402f c7402f, C7439m c7439m) {
        C7234l.m30617e(c7402f, "connection");
        C7234l.m30617e(c7439m, "settings");
        this.f26893p = c7439m.mo25713d();
    }

    @Override // p448h.p449i0.p456i.C7402f.AbstractC7406d
    /* renamed from: b */
    public void mo25477b(C7427i c7427i) {
        C7234l.m30617e(c7427i, "stream");
        c7427i.mo25654d(EnumC7394b.REFUSED_STREAM, null);
    }

    /* renamed from: d */
    public final void mo25478d() {
        Socket socket = this.f26881d;
        if (socket != null) {
            C7313b.m31009k(socket);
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
    public final void mo25479f(int i, int i2, int i3, int i4, boolean z, AbstractC7291e abstractC7291e, AbstractC7511s abstractC7511s) {
        Socket socket;
        Socket socket2;
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(abstractC7511s, "eventListener");
        if (this.f26884g == null) {
            List<C7497l> mo25063b = this.f26897t.mo25310a().mo25063b();
            C7345b c7345b = new C7345b(mo25063b);
            if (this.f26897t.mo25310a().mo25074k() == null) {
                if (!mo25063b.contains(C7497l.f27274f)) {
                    throw new C7363j(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
                String mo25893i = this.f26897t.mo25310a().mo25075l().mo25893i();
                if (!C7462h.f27232c.mo25766g().mo25731j(mo25893i)) {
                    throw new C7363j(new UnknownServiceException("CLEARTEXT communication to " + mo25893i + " not permitted by network security policy"));
                }
            } else if (this.f26897t.mo25310a().mo25068f().contains(EnumC7271b0.H2_PRIOR_KNOWLEDGE)) {
                throw new C7363j(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
            }
            C7363j c7363j = null;
            do {
                try {
                    try {
                        if (this.f26897t.mo25312c()) {
                            m31231j(i, i2, i3, abstractC7291e, abstractC7511s);
                            if (this.f26881d == null) {
                                if (!this.f26897t.mo25312c() && this.f26881d == null) {
                                    throw new C7363j(new ProtocolException("Too many tunnel connections attempted: 21"));
                                }
                                this.f26895r = System.nanoTime();
                                return;
                            }
                        } else {
                            try {
                                m31229h(i, i2, abstractC7291e, abstractC7511s);
                            } catch (IOException e) {
                                e = e;
                                socket = this.f26882e;
                                if (socket != null) {
                                }
                                socket2 = this.f26881d;
                                if (socket2 != null) {
                                }
                                this.f26882e = null;
                                this.f26881d = null;
                                this.f26886i = null;
                                this.f26887j = null;
                                this.f26883f = null;
                                this.f26884g = null;
                                this.f26885h = null;
                                this.f26893p = 1;
                                abstractC7511s.connectFailed(abstractC7291e, this.f26897t.mo25313d(), this.f26897t.mo25311b(), null, e);
                                if (c7363j != null) {
                                }
                                if (!z || c7345b.mo25418b(e)) {
                                }
                                do {
                                    if (this.f26897t.mo25312c()) {
                                    }
                                    m31234m(c7345b, i4, abstractC7291e, abstractC7511s);
                                    abstractC7511s.connectEnd(abstractC7291e, this.f26897t.mo25313d(), this.f26897t.mo25311b(), this.f26884g);
                                    if (!this.f26897t.mo25312c()) {
                                    }
                                    this.f26895r = System.nanoTime();
                                    return;
                                } while (c7345b.mo25418b(e));
                                throw c7363j;
                            }
                        }
                        m31234m(c7345b, i4, abstractC7291e, abstractC7511s);
                        abstractC7511s.connectEnd(abstractC7291e, this.f26897t.mo25313d(), this.f26897t.mo25311b(), this.f26884g);
                        if (!this.f26897t.mo25312c()) {
                        }
                        this.f26895r = System.nanoTime();
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        socket = this.f26882e;
                        if (socket != null) {
                            C7313b.m31009k(socket);
                        }
                        socket2 = this.f26881d;
                        if (socket2 != null) {
                            C7313b.m31009k(socket2);
                        }
                        this.f26882e = null;
                        this.f26881d = null;
                        this.f26886i = null;
                        this.f26887j = null;
                        this.f26883f = null;
                        this.f26884g = null;
                        this.f26885h = null;
                        this.f26893p = 1;
                        abstractC7511s.connectFailed(abstractC7291e, this.f26897t.mo25313d(), this.f26897t.mo25311b(), null, e);
                        if (c7363j != null) {
                            c7363j = new C7363j(e);
                        } else {
                            c7363j.mo25504a(e);
                        }
                        if (!z || c7345b.mo25418b(e)) {
                            throw c7363j;
                        }
                        do {
                            if (this.f26897t.mo25312c()) {
                            }
                            m31234m(c7345b, i4, abstractC7291e, abstractC7511s);
                            abstractC7511s.connectEnd(abstractC7291e, this.f26897t.mo25313d(), this.f26897t.mo25311b(), this.f26884g);
                            if (!this.f26897t.mo25312c()) {
                            }
                            this.f26895r = System.nanoTime();
                            return;
                        } while (c7345b.mo25418b(e));
                        throw c7363j;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } while (c7345b.mo25418b(e));
            throw c7363j;
        }
        throw new IllegalStateException("already connected".toString());
    }

    /* renamed from: g */
    public final void mo25480g(C7265a0 c7265a0, C7305g0 c7305g0, IOException iOException) {
        C7234l.m30617e(c7265a0, "client");
        C7234l.m30617e(c7305g0, "failedRoute");
        C7234l.m30617e(iOException, "failure");
        if (c7305g0.mo25311b().type() != Proxy.Type.DIRECT) {
            C7264a mo25310a = c7305g0.mo25310a();
            mo25310a.mo25072i().connectFailed(mo25310a.mo25075l().mo25903s(), c7305g0.mo25311b().address(), iOException);
        }
        c7265a0.mo25103t().mo25502b(c7305g0);
    }

    /* renamed from: n */
    public final List<Reference<C7350e>> mo25481n() {
        return this.f26894q;
    }

    /* renamed from: o */
    public final long mo25482o() {
        return this.f26895r;
    }

    /* renamed from: p */
    public final boolean mo25483p() {
        return this.f26888k;
    }

    /* renamed from: q */
    public final int mo25484q() {
        return this.f26890m;
    }

    /* renamed from: r */
    public C7518u mo25485r() {
        return this.f26883f;
    }

    /* renamed from: s */
    public final synchronized void mo25486s() {
        this.f26891n++;
    }

    /* renamed from: t */
    public final boolean mo25487t(C7264a c7264a, List<C7305g0> list) {
        C7234l.m30617e(c7264a, "address");
        if (C7313b.f26711h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        } else if (this.f26894q.size() >= this.f26893p || this.f26888k || !this.f26897t.mo25310a().mo25065d(c7264a)) {
            return false;
        } else {
            if (C7234l.m30613a(c7264a.mo25075l().mo25893i(), mo25494z().mo25310a().mo25075l().mo25893i())) {
                return true;
            }
            if (this.f26885h == null || list == null || !m31224A(list) || c7264a.mo25066e() != C7493d.f27267a || !m31226F(c7264a.mo25075l())) {
                return false;
            }
            try {
                C7300g mo25062a = c7264a.mo25062a();
                C7234l.m30615c(mo25062a);
                String mo25893i = c7264a.mo25075l().mo25893i();
                C7518u mo25485r = mo25485r();
                C7234l.m30615c(mo25485r);
                mo25062a.mo25292a(mo25893i, mo25485r.mo25854d());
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
        sb.append(this.f26897t.mo25310a().mo25075l().mo25893i());
        sb.append(':');
        sb.append(this.f26897t.mo25310a().mo25075l().mo25898n());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.f26897t.mo25311b());
        sb.append(" hostAddress=");
        sb.append(this.f26897t.mo25313d());
        sb.append(" cipherSuite=");
        C7518u c7518u = this.f26883f;
        if (c7518u == null || (obj = c7518u.mo25852a()) == null) {
            obj = Constants.CP_NONE;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.f26884g);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: u */
    public final boolean mo25489u(boolean z) {
        long j;
        if (C7313b.f26711h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        long nanoTime = System.nanoTime();
        Socket socket = this.f26881d;
        C7234l.m30615c(socket);
        Socket socket2 = this.f26882e;
        C7234l.m30615c(socket2);
        AbstractC7561h abstractC7561h = this.f26886i;
        C7234l.m30615c(abstractC7561h);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C7402f c7402f = this.f26885h;
        if (c7402f != null) {
            return c7402f.mo25586d0(nanoTime);
        }
        synchronized (this) {
            j = nanoTime - this.f26895r;
        }
        if (j >= 10000000000L && z) {
            return C7313b.m30980D(socket2, abstractC7561h);
        }
        return true;
    }

    /* renamed from: v */
    public final boolean mo25490v() {
        return this.f26885h != null;
    }

    /* renamed from: w */
    public final AbstractC7372d mo25491w(C7265a0 c7265a0, C7376g c7376g) {
        C7234l.m30617e(c7265a0, "client");
        C7234l.m30617e(c7376g, "chain");
        Socket socket = this.f26882e;
        C7234l.m30615c(socket);
        AbstractC7561h abstractC7561h = this.f26886i;
        C7234l.m30615c(abstractC7561h);
        AbstractC7560g abstractC7560g = this.f26887j;
        C7234l.m30615c(abstractC7560g);
        C7402f c7402f = this.f26885h;
        if (c7402f != null) {
            return new C7421g(c7265a0, this, c7376g, c7402f);
        }
        socket.setSoTimeout(c7376g.mo25539k());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        abstractC7561h.mo25334f().mo25956g(c7376g.mo25536h(), timeUnit);
        abstractC7560g.mo25551f().mo25956g(c7376g.mo25538j(), timeUnit);
        return new C7385b(c7265a0, this, abstractC7561h, abstractC7560g);
    }

    /* renamed from: x */
    public final synchronized void mo25492x() {
        this.f26889l = true;
    }

    /* renamed from: y */
    public final synchronized void mo25493y() {
        this.f26888k = true;
    }

    /* renamed from: z */
    public C7305g0 mo25494z() {
        return this.f26897t;
    }
}
