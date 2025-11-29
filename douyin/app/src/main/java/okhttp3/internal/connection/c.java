package okhttp3.internal.connection;

import com.lzy.okgo.model.HttpHeaders;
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
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g;
import okhttp3.i0.j.f;
import okhttp3.i0.m.a;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.e;
import okhttp3.j;
import okhttp3.k;
import okhttp3.l;
import okhttp3.r;
import okhttp3.t;
import okhttp3.v;
import okhttp3.w;
import okhttp3.z;
import okio.d;
import okio.o;
import okio.x;

/* compiled from: RealConnection.java */
/* loaded from: classes2.dex */
public final class c extends e.h implements j {
    private static final String p = "throw with null exception";
    private static final int q = 21;

    /* renamed from: b  reason: collision with root package name */
    private final k f10447b;

    /* renamed from: c  reason: collision with root package name */
    private final f0 f10448c;

    /* renamed from: d  reason: collision with root package name */
    private Socket f10449d;
    private Socket e;
    private t f;
    private Protocol g;
    private e h;
    private okio.e i;
    private d j;
    public boolean k;
    public int l;
    public int m = 1;
    public final List<Reference<f>> n = new ArrayList();
    public long o = Long.MAX_VALUE;

    /* compiled from: RealConnection.java */
    /* loaded from: classes2.dex */
    class a extends a.g {
        final /* synthetic */ f r0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z, okio.e eVar, d dVar, f fVar) {
            super(z, eVar, dVar);
            this.r0 = fVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            f fVar = this.r0;
            fVar.a(true, fVar.b(), -1L, null);
        }
    }

    public c(k kVar, f0 f0Var) {
        this.f10447b = kVar;
        this.f10448c = f0Var;
    }

    public static c a(k kVar, f0 f0Var, Socket socket, long j) {
        c cVar = new c(kVar, f0Var);
        cVar.e = socket;
        cVar.o = j;
        return cVar;
    }

    private b0 g() throws IOException {
        b0 a2 = new b0.a().a(this.f10448c.a().k()).a("CONNECT", (c0) null).b("Host", okhttp3.i0.c.a(this.f10448c.a().k(), true)).b("Proxy-Connection", "Keep-Alive").b(HttpHeaders.HEAD_KEY_USER_AGENT, okhttp3.i0.d.a()).a();
        b0 a3 = this.f10448c.a().g().a(this.f10448c, new d0.a().a(a2).a(Protocol.HTTP_1_1).a(407).a("Preemptive Authenticate").a(okhttp3.i0.c.f10350c).b(-1L).a(-1L).b("Proxy-Authenticate", "OkHttp-Preemptive").a());
        return a3 != null ? a3 : a2;
    }

    @Override // okhttp3.j
    public f0 b() {
        return this.f10448c;
    }

    @Override // okhttp3.j
    public t c() {
        return this.f;
    }

    @Override // okhttp3.j
    public Socket d() {
        return this.e;
    }

    public void e() {
        okhttp3.i0.c.a(this.f10449d);
    }

    public boolean f() {
        return this.h != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f10448c.a().k().h());
        sb.append(":");
        sb.append(this.f10448c.a().k().n());
        sb.append(", proxy=");
        sb.append(this.f10448c.b());
        sb.append(" hostAddress=");
        sb.append(this.f10448c.d());
        sb.append(" cipherSuite=");
        t tVar = this.f;
        sb.append(tVar != null ? tVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.g);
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
    public void a(int r17, int r18, int r19, int r20, boolean r21, okhttp3.e r22, okhttp3.r r23) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.c.a(int, int, int, int, boolean, okhttp3.e, okhttp3.r):void");
    }

    private void a(int i, int i2, int i3, okhttp3.e eVar, r rVar) throws IOException {
        b0 g = g();
        v h = g.h();
        for (int i4 = 0; i4 < 21; i4++) {
            a(i, i2, eVar, rVar);
            g = a(i2, i3, g, h);
            if (g != null) {
                okhttp3.i0.c.a(this.f10449d);
                this.f10449d = null;
                this.j = null;
                this.i = null;
                rVar.a(eVar, this.f10448c.d(), this.f10448c.b(), null);
            } else {
                return;
            }
        }
    }

    private void a(int i, int i2, okhttp3.e eVar, r rVar) throws IOException {
        Socket socket;
        Proxy b2 = this.f10448c.b();
        okhttp3.a a2 = this.f10448c.a();
        if (b2.type() == Proxy.Type.DIRECT || b2.type() == Proxy.Type.HTTP) {
            socket = a2.i().createSocket();
        } else {
            socket = new Socket(b2);
        }
        this.f10449d = socket;
        rVar.a(eVar, this.f10448c.d(), b2);
        this.f10449d.setSoTimeout(i2);
        try {
            f.d().a(this.f10449d, this.f10448c.d(), i);
            try {
                this.i = o.a(o.b(this.f10449d));
                this.j = o.a(o.a(this.f10449d));
            } catch (NullPointerException e) {
                if (p.equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f10448c.d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void a(b bVar, int i, okhttp3.e eVar, r rVar) throws IOException {
        if (this.f10448c.a().j() != null) {
            rVar.g(eVar);
            a(bVar);
            rVar.a(eVar, this.f);
            if (this.g == Protocol.HTTP_2) {
                a(i);
            }
        } else if (this.f10448c.a().e().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.e = this.f10449d;
            this.g = Protocol.H2_PRIOR_KNOWLEDGE;
            a(i);
        } else {
            this.e = this.f10449d;
            this.g = Protocol.HTTP_1_1;
        }
    }

    private void a(int i) throws IOException {
        this.e.setSoTimeout(0);
        this.h = new e.g(true).a(this.e, this.f10448c.a().k().h(), this.i, this.j).a(this).a(i).a();
        this.h.V();
    }

    private void a(b bVar) throws IOException {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        Protocol protocol;
        okhttp3.a a2 = this.f10448c.a();
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) a2.j().createSocket(this.f10449d, a2.k().h(), a2.k().n(), true);
            } catch (AssertionError e2) {
                e = e2;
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
            if (a2.d().verify(a2.k().h(), session)) {
                a2.a().a(a2.k().h(), a4.d());
                if (a3.c()) {
                    str = f.d().b(sSLSocket);
                }
                this.e = sSLSocket;
                this.i = o.a(o.b(this.e));
                this.j = o.a(o.a(this.e));
                this.f = a4;
                if (str != null) {
                    protocol = Protocol.get(str);
                } else {
                    protocol = Protocol.HTTP_1_1;
                }
                this.g = protocol;
                if (sSLSocket != null) {
                    f.d().a(sSLSocket);
                    return;
                }
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) a4.d().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + a2.k().h() + " not verified:\n    certificate: " + g.a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + okhttp3.i0.l.e.a(x509Certificate));
        } catch (AssertionError e3) {
            e = e3;
            if (okhttp3.i0.c.a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                f.d().a(sSLSocket);
            }
            okhttp3.i0.c.a((Socket) sSLSocket);
            throw th;
        }
    }

    private b0 a(int i, int i2, b0 b0Var, v vVar) throws IOException {
        String str = "CONNECT " + okhttp3.i0.c.a(vVar, true) + " HTTP/1.1";
        while (true) {
            okhttp3.i0.h.a aVar = new okhttp3.i0.h.a(null, null, this.i, this.j);
            this.i.a().b(i, TimeUnit.MILLISECONDS);
            this.j.a().b(i2, TimeUnit.MILLISECONDS);
            aVar.a(b0Var.c(), str);
            aVar.a();
            d0 a2 = aVar.a(false).a(b0Var).a();
            long a3 = okhttp3.i0.g.e.a(a2);
            if (a3 == -1) {
                a3 = 0;
            }
            x b2 = aVar.b(a3);
            okhttp3.i0.c.b(b2, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            b2.close();
            int U = a2.U();
            if (U != 200) {
                if (U == 407) {
                    b0 a4 = this.f10448c.a().g().a(this.f10448c, a2);
                    if (a4 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if (HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE.equalsIgnoreCase(a2.e(HttpHeaders.HEAD_KEY_CONNECTION))) {
                        return a4;
                    } else {
                        b0Var = a4;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a2.U());
                }
            } else if (this.i.c().h() && this.j.c().h()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    public boolean a(okhttp3.a aVar, @Nullable f0 f0Var) {
        if (this.n.size() >= this.m || this.k || !okhttp3.i0.a.f10347a.a(this.f10448c.a(), aVar)) {
            return false;
        }
        if (aVar.k().h().equals(b().a().k().h())) {
            return true;
        }
        if (this.h == null || f0Var == null || f0Var.b().type() != Proxy.Type.DIRECT || this.f10448c.b().type() != Proxy.Type.DIRECT || !this.f10448c.d().equals(f0Var.d()) || f0Var.a().d() != okhttp3.i0.l.e.f10418a || !a(aVar.k())) {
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
        if (vVar.n() != this.f10448c.a().k().n()) {
            return false;
        }
        if (!vVar.h().equals(this.f10448c.a().k().h())) {
            return this.f != null && okhttp3.i0.l.e.f10418a.a(vVar.h(), (X509Certificate) this.f.d().get(0));
        }
        return true;
    }

    public okhttp3.i0.g.c a(z zVar, w.a aVar, f fVar) throws SocketException {
        e eVar = this.h;
        if (eVar != null) {
            return new okhttp3.internal.http2.d(zVar, aVar, fVar, eVar);
        }
        this.e.setSoTimeout(aVar.a());
        this.i.a().b(aVar.a(), TimeUnit.MILLISECONDS);
        this.j.a().b(aVar.b(), TimeUnit.MILLISECONDS);
        return new okhttp3.i0.h.a(zVar, fVar, this.i, this.j);
    }

    public a.g a(f fVar) {
        return new a(true, this.i, this.j, fVar);
    }

    public boolean a(boolean z) {
        if (this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        e eVar = this.h;
        if (eVar != null) {
            return !eVar.S();
        }
        if (z) {
            try {
                int soTimeout = this.e.getSoTimeout();
                try {
                    this.e.setSoTimeout(1);
                    return !this.i.h();
                } finally {
                    this.e.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // okhttp3.internal.http2.e.h
    public void a(okhttp3.internal.http2.g gVar) throws IOException {
        gVar.a(ErrorCode.REFUSED_STREAM);
    }

    @Override // okhttp3.internal.http2.e.h
    public void a(e eVar) {
        synchronized (this.f10447b) {
            this.m = eVar.T();
        }
    }

    @Override // okhttp3.j
    public Protocol a() {
        return this.g;
    }
}
