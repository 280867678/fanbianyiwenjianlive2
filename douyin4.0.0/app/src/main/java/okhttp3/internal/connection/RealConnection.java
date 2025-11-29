package okhttp3.internal.connection;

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
import okhttp3.AbstractC7499e;
import okhttp3.Address;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.RequestBody;
import okhttp3.Route;
import okhttp3.internal.C7516c;
import okhttp3.internal.C7524d;
import okhttp3.internal.Internal;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Codec;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.p349c.HttpCodec;
import okhttp3.internal.p349c.HttpHeaders;
import okhttp3.internal.p350d.Http1Codec;
import okhttp3.internal.p352f.Platform;
import okhttp3.internal.p354h.OkHostnameVerifier;
import okhttp3.internal.p355i.RealWebSocket;
import okio.AbstractC7607x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* renamed from: okhttp3.internal.connection.c */
/* loaded from: classes2.dex */
public final class RealConnection extends Http2Connection.AbstractC7548b implements Connection {

    /* renamed from: g */
    private static final String f36808g = "throw with null exception";

    /* renamed from: h */
    private static final int f36809h = 21;

    /* renamed from: a */
    public boolean f36810a;

    /* renamed from: b */
    public int f36811b;

    /* renamed from: c */
    public int f36812c = 1;

    /* renamed from: d */
    public final List<Reference<StreamAllocation>> f36813d = new ArrayList();

    /* renamed from: e */
    public long f36814e = Long.MAX_VALUE;

    /* renamed from: i */
    private final ConnectionPool f36815i;

    /* renamed from: j */
    private final Route f36816j;

    /* renamed from: k */
    private Socket f36817k;

    /* renamed from: l */
    private Socket f36818l;

    /* renamed from: m */
    private Handshake f36819m;

    /* renamed from: n */
    private Protocol f36820n;

    /* renamed from: o */
    private Http2Connection f36821o;

    /* renamed from: p */
    private BufferedSource f36822p;

    /* renamed from: q */
    private BufferedSink f36823q;

    public RealConnection(ConnectionPool kVar, Route afVar) {
        this.f36815i = kVar;
        this.f36816j = afVar;
    }

    /* renamed from: a */
    public static RealConnection m1541a(ConnectionPool kVar, Route afVar, Socket socket, long j) {
        RealConnection cVar = new RealConnection(kVar, afVar);
        cVar.f36818l = socket;
        cVar.f36814e = j;
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0090 A[Catch: IOException -> 0x00fb, TRY_LEAVE, TryCatch #3 {IOException -> 0x00fb, blocks: (B:17:0x0088, B:19:0x0090), top: B:66:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0145 A[EDGE_INSN: B:71:0x0145->B:55:0x0145 ?: BREAK  ] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1549a(int r17, int r18, int r19, int r20, boolean r21, okhttp3.AbstractC7499e r22, okhttp3.EventListener r23) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.m1549a(int, int, int, int, boolean, okhttp3.e, okhttp3.r):void");
    }

    /* renamed from: a */
    private void m1548a(int i, int i2, int i3, AbstractC7499e eVar, EventListener rVar) throws IOException {
        C7478ab g = m1535g();
        HttpUrl a = g.m1892a();
        for (int i4 = 0; i4 < 21; i4++) {
            m1546a(i, i2, eVar, rVar);
            g = m1547a(i2, i3, g, a);
            if (g != null) {
                C7516c.m1627a(this.f36817k);
                this.f36817k = null;
                this.f36823q = null;
                this.f36822p = null;
                rVar.m1098a(eVar, this.f36816j.m1807c(), this.f36816j.m1808b(), null);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m1546a(int i, int i2, AbstractC7499e eVar, EventListener rVar) throws IOException {
        Socket socket;
        Proxy b = this.f36816j.m1808b();
        Address a = this.f36816j.m1809a();
        if (b.type() == Proxy.Type.DIRECT || b.type() == Proxy.Type.HTTP) {
            socket = a.m1914c().createSocket();
        } else {
            socket = new Socket(b);
        }
        this.f36817k = socket;
        rVar.m1099a(eVar, this.f36816j.m1807c(), b);
        this.f36817k.setSoTimeout(i2);
        try {
            Platform.m1446c().mo1458a(this.f36817k, this.f36816j.m1807c(), i);
            try {
                this.f36822p = Okio.m707a(Okio.m705b(this.f36817k));
                this.f36823q = Okio.m708a(Okio.m710a(this.f36817k));
            } catch (NullPointerException e) {
                if (f36808g.equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f36816j.m1807c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: a */
    private void m1543a(ConnectionSpecSelector bVar, int i, AbstractC7499e eVar, EventListener rVar) throws IOException {
        if (this.f36816j.m1809a().m1908i() != null) {
            rVar.m1091b(eVar);
            m1544a(bVar);
            rVar.m1093a(eVar, this.f36819m);
            if (this.f36820n == Protocol.HTTP_2) {
                m1550a(i);
            }
        } else if (this.f36816j.m1809a().m1912e().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.f36818l = this.f36817k;
            this.f36820n = Protocol.H2_PRIOR_KNOWLEDGE;
            m1550a(i);
        } else {
            this.f36818l = this.f36817k;
            this.f36820n = Protocol.HTTP_1_1;
        }
    }

    /* renamed from: a */
    private void m1550a(int i) throws IOException {
        this.f36818l.setSoTimeout(0);
        this.f36821o = new Http2Connection.C7547a(true).m1342a(this.f36818l, this.f36816j.m1809a().m1917a().m1007i(), this.f36822p, this.f36823q).m1341a(this).m1344a(i).m1345a();
        this.f36821o.m1349g();
    }

    /* renamed from: a */
    private void m1544a(ConnectionSpecSelector bVar) throws IOException {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        Protocol protocol;
        Address a = this.f36816j.m1809a();
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) a.m1908i().createSocket(this.f36817k, a.m1917a().m1007i(), a.m1917a().m1006j(), true);
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
        try {
            ConnectionSpec a2 = bVar.m1552a(sSLSocket);
            if (a2.m1166d()) {
                Platform.m1446c().mo1455a(sSLSocket, a.m1917a().m1007i(), a.m1912e());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            Handshake a3 = Handshake.m1072a(session);
            if (a.m1907j().verify(a.m1917a().m1007i(), session)) {
                a.m1906k().m1737a(a.m1917a().m1007i(), a3.m1069c());
                if (a2.m1166d()) {
                    str = Platform.m1446c().mo1456a(sSLSocket);
                }
                this.f36818l = sSLSocket;
                this.f36822p = Okio.m707a(Okio.m705b(this.f36818l));
                this.f36823q = Okio.m708a(Okio.m710a(this.f36818l));
                this.f36819m = a3;
                if (str != null) {
                    protocol = Protocol.get(str);
                } else {
                    protocol = Protocol.HTTP_1_1;
                }
                this.f36820n = protocol;
                if (sSLSocket != null) {
                    Platform.m1446c().mo1449b(sSLSocket);
                    return;
                }
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) a3.m1069c().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + a.m1917a().m1007i() + " not verified:\n    certificate: " + CertificatePinner.m1735a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.m1428a(x509Certificate));
        } catch (AssertionError e3) {
            e = e3;
            if (C7516c.m1640a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                Platform.m1446c().mo1449b(sSLSocket);
            }
            C7516c.m1627a((Socket) sSLSocket);
            throw th;
        }
    }

    /* renamed from: a */
    private C7478ab m1547a(int i, int i2, C7478ab abVar, HttpUrl vVar) throws IOException {
        String str = "CONNECT " + C7516c.m1622a(vVar, true) + " HTTP/1.1";
        while (true) {
            Http1Codec aVar = new Http1Codec(null, null, this.f36822p, this.f36823q);
            this.f36822p.mo614a().mo607a(i, TimeUnit.MILLISECONDS);
            this.f36823q.mo616a().mo607a(i2, TimeUnit.MILLISECONDS);
            aVar.m1500a(abVar.m1887c(), str);
            aVar.mo1384b();
            C7483ad a = aVar.mo1385a(false).m1829a(abVar).m1836a();
            long a2 = HttpHeaders.m1597a(a);
            if (a2 == -1) {
                a2 = 0;
            }
            AbstractC7607x b = aVar.m1497b(a2);
            C7516c.m1612b(b, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            b.close();
            int c = a.m1851c();
            if (c != 200) {
                if (c == 407) {
                    C7478ab a3 = this.f36816j.m1809a().m1913d().mo1799a(this.f36816j, a);
                    if (a3 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if (com.lzy.okgo.model.HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE.equalsIgnoreCase(a.m1852b(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONNECTION))) {
                        return a3;
                    } else {
                        abVar = a3;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a.m1851c());
                }
            } else if (this.f36822p.mo653c().mo648g() && this.f36823q.mo653c().mo648g()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    /* renamed from: g */
    private C7478ab m1535g() throws IOException {
        C7478ab d = new C7478ab.C7479a().m1871a(this.f36816j.m1809a().m1917a()).m1876a("CONNECT", (RequestBody) null).m1877a("Host", C7516c.m1622a(this.f36816j.m1809a().m1917a(), true)).m1877a("Proxy-Connection", "Keep-Alive").m1877a(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_USER_AGENT, C7524d.m1502a()).m1864d();
        C7478ab a = this.f36816j.m1809a().m1913d().mo1799a(this.f36816j, new C7483ad.C7484a().m1829a(d).m1830a(Protocol.HTTP_1_1).m1835a(407).m1833a("Preemptive Authenticate").m1827a(C7516c.f36747c).m1834a(-1L).m1824b(-1L).m1832a("Proxy-Authenticate", "OkHttp-Preemptive").m1836a());
        return a != null ? a : d;
    }

    /* renamed from: a */
    public boolean m1545a(Address aVar, @Nullable Route afVar) {
        if (this.f36813d.size() >= this.f36812c || this.f36810a || !Internal.f36645a.mo880a(this.f36816j.m1809a(), aVar)) {
            return false;
        }
        if (aVar.m1917a().m1007i().equals(mo1185a().m1809a().m1917a().m1007i())) {
            return true;
        }
        if (this.f36821o == null || afVar == null || afVar.m1808b().type() != Proxy.Type.DIRECT || this.f36816j.m1808b().type() != Proxy.Type.DIRECT || !this.f36816j.m1807c().equals(afVar.m1807c()) || afVar.m1809a().m1907j() != OkHostnameVerifier.f36929a || !m1540a(aVar.m1917a())) {
            return false;
        }
        try {
            aVar.m1906k().m1737a(aVar.m1917a().m1007i(), mo1183c().m1069c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m1540a(HttpUrl vVar) {
        if (vVar.m1006j() != this.f36816j.m1809a().m1917a().m1006j()) {
            return false;
        }
        if (!vVar.m1007i().equals(this.f36816j.m1809a().m1917a().m1007i())) {
            return this.f36819m != null && OkHostnameVerifier.f36929a.m1429a(vVar.m1007i(), (X509Certificate) this.f36819m.m1069c().get(0));
        }
        return true;
    }

    /* renamed from: a */
    public HttpCodec m1539a(OkHttpClient zVar, Interceptor.AbstractC7583a aVar, StreamAllocation fVar) throws SocketException {
        Http2Connection eVar = this.f36821o;
        if (eVar != null) {
            return new Http2Codec(zVar, aVar, fVar, eVar);
        }
        this.f36818l.setSoTimeout(aVar.mo943e());
        this.f36822p.mo614a().mo607a(aVar.mo943e(), TimeUnit.MILLISECONDS);
        this.f36823q.mo616a().mo607a(aVar.mo942f(), TimeUnit.MILLISECONDS);
        return new Http1Codec(zVar, fVar, this.f36822p, this.f36823q);
    }

    /* renamed from: a */
    public RealWebSocket.AbstractC7568e m1542a(final StreamAllocation fVar) {
        return new RealWebSocket.AbstractC7568e(true, this.f36822p, this.f36823q) { // from class: okhttp3.internal.connection.c.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                StreamAllocation fVar2 = fVar;
                fVar2.m1513a(true, fVar2.m1520a(), -1L, null);
            }
        };
    }

    @Override // okhttp3.Connection
    /* renamed from: a */
    public Route mo1185a() {
        return this.f36816j;
    }

    /* renamed from: e */
    public void m1537e() {
        C7516c.m1627a(this.f36817k);
    }

    @Override // okhttp3.Connection
    /* renamed from: b */
    public Socket mo1184b() {
        return this.f36818l;
    }

    /* renamed from: a */
    public boolean m1538a(boolean z) {
        if (this.f36818l.isClosed() || this.f36818l.isInputShutdown() || this.f36818l.isOutputShutdown()) {
            return false;
        }
        Http2Connection eVar = this.f36821o;
        if (eVar != null) {
            return !eVar.m1348h();
        }
        if (z) {
            try {
                int soTimeout = this.f36818l.getSoTimeout();
                try {
                    this.f36818l.setSoTimeout(1);
                    return !this.f36822p.mo648g();
                } finally {
                    this.f36818l.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // okhttp3.internal.http2.Http2Connection.AbstractC7548b
    /* renamed from: a */
    public void mo1338a(Http2Stream gVar) throws IOException {
        gVar.m1304a(ErrorCode.REFUSED_STREAM);
    }

    @Override // okhttp3.internal.http2.Http2Connection.AbstractC7548b
    /* renamed from: a */
    public void mo1339a(Http2Connection eVar) {
        synchronized (this.f36815i) {
            this.f36812c = eVar.m1356c();
        }
    }

    @Override // okhttp3.Connection
    /* renamed from: c */
    public Handshake mo1183c() {
        return this.f36819m;
    }

    /* renamed from: f */
    public boolean m1536f() {
        return this.f36821o != null;
    }

    @Override // okhttp3.Connection
    /* renamed from: d */
    public Protocol mo1182d() {
        return this.f36820n;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f36816j.m1809a().m1917a().m1007i());
        sb.append(":");
        sb.append(this.f36816j.m1809a().m1917a().m1006j());
        sb.append(", proxy=");
        sb.append(this.f36816j.m1808b());
        sb.append(" hostAddress=");
        sb.append(this.f36816j.m1807c());
        sb.append(" cipherSuite=");
        Handshake tVar = this.f36819m;
        sb.append(tVar != null ? tVar.m1070b() : "none");
        sb.append(" protocol=");
        sb.append(this.f36820n);
        sb.append('}');
        return sb.toString();
    }
}
