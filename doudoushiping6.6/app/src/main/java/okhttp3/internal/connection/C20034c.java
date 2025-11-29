package okhttp3.internal.connection;

import com.xiaomi.mipush.sdk.C16737c;
import io.reactivex.annotations.AbstractC17760g;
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
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20132j;
import okhttp3.AbstractC20147r;
import okhttp3.AbstractC20158w;
import okhttp3.C19967a;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C19982af;
import okhttp3.C20002g;
import okhttp3.C20133k;
import okhttp3.C20135l;
import okhttp3.C20153t;
import okhttp3.C20156v;
import okhttp3.C20164z;
import okhttp3.Protocol;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.C20041d;
import okhttp3.internal.http2.C20083d;
import okhttp3.internal.http2.C20085e;
import okhttp3.internal.http2.C20103g;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.p529d.AbstractC20045c;
import okhttp3.internal.p529d.C20048e;
import okhttp3.internal.p530e.C20056a;
import okhttp3.internal.p532g.C20075f;
import okhttp3.internal.p534i.C20117e;
import okhttp3.internal.p535j.C20119a;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20204w;
import okio.C20188o;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20553l;

/* renamed from: okhttp3.internal.connection.c */
/* loaded from: classes3.dex */
public final class C20034c extends C20085e.AbstractC20093b implements AbstractC20132j {

    /* renamed from: g */
    private static final String f61720g = "throw with null exception";

    /* renamed from: h */
    private static final int f61721h = 21;

    /* renamed from: a */
    public boolean f61722a;

    /* renamed from: b */
    public int f61723b;

    /* renamed from: c */
    public int f61724c = 1;

    /* renamed from: d */
    public final List<Reference<C20039f>> f61725d = new ArrayList();

    /* renamed from: e */
    public long f61726e = Long.MAX_VALUE;

    /* renamed from: i */
    private final C20133k f61727i;

    /* renamed from: j */
    private final C19982af f61728j;

    /* renamed from: k */
    private Socket f61729k;

    /* renamed from: l */
    private Socket f61730l;

    /* renamed from: m */
    private C20153t f61731m;

    /* renamed from: n */
    private Protocol f61732n;

    /* renamed from: o */
    private C20085e f61733o;

    /* renamed from: p */
    private AbstractC20178e f61734p;

    /* renamed from: q */
    private AbstractC20177d f61735q;

    public C20034c(C20133k kVar, C19982af afVar) {
        this.f61727i = kVar;
        this.f61728j = afVar;
    }

    /* renamed from: a */
    public static C20034c m8279a(C20133k kVar, C19982af afVar, Socket socket, long j) {
        C20034c cVar = new C20034c(kVar, afVar);
        cVar.f61730l = socket;
        cVar.f61726e = j;
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[Catch: IOException -> 0x00f9, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f9, blocks: (B:17:0x0088, B:19:0x0090), top: B:60:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0143 A[EDGE_INSN: B:70:0x0143->B:55:0x0143 ?: BREAK  ] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8287a(int r17, int r18, int r19, int r20, boolean r21, okhttp3.AbstractC19999e r22, okhttp3.AbstractC20147r r23) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C20034c.m8287a(int, int, int, int, boolean, okhttp3.e, okhttp3.r):void");
    }

    /* renamed from: a */
    private void m8286a(int i, int i2, int i3, AbstractC19999e eVar, AbstractC20147r rVar) throws IOException {
        C19971ab g = m8273g();
        C20156v a = g.m8572a();
        for (int i4 = 0; i4 < 21; i4++) {
            m8284a(i, i2, eVar, rVar);
            g = m8285a(i2, i3, g, a);
            if (g != null) {
                C20026c.m8322a(this.f61729k);
                this.f61729k = null;
                this.f61735q = null;
                this.f61734p = null;
                rVar.m7783a(eVar, this.f61728j.m8492c(), this.f61728j.m8493b(), null);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m8284a(int i, int i2, AbstractC19999e eVar, AbstractC20147r rVar) throws IOException {
        Socket socket;
        Proxy b = this.f61728j.m8493b();
        C19967a a = this.f61728j.m8494a();
        if (b.type() == Proxy.Type.DIRECT || b.type() == Proxy.Type.HTTP) {
            socket = a.m8594c().createSocket();
        } else {
            socket = new Socket(b);
        }
        this.f61729k = socket;
        rVar.m7784a(eVar, this.f61728j.m8492c(), b);
        this.f61729k.setSoTimeout(i2);
        try {
            C20075f.m8134c().mo8146a(this.f61729k, this.f61728j.m8492c(), i);
            try {
                this.f61734p = C20188o.m7401a(C20188o.m7399b(this.f61729k));
                this.f61735q = C20188o.m7402a(C20188o.m7404a(this.f61729k));
            } catch (NullPointerException e) {
                if (f61720g.equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f61728j.m8492c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: a */
    private void m8281a(C20033b bVar, int i, AbstractC19999e eVar, AbstractC20147r rVar) throws IOException {
        if (this.f61728j.m8494a().m8588i() != null) {
            rVar.m7776b(eVar);
            m8282a(bVar);
            rVar.m7778a(eVar, this.f61731m);
            if (this.f61732n == Protocol.HTTP_2) {
                m8288a(i);
            }
        } else if (this.f61728j.m8494a().m8592e().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.f61730l = this.f61729k;
            this.f61732n = Protocol.H2_PRIOR_KNOWLEDGE;
            m8288a(i);
        } else {
            this.f61730l = this.f61729k;
            this.f61732n = Protocol.HTTP_1_1;
        }
    }

    /* renamed from: a */
    private void m8288a(int i) throws IOException {
        this.f61730l.setSoTimeout(0);
        this.f61733o = new C20085e.C20092a(true).m8049a(this.f61730l, this.f61728j.m8494a().m8597a().m7692i(), this.f61734p, this.f61735q).m8048a(this).m8051a(i).m8052a();
        this.f61733o.m8056g();
    }

    /* renamed from: a */
    private void m8282a(C20033b bVar) throws IOException {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        Protocol protocol;
        C19967a a = this.f61728j.m8494a();
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) a.m8588i().createSocket(this.f61729k, a.m8597a().m7692i(), a.m8597a().m7691j(), true);
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
        try {
            C20135l a2 = bVar.m8290a(sSLSocket);
            if (a2.m7856d()) {
                C20075f.m8134c().mo8143a(sSLSocket, a.m8597a().m7692i(), a.m8592e());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            C20153t a3 = C20153t.m7757a(session);
            if (a.m8587j().verify(a.m8597a().m7692i(), session)) {
                a.m8586k().m8422a(a.m8597a().m7692i(), a3.m7754c());
                if (a2.m7856d()) {
                    str = C20075f.m8134c().mo8144a(sSLSocket);
                }
                this.f61730l = sSLSocket;
                this.f61734p = C20188o.m7401a(C20188o.m7399b(this.f61730l));
                this.f61735q = C20188o.m7402a(C20188o.m7404a(this.f61730l));
                this.f61731m = a3;
                if (str != null) {
                    protocol = Protocol.get(str);
                } else {
                    protocol = Protocol.HTTP_1_1;
                }
                this.f61732n = protocol;
                if (sSLSocket != null) {
                    C20075f.m8134c().mo8137b(sSLSocket);
                    return;
                }
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) a3.m7754c().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + a.m8597a().m7692i() + " not verified:\n    certificate: " + C20002g.m8420a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + C20117e.m7931a(x509Certificate));
        } catch (AssertionError e3) {
            e = e3;
            if (C20026c.m8335a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                C20075f.m8134c().mo8137b(sSLSocket);
            }
            C20026c.m8322a((Socket) sSLSocket);
            throw th;
        }
    }

    /* renamed from: a */
    private C19971ab m8285a(int i, int i2, C19971ab abVar, C20156v vVar) throws IOException {
        String str = "CONNECT " + C20026c.m8317a(vVar, true) + " HTTP/1.1";
        while (true) {
            C20056a aVar = new C20056a(null, null, this.f61734p, this.f61735q);
            this.f61734p.timeout().mo7306a(i, TimeUnit.MILLISECONDS);
            this.f61735q.timeout().mo7306a(i2, TimeUnit.MILLISECONDS);
            aVar.m8188a(abVar.m8567c(), str);
            aVar.mo8091b();
            C19977ad a = aVar.mo8092a(false).m8514a(abVar).m8521a();
            long a2 = C20048e.m8230a(a);
            if (a2 == -1) {
                a2 = 0;
            }
            AbstractC20204w b = aVar.m8185b(a2);
            C20026c.m8307b(b, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            b.close();
            int c = a.m8536c();
            if (c != 200) {
                if (c == 407) {
                    C19971ab a3 = this.f61728j.m8494a().m8593d().mo8484a(this.f61728j, a);
                    if (a3 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(a.m8537b("Connection"))) {
                        return a3;
                    } else {
                        abVar = a3;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a.m8536c());
                }
            } else if (this.f61734p.mo7351b().mo7343f() && this.f61735q.mo7351b().mo7343f()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    /* renamed from: g */
    private C19971ab m8273g() throws IOException {
        C19971ab d = new C19971ab.C19972a().m8551a(this.f61728j.m8494a().m8597a()).m8556a(C20553l.f63646h, (AbstractC19973ac) null).m8557a("Host", C20026c.m8317a(this.f61728j.m8494a().m8597a(), true)).m8557a(C20552k.f63615e, C20552k.f63461J).m8557a("User-Agent", C20041d.m8240a()).m8544d();
        C19971ab a = this.f61728j.m8494a().m8593d().mo8484a(this.f61728j, new C19977ad.C19978a().m8514a(d).m8515a(Protocol.HTTP_1_1).m8520a(407).m8518a("Preemptive Authenticate").m8512a(C20026c.f61676c).m8519a(-1L).m8509b(-1L).m8517a(C20552k.f63477Z, "OkHttp-Preemptive").m8521a());
        return a != null ? a : d;
    }

    /* renamed from: a */
    public boolean m8283a(C19967a aVar, @Nullable C19982af afVar) {
        if (this.f61725d.size() >= this.f61724c || this.f61722a || !AbstractC20008a.f61594a.mo7568a(this.f61728j.m8494a(), aVar)) {
            return false;
        }
        if (aVar.m8597a().m7692i().equals(mo7875a().m8494a().m8597a().m7692i())) {
            return true;
        }
        if (this.f61733o == null || afVar == null || afVar.m8493b().type() != Proxy.Type.DIRECT || this.f61728j.m8493b().type() != Proxy.Type.DIRECT || !this.f61728j.m8492c().equals(afVar.m8492c()) || afVar.m8494a().m8587j() != C20117e.f62087a || !m8278a(aVar.m8597a())) {
            return false;
        }
        try {
            aVar.m8586k().m8422a(aVar.m8597a().m7692i(), mo7873c().m7754c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m8278a(C20156v vVar) {
        if (vVar.m7691j() != this.f61728j.m8494a().m8597a().m7691j()) {
            return false;
        }
        if (!vVar.m7692i().equals(this.f61728j.m8494a().m8597a().m7692i())) {
            return this.f61731m != null && C20117e.f62087a.m7932a(vVar.m7692i(), (X509Certificate) this.f61731m.m7754c().get(0));
        }
        return true;
    }

    /* renamed from: a */
    public AbstractC20045c m8277a(C20164z zVar, AbstractC20158w.AbstractC20159a aVar, C20039f fVar) throws SocketException {
        C20085e eVar = this.f61733o;
        if (eVar != null) {
            return new C20083d(zVar, aVar, fVar, eVar);
        }
        this.f61730l.setSoTimeout(aVar.mo7628e());
        this.f61734p.timeout().mo7306a(aVar.mo7628e(), TimeUnit.MILLISECONDS);
        this.f61735q.timeout().mo7306a(aVar.mo7627f(), TimeUnit.MILLISECONDS);
        return new C20056a(zVar, fVar, this.f61734p, this.f61735q);
    }

    /* renamed from: a */
    public C20119a.AbstractC20126e m8280a(final C20039f fVar) {
        return new C20119a.AbstractC20126e(true, this.f61734p, this.f61735q) { // from class: okhttp3.internal.connection.c.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C20039f fVar2 = fVar;
                fVar2.m8251a(true, fVar2.m8258a(), -1L, null);
            }
        };
    }

    @Override // okhttp3.AbstractC20132j
    /* renamed from: a */
    public C19982af mo7875a() {
        return this.f61728j;
    }

    /* renamed from: e */
    public void m8275e() {
        C20026c.m8322a(this.f61729k);
    }

    @Override // okhttp3.AbstractC20132j
    /* renamed from: b */
    public Socket mo7874b() {
        return this.f61730l;
    }

    /* renamed from: a */
    public boolean m8276a(boolean z) {
        if (this.f61730l.isClosed() || this.f61730l.isInputShutdown() || this.f61730l.isOutputShutdown()) {
            return false;
        }
        C20085e eVar = this.f61733o;
        if (eVar != null) {
            return !eVar.m8055h();
        }
        if (z) {
            try {
                int soTimeout = this.f61730l.getSoTimeout();
                try {
                    this.f61730l.setSoTimeout(1);
                    return !this.f61734p.mo7343f();
                } finally {
                    this.f61730l.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // okhttp3.internal.http2.C20085e.AbstractC20093b
    /* renamed from: a */
    public void mo8045a(C20103g gVar) throws IOException {
        gVar.m8011a(ErrorCode.REFUSED_STREAM);
    }

    @Override // okhttp3.internal.http2.C20085e.AbstractC20093b
    /* renamed from: a */
    public void mo8046a(C20085e eVar) {
        synchronized (this.f61727i) {
            this.f61724c = eVar.m8063c();
        }
    }

    @Override // okhttp3.AbstractC20132j
    /* renamed from: c */
    public C20153t mo7873c() {
        return this.f61731m;
    }

    /* renamed from: f */
    public boolean m8274f() {
        return this.f61733o != null;
    }

    @Override // okhttp3.AbstractC20132j
    /* renamed from: d */
    public Protocol mo7872d() {
        return this.f61732n;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f61728j.m8494a().m8597a().m7692i());
        sb.append(C16737c.f52579I);
        sb.append(this.f61728j.m8494a().m8597a().m7691j());
        sb.append(", proxy=");
        sb.append(this.f61728j.m8493b());
        sb.append(" hostAddress=");
        sb.append(this.f61728j.m8492c());
        sb.append(" cipherSuite=");
        C20153t tVar = this.f61731m;
        sb.append(tVar != null ? tVar.m7755b() : AbstractC17760g.f56392a);
        sb.append(" protocol=");
        sb.append(this.f61732n);
        sb.append('}');
        return sb.toString();
    }
}
