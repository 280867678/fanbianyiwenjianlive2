package p054c.p055a.p057b;

import com.tencent.qcloud.core.http.HttpConstants;
import com.zhihu.matisse.filter.Filter;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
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
import javax.net.ssl.SSLSocket;
import p054c.Address;
import p054c.CertificatePinner;
import p054c.Connection;
import p054c.ConnectionPool;
import p054c.ConnectionSpec;
import p054c.Handshake;
import p054c.HttpUrl;
import p054c.OkHttpClient;
import p054c.Protocol;
import p054c.Request;
import p054c.Response;
import p054c.Route;
import p054c.p055a.Internal;
import p054c.p055a.Util;
import p054c.p055a.Version;
import p054c.p055a.p058c.HttpCodec;
import p054c.p055a.p058c.HttpHeaders;
import p054c.p055a.p059d.Http1Codec;
import p054c.p055a.p060e.ErrorCode;
import p054c.p055a.p060e.Http2Codec;
import p054c.p055a.p060e.Http2Connection;
import p054c.p055a.p060e.Http2Stream;
import p054c.p055a.p062g.Platform;
import p054c.p055a.p064i.OkHostnameVerifier;
import p462d.BufferedSink;
import p462d.BufferedSource;
import p462d.Okio;
import p462d.Source;

/* renamed from: c.a.b.c */
/* loaded from: classes.dex */
public final class RealConnection extends Http2Connection.AbstractC0853b implements Connection {

    /* renamed from: a */
    public boolean f4478a;

    /* renamed from: b */
    public int f4479b;

    /* renamed from: c */
    public int f4480c = 1;

    /* renamed from: d */
    public final List<Reference<StreamAllocation>> f4481d = new ArrayList();

    /* renamed from: e */
    public long f4482e = Long.MAX_VALUE;

    /* renamed from: g */
    private final ConnectionPool f4483g;

    /* renamed from: h */
    private final Route f4484h;

    /* renamed from: i */
    private Socket f4485i;

    /* renamed from: j */
    private Socket f4486j;

    /* renamed from: k */
    private Handshake f4487k;

    /* renamed from: l */
    private Protocol f4488l;

    /* renamed from: m */
    private Http2Connection f4489m;

    /* renamed from: n */
    private BufferedSource f4490n;

    /* renamed from: o */
    private BufferedSink f4491o;

    public RealConnection(ConnectionPool jVar, Route aeVar) {
        this.f4483g = jVar;
        this.f4484h = aeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0078 A[Catch: IOException -> 0x0097, TryCatch #0 {IOException -> 0x0097, blocks: (B:15:0x0070, B:17:0x0078, B:18:0x007c, B:19:0x007f), top: B:42:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c A[Catch: IOException -> 0x0097, TryCatch #0 {IOException -> 0x0097, blocks: (B:15:0x0070, B:17:0x0078, B:18:0x007c, B:19:0x007f), top: B:42:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m21530a(int r6, int r7, int r8, boolean r9) {
        /*
            r5 = this;
            c.y r0 = r5.f4488l
            if (r0 != 0) goto L_0x00c5
            c.ae r0 = r5.f4484h
            c.a r0 = r0.m21137a()
            java.util.List r0 = r0.m21569f()
            c.a.b.b r1 = new c.a.b.b
            r1.<init>(r0)
            c.ae r2 = r5.f4484h
            c.a r2 = r2.m21137a()
            javax.net.ssl.SSLSocketFactory r2 = r2.m21566i()
            if (r2 != 0) goto L_0x006e
            c.k r2 = p054c.ConnectionSpec.f5022c
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x0061
            c.ae r0 = r5.f4484h
            c.a r0 = r0.m21137a()
            c.t r0 = r0.m21575a()
            java.lang.String r0 = r0.m21009g()
            c.a.g.e r2 = p054c.p055a.p062g.Platform.m21225b()
            boolean r2 = r2.mo21224b(r0)
            if (r2 == 0) goto L_0x0040
            goto L_0x006e
        L_0x0040:
            c.a.b.e r6 = new c.a.b.e
            java.net.UnknownServiceException r7 = new java.net.UnknownServiceException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "CLEARTEXT communication to "
            r8.append(r9)
            r8.append(r0)
            java.lang.String r9 = " not permitted by network security policy"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            r6.<init>(r7)
            throw r6
        L_0x0061:
            c.a.b.e r6 = new c.a.b.e
            java.net.UnknownServiceException r7 = new java.net.UnknownServiceException
            java.lang.String r8 = "CLEARTEXT communication not enabled for client"
            r7.<init>(r8)
            r6.<init>(r7)
            throw r6
        L_0x006e:
            r0 = 0
            r2 = r0
        L_0x0070:
            c.ae r3 = r5.f4484h     // Catch: IOException -> 0x0097
            boolean r3 = r3.m21134d()     // Catch: IOException -> 0x0097
            if (r3 == 0) goto L_0x007c
            r5.m21531a(r6, r7, r8)     // Catch: IOException -> 0x0097
            goto L_0x007f
        L_0x007c:
            r5.m21532a(r6, r7)     // Catch: IOException -> 0x0097
        L_0x007f:
            r5.m21528a(r1)     // Catch: IOException -> 0x0097
            c.a.e.g r6 = r5.f4489m
            if (r6 == 0) goto L_0x0096
            c.j r6 = r5.f4483g
            monitor-enter(r6)
            c.a.e.g r7 = r5.f4489m     // Catch: all -> 0x0093
            int r7 = r7.m21371a()     // Catch: all -> 0x0093
            r5.f4480c = r7     // Catch: all -> 0x0093
            monitor-exit(r6)     // Catch: all -> 0x0093
            goto L_0x0096
        L_0x0093:
            r7 = move-exception
            monitor-exit(r6)     // Catch: all -> 0x0093
            throw r7
        L_0x0096:
            return
        L_0x0097:
            r3 = move-exception
            java.net.Socket r4 = r5.f4486j
            p054c.p055a.Util.m21470a(r4)
            java.net.Socket r4 = r5.f4485i
            p054c.p055a.Util.m21470a(r4)
            r5.f4486j = r0
            r5.f4485i = r0
            r5.f4490n = r0
            r5.f4491o = r0
            r5.f4487k = r0
            r5.f4488l = r0
            r5.f4489m = r0
            if (r2 != 0) goto L_0x00b8
            c.a.b.e r2 = new c.a.b.e
            r2.<init>(r3)
            goto L_0x00bb
        L_0x00b8:
            r2.m21513a(r3)
        L_0x00bb:
            if (r9 == 0) goto L_0x00c4
            boolean r3 = r1.m21535a(r3)
            if (r3 == 0) goto L_0x00c4
            goto L_0x0070
        L_0x00c4:
            throw r2
        L_0x00c5:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "already connected"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p054c.p055a.p057b.RealConnection.m21530a(int, int, int, boolean):void");
    }

    /* renamed from: a */
    private void m21531a(int i, int i2, int i3) throws IOException {
        Request g = m21518g();
        HttpUrl a = g.m21196a();
        int i4 = 0;
        while (true) {
            i4++;
            if (i4 <= 21) {
                m21532a(i, i2);
                g = m21529a(i2, i3, g, a);
                if (g != null) {
                    Util.m21470a(this.f4485i);
                    this.f4485i = null;
                    this.f4491o = null;
                    this.f4490n = null;
                } else {
                    return;
                }
            } else {
                throw new ProtocolException("Too many tunnel connections attempted: 21");
            }
        }
    }

    /* renamed from: a */
    private void m21532a(int i, int i2) throws IOException {
        Socket socket;
        Proxy b = this.f4484h.m21136b();
        Address a = this.f4484h.m21137a();
        if (b.type() == Proxy.Type.DIRECT || b.type() == Proxy.Type.HTTP) {
            socket = a.m21572c().createSocket();
        } else {
            socket = new Socket(b);
        }
        this.f4485i = socket;
        this.f4485i.setSoTimeout(i2);
        try {
            Platform.m21225b().mo21230a(this.f4485i, this.f4484h.m21135c(), i);
            try {
                this.f4490n = Okio.m259a(Okio.m250b(this.f4485i));
                this.f4491o = Okio.m260a(Okio.m252a(this.f4485i));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f4484h.m21135c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: a */
    private void m21528a(ConnectionSpecSelector bVar) throws IOException {
        if (this.f4484h.m21137a().m21566i() == null) {
            this.f4488l = Protocol.HTTP_1_1;
            this.f4486j = this.f4485i;
            return;
        }
        m21523b(bVar);
        if (this.f4488l == Protocol.HTTP_2) {
            this.f4486j.setSoTimeout(0);
            this.f4489m = new Http2Connection.C0852a(true).m21345a(this.f4486j, this.f4484h.m21137a().m21575a().m21009g(), this.f4490n, this.f4491o).m21346a(this).m21347a();
            this.f4489m.m21352c();
        }
    }

    /* renamed from: b */
    private void m21523b(ConnectionSpecSelector bVar) throws IOException {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        Protocol yVar;
        Address a = this.f4484h.m21137a();
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) a.m21566i().createSocket(this.f4485i, a.m21575a().m21009g(), a.m21575a().m21008h(), true);
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
        try {
            ConnectionSpec a2 = bVar.m21534a(sSLSocket);
            if (a2.m21089d()) {
                Platform.m21225b().mo21227a(sSLSocket, a.m21575a().m21009g(), a.m21570e());
            }
            sSLSocket.startHandshake();
            Handshake a3 = Handshake.m21050a(sSLSocket.getSession());
            if (a.m21565j().verify(a.m21575a().m21009g(), sSLSocket.getSession())) {
                a.m21564k().m21113a(a.m21575a().m21009g(), a3.m21049b());
                if (a2.m21089d()) {
                    str = Platform.m21225b().mo21228a(sSLSocket);
                }
                this.f4486j = sSLSocket;
                this.f4490n = Okio.m259a(Okio.m250b(this.f4486j));
                this.f4491o = Okio.m260a(Okio.m252a(this.f4486j));
                this.f4487k = a3;
                if (str != null) {
                    yVar = Protocol.m20907a(str);
                } else {
                    yVar = Protocol.HTTP_1_1;
                }
                this.f4488l = yVar;
                if (sSLSocket != null) {
                    Platform.m21225b().mo21222b(sSLSocket);
                    return;
                }
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) a3.m21049b().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + a.m21575a().m21009g() + " not verified:\n    certificate: " + CertificatePinner.m21112a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.m21203a(x509Certificate));
        } catch (AssertionError e3) {
            e = e3;
            if (Util.m21478a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                Platform.m21225b().mo21222b(sSLSocket);
            }
            Util.m21470a((Socket) sSLSocket);
            throw th;
        }
    }

    /* renamed from: a */
    private Request m21529a(int i, int i2, Request aaVar, HttpUrl tVar) throws IOException {
        String str = "CONNECT " + Util.m21482a(tVar, true) + " HTTP/1.1";
        while (true) {
            Http1Codec aVar = new Http1Codec(null, null, this.f4490n, this.f4491o);
            this.f4490n.timeout().mo177a(i, TimeUnit.MILLISECONDS);
            this.f4491o.timeout().mo177a(i2, TimeUnit.MILLISECONDS);
            aVar.m21422a(aaVar.m21193c(), str);
            aVar.mo21374b();
            Response a = aVar.mo21375a(false).m21159a(aaVar).m21162a();
            long a2 = HttpHeaders.m21452a(a);
            if (a2 == -1) {
                a2 = 0;
            }
            Source b = aVar.m21419b(a2);
            Util.m21464b(b, (int) Filter.MAX, TimeUnit.MILLISECONDS);
            b.close();
            int b2 = a.m21172b();
            if (b2 != 200) {
                if (b2 == 407) {
                    Request a3 = this.f4484h.m21137a().m21571d().mo21131a(this.f4484h, a);
                    if (a3 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(a.m21174a(HttpConstants.Header.CONNECTION))) {
                        return a3;
                    } else {
                        aaVar = a3;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a.m21172b());
                }
            } else if (this.f4490n.mo224b().mo221d() && this.f4491o.mo224b().mo221d()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    /* renamed from: g */
    private Request m21518g() {
        return new Request.C0872a().m21183a(this.f4484h.m21137a().m21575a()).m21179a(HttpConstants.Header.HOST, Util.m21482a(this.f4484h.m21137a().m21575a(), true)).m21179a("Proxy-Connection", "Keep-Alive").m21179a(HttpConstants.Header.USER_AGENT, Version.m21424a()).m21178b();
    }

    /* renamed from: a */
    public boolean m21527a(Address aVar, @Nullable Route aeVar) {
        if (this.f4481d.size() >= this.f4480c || this.f4478a || !Internal.f4425a.mo20927a(this.f4484h.m21137a(), aVar)) {
            return false;
        }
        if (aVar.m21575a().m21009g().equals(mo21103a().m21137a().m21575a().m21009g())) {
            return true;
        }
        if (this.f4489m == null || aeVar == null || aeVar.m21136b().type() != Proxy.Type.DIRECT || this.f4484h.m21136b().type() != Proxy.Type.DIRECT || !this.f4484h.m21135c().equals(aeVar.m21135c()) || aeVar.m21137a().m21565j() != OkHostnameVerifier.f4801a || !m21526a(aVar.m21575a())) {
            return false;
        }
        try {
            aVar.m21564k().m21113a(aVar.m21575a().m21009g(), m21520e().m21049b());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m21526a(HttpUrl tVar) {
        if (tVar.m21008h() != this.f4484h.m21137a().m21575a().m21008h()) {
            return false;
        }
        if (!tVar.m21009g().equals(this.f4484h.m21137a().m21575a().m21009g())) {
            return this.f4487k != null && OkHostnameVerifier.f4801a.m21204a(tVar.m21009g(), (X509Certificate) this.f4487k.m21049b().get(0));
        }
        return true;
    }

    /* renamed from: a */
    public HttpCodec m21525a(OkHttpClient xVar, StreamAllocation gVar) throws SocketException {
        Http2Connection gVar2 = this.f4489m;
        if (gVar2 != null) {
            return new Http2Codec(xVar, gVar, gVar2);
        }
        this.f4486j.setSoTimeout(xVar.m20952b());
        this.f4490n.timeout().mo177a(xVar.m20952b(), TimeUnit.MILLISECONDS);
        this.f4491o.timeout().mo177a(xVar.m20951c(), TimeUnit.MILLISECONDS);
        return new Http1Codec(xVar, gVar, this.f4490n, this.f4491o);
    }

    @Override // p054c.Connection
    /* renamed from: a */
    public Route mo21103a() {
        return this.f4484h;
    }

    /* renamed from: c */
    public void m21522c() {
        Util.m21470a(this.f4485i);
    }

    /* renamed from: d */
    public Socket m21521d() {
        return this.f4486j;
    }

    /* renamed from: a */
    public boolean m21524a(boolean z) {
        if (this.f4486j.isClosed() || this.f4486j.isInputShutdown() || this.f4486j.isOutputShutdown()) {
            return false;
        }
        Http2Connection gVar = this.f4489m;
        if (gVar != null) {
            return !gVar.m21349d();
        }
        if (z) {
            try {
                int soTimeout = this.f4486j.getSoTimeout();
                try {
                    this.f4486j.setSoTimeout(1);
                    return !this.f4490n.mo221d();
                } finally {
                    this.f4486j.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // p054c.p055a.p060e.Http2Connection.AbstractC0853b
    /* renamed from: a */
    public void mo21343a(Http2Stream iVar) throws IOException {
        iVar.m21313a(ErrorCode.REFUSED_STREAM);
    }

    @Override // p054c.p055a.p060e.Http2Connection.AbstractC0853b
    /* renamed from: a */
    public void mo21344a(Http2Connection gVar) {
        synchronized (this.f4483g) {
            this.f4480c = gVar.m21371a();
        }
    }

    /* renamed from: e */
    public Handshake m21520e() {
        return this.f4487k;
    }

    /* renamed from: f */
    public boolean m21519f() {
        return this.f4489m != null;
    }

    @Override // p054c.Connection
    /* renamed from: b */
    public Protocol mo21102b() {
        return this.f4488l;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f4484h.m21137a().m21575a().m21009g());
        sb.append(":");
        sb.append(this.f4484h.m21137a().m21575a().m21008h());
        sb.append(", proxy=");
        sb.append(this.f4484h.m21136b());
        sb.append(" hostAddress=");
        sb.append(this.f4484h.m21135c());
        sb.append(" cipherSuite=");
        Handshake rVar = this.f4487k;
        sb.append(rVar != null ? rVar.m21051a() : "none");
        sb.append(" protocol=");
        sb.append(this.f4488l);
        sb.append('}');
        return sb.toString();
    }
}
