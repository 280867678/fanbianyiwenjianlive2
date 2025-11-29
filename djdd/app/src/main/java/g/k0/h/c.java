package g.k0.h;

import com.ali.auth.third.core.rpc.protocol.RpcException;
import g.a0;
import g.c0;
import g.d0;
import g.e0;
import g.g0;
import g.j;
import g.k;
import g.k0.k.b;
import g.k0.k.g;
import g.k0.k.i;
import g.k0.m.f;
import g.k0.p.a;
import g.l;
import g.r;
import g.t;
import g.v;
import g.w;
import g.z;
import h.d;
import h.e;
import h.p;
import h.y;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* compiled from: RealConnection.java */
/* loaded from: classes.dex */
public final class c extends g.h implements j {
    private static final String o = "throw with null exception";
    private static final int p = 21;

    /* renamed from: a  reason: collision with root package name */
    private final k f11968a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f11969b;

    /* renamed from: c  reason: collision with root package name */
    private Socket f11970c;

    /* renamed from: d  reason: collision with root package name */
    private Socket f11971d;

    /* renamed from: e  reason: collision with root package name */
    private t f11972e;

    /* renamed from: f  reason: collision with root package name */
    private a0 f11973f;

    /* renamed from: g  reason: collision with root package name */
    private g f11974g;

    /* renamed from: h  reason: collision with root package name */
    private e f11975h;

    /* renamed from: i  reason: collision with root package name */
    private d f11976i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f11977j;

    /* renamed from: k  reason: collision with root package name */
    public int f11978k;
    public int l = 1;
    public final List<Reference<g>> m = new ArrayList();
    public long n = Long.MAX_VALUE;

    /* compiled from: RealConnection.java */
    /* loaded from: classes.dex */
    class a extends a.g {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ g f11979d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, e eVar, d dVar, g gVar) {
            super(z, eVar, dVar);
            this.f11979d = gVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            g gVar = this.f11979d;
            gVar.a(true, gVar.b(), -1L, null);
        }
    }

    public c(k kVar, g0 g0Var) {
        this.f11968a = kVar;
        this.f11969b = g0Var;
    }

    public static c a(k kVar, g0 g0Var, Socket socket, long j2) {
        c cVar = new c(kVar, g0Var);
        cVar.f11971d = socket;
        cVar.n = j2;
        return cVar;
    }

    private c0 g() throws IOException {
        c0 a2 = new c0.a().a(this.f11969b.a().k()).a("CONNECT", (d0) null).b("Host", g.k0.c.a(this.f11969b.a().k(), true)).b("Proxy-Connection", "Keep-Alive").b("User-Agent", g.k0.d.a()).a();
        c0 a3 = this.f11969b.a().g().a(this.f11969b, new e0.a().a(a2).a(a0.HTTP_1_1).a(RpcException.ErrorCode.SESSION_INVALID).a("Preemptive Authenticate").a(g.k0.c.EMPTY_RESPONSE).b(-1L).a(-1L).b("Proxy-Authenticate", "OkHttp-Preemptive").a());
        return a3 != null ? a3 : a2;
    }

    @Override // g.j
    public g0 b() {
        return this.f11969b;
    }

    @Override // g.j
    public t c() {
        return this.f11972e;
    }

    @Override // g.j
    public Socket d() {
        return this.f11971d;
    }

    public void e() {
        g.k0.c.a(this.f11970c);
    }

    public boolean f() {
        return this.f11974g != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f11969b.a().k().h());
        sb.append(":");
        sb.append(this.f11969b.a().k().n());
        sb.append(", proxy=");
        sb.append(this.f11969b.b());
        sb.append(" hostAddress=");
        sb.append(this.f11969b.d());
        sb.append(" cipherSuite=");
        t tVar = this.f11972e;
        sb.append(tVar != null ? tVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.f11973f);
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[Catch: IOException -> 0x00f9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f9, blocks: (B:17:0x0088, B:19:0x0090), top: B:60:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0143 A[EDGE_INSN: B:70:0x0143->B:55:0x0143 ?: BREAK  ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r17, int r18, int r19, int r20, boolean r21, g.e r22, g.r r23) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.k0.h.c.a(int, int, int, int, boolean, g.e, g.r):void");
    }

    private void a(int i2, int i3, int i4, g.e eVar, r rVar) throws IOException {
        c0 g2 = g();
        v h2 = g2.h();
        for (int i5 = 0; i5 < 21; i5++) {
            a(i2, i3, eVar, rVar);
            g2 = a(i3, i4, g2, h2);
            if (g2 != null) {
                g.k0.c.a(this.f11970c);
                this.f11970c = null;
                this.f11976i = null;
                this.f11975h = null;
                rVar.a(eVar, this.f11969b.d(), this.f11969b.b(), null);
            } else {
                return;
            }
        }
    }

    private void a(int i2, int i3, g.e eVar, r rVar) throws IOException {
        Socket socket;
        Proxy b2 = this.f11969b.b();
        g.a a2 = this.f11969b.a();
        if (b2.type() == Proxy.Type.DIRECT || b2.type() == Proxy.Type.HTTP) {
            socket = a2.i().createSocket();
        } else {
            socket = new Socket(b2);
        }
        this.f11970c = socket;
        rVar.a(eVar, this.f11969b.d(), b2);
        this.f11970c.setSoTimeout(i3);
        try {
            f.d().a(this.f11970c, this.f11969b.d(), i2);
            try {
                this.f11975h = p.a(p.b(this.f11970c));
                this.f11976i = p.a(p.a(this.f11970c));
            } catch (NullPointerException e2) {
                if (o.equals(e2.getMessage())) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e3) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f11969b.d());
            connectException.initCause(e3);
            throw connectException;
        }
    }

    private void a(b bVar, int i2, g.e eVar, r rVar) throws IOException {
        if (this.f11969b.a().j() != null) {
            rVar.g(eVar);
            a(bVar);
            rVar.a(eVar, this.f11972e);
            if (this.f11973f == a0.HTTP_2) {
                a(i2);
            }
        } else if (this.f11969b.a().e().contains(a0.H2_PRIOR_KNOWLEDGE)) {
            this.f11971d = this.f11970c;
            this.f11973f = a0.H2_PRIOR_KNOWLEDGE;
            a(i2);
        } else {
            this.f11971d = this.f11970c;
            this.f11973f = a0.HTTP_1_1;
        }
    }

    private void a(int i2) throws IOException {
        this.f11971d.setSoTimeout(0);
        this.f11974g = new g.C0335g(true).a(this.f11971d, this.f11969b.a().k().h(), this.f11975h, this.f11976i).a(this).a(i2).a();
        this.f11974g.E();
    }

    private void a(b bVar) throws IOException {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e2;
        a0 a0Var;
        g.a a2 = this.f11969b.a();
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) a2.j().createSocket(this.f11970c, a2.k().h(), a2.k().n(), true);
            } catch (AssertionError e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
        try {
            l a3 = bVar.a(sSLSocket);
            if (a3.c()) {
                f.d().a(sSLSocket, a2.k().h(), a2.e());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            t a4 = t.a(session);
            if (!a2.d().verify(a2.k().h(), session)) {
                List<Certificate> d2 = a4.d();
                if (!d2.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) d2.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + a2.k().h() + " not verified:\n    certificate: " + g.g.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + g.k0.o.e.a(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + a2.k().h() + " not verified (no certificates)");
            }
            a2.a().a(a2.k().h(), a4.d());
            if (a3.c()) {
                str = f.d().b(sSLSocket);
            }
            this.f11971d = sSLSocket;
            this.f11975h = p.a(p.b(this.f11971d));
            this.f11976i = p.a(p.a(this.f11971d));
            this.f11972e = a4;
            if (str != null) {
                a0Var = a0.a(str);
            } else {
                a0Var = a0.HTTP_1_1;
            }
            this.f11973f = a0Var;
            if (sSLSocket != null) {
                f.d().a(sSLSocket);
            }
        } catch (AssertionError e4) {
            e2 = e4;
            if (g.k0.c.a(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                f.d().a(sSLSocket);
            }
            g.k0.c.a((Socket) sSLSocket);
            throw th;
        }
    }

    private c0 a(int i2, int i3, c0 c0Var, v vVar) throws IOException {
        String str = "CONNECT " + g.k0.c.a(vVar, true) + " HTTP/1.1";
        while (true) {
            g.k0.j.a aVar = new g.k0.j.a(null, null, this.f11975h, this.f11976i);
            this.f11975h.U().b(i2, TimeUnit.MILLISECONDS);
            this.f11976i.U().b(i3, TimeUnit.MILLISECONDS);
            aVar.a(c0Var.c(), str);
            aVar.a();
            e0 a2 = aVar.a(false).a(c0Var).a();
            long a3 = g.k0.i.e.a(a2);
            if (a3 == -1) {
                a3 = 0;
            }
            y b2 = aVar.b(a3);
            g.k0.c.b(b2, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            b2.close();
            int D = a2.D();
            if (D != 200) {
                if (D == 407) {
                    c0 a4 = this.f11969b.a().g().a(this.f11969b, a2);
                    if (a4 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(a2.e("Connection"))) {
                        return a4;
                    } else {
                        c0Var = a4;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a2.D());
                }
            } else if (this.f11975h.a().f() && this.f11976i.a().f()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    public boolean a(g.a aVar, @Nullable g0 g0Var) {
        if (this.m.size() >= this.l || this.f11977j || !g.k0.a.instance.a(this.f11969b.a(), aVar)) {
            return false;
        }
        if (aVar.k().h().equals(b().a().k().h())) {
            return true;
        }
        if (this.f11974g == null || g0Var == null || g0Var.b().type() != Proxy.Type.DIRECT || this.f11969b.b().type() != Proxy.Type.DIRECT || !this.f11969b.d().equals(g0Var.d()) || g0Var.a().d() != g.k0.o.e.INSTANCE || !a(aVar.k())) {
            return false;
        }
        try {
            aVar.a().a(aVar.k().h(), c().d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean a(v vVar) {
        if (vVar.n() != this.f11969b.a().k().n()) {
            return false;
        }
        if (!vVar.h().equals(this.f11969b.a().k().h())) {
            return this.f11972e != null && g.k0.o.e.INSTANCE.a(vVar.h(), (X509Certificate) this.f11972e.d().get(0));
        }
        return true;
    }

    public g.k0.i.c a(z zVar, w.a aVar, g gVar) throws SocketException {
        g gVar2 = this.f11974g;
        if (gVar2 != null) {
            return new g.k0.k.f(zVar, aVar, gVar, gVar2);
        }
        this.f11971d.setSoTimeout(aVar.a());
        this.f11975h.U().b(aVar.a(), TimeUnit.MILLISECONDS);
        this.f11976i.U().b(aVar.b(), TimeUnit.MILLISECONDS);
        return new g.k0.j.a(zVar, gVar, this.f11975h, this.f11976i);
    }

    public a.g a(g gVar) {
        return new a(true, this.f11975h, this.f11976i, gVar);
    }

    public boolean a(boolean z) {
        if (this.f11971d.isClosed() || this.f11971d.isInputShutdown() || this.f11971d.isOutputShutdown()) {
            return false;
        }
        g gVar = this.f11974g;
        if (gVar != null) {
            return !gVar.B();
        }
        if (z) {
            try {
                int soTimeout = this.f11971d.getSoTimeout();
                try {
                    this.f11971d.setSoTimeout(1);
                    return !this.f11975h.f();
                } finally {
                    this.f11971d.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // g.k0.k.g.h
    public void a(i iVar) throws IOException {
        iVar.a(b.REFUSED_STREAM);
    }

    @Override // g.k0.k.g.h
    public void a(g gVar) {
        synchronized (this.f11968a) {
            this.l = gVar.C();
        }
    }

    @Override // g.j
    public a0 a() {
        return this.f11973f;
    }
}
