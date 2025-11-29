package tencent.p425mt;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.Address;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.CertificatePinner;
import tencent.p332jt.ConnectionSpec;
import tencent.p332jt.EventListener;
import tencent.p332jt.Handshake;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.Interceptor;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Protocol;
import tencent.p332jt.Request;
import tencent.p332jt.Route;
import tencent.p363kt.C3002e;
import tencent.p456nt.ExchangeCodec;
import tencent.p456nt.HttpHeaders;
import tencent.p456nt.RealInterceptorChain;
import tencent.p487ot.Http1ExchangeCodec;
import tencent.p518pt.ErrorCode;
import tencent.p518pt.Http2;
import tencent.p518pt.Http2Connection;
import tencent.p518pt.Http2ExchangeCodec;
import tencent.p518pt.Http2Stream;
import tencent.p518pt.Http2Writer;
import tencent.p518pt.Settings;
import tencent.p580rt.C5248f;
import tencent.p583s1.outline;
import tencent.p642tt.OkHostnameVerifier;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSink;
import tencent.p704vt.RealBufferedSource;

/* renamed from: tencent.mt.f */
/* loaded from: classes.dex */
public final class RealConnection extends Http2Connection.AbstractC4402e {

    /* renamed from: b */
    public final RealConnectionPool f14025b;

    /* renamed from: c */
    public final Route f14026c;

    /* renamed from: d */
    public Socket f14027d;

    /* renamed from: e */
    public Socket f14028e;

    /* renamed from: f */
    public Handshake f14029f;

    /* renamed from: g */
    public Protocol f14030g;

    /* renamed from: h */
    public Http2Connection f14031h;

    /* renamed from: i */
    public BufferedSource f14032i;

    /* renamed from: j */
    public BufferedSink f14033j;

    /* renamed from: k */
    public boolean f14034k;

    /* renamed from: l */
    public int f14035l;

    /* renamed from: m */
    public int f14036m;

    /* renamed from: n */
    public int f14037n;

    /* renamed from: o */
    public int f14038o = 1;

    /* renamed from: p */
    public final List<Reference<Transmitter>> f14039p = new ArrayList();

    /* renamed from: q */
    public long f14040q = RecyclerView.FOREVER_NS;

    public RealConnection(RealConnectionPool gVar, Route l0Var) {
        this.f14025b = gVar;
        this.f14026c = l0Var;
    }

    @Override // tencent.p518pt.Http2Connection.AbstractC4402e
    /* renamed from: a */
    public void mo4857a(Http2Connection fVar) {
        synchronized (this.f14025b) {
            this.f14038o = fVar.m4858s();
        }
    }

    @Override // tencent.p518pt.Http2Connection.AbstractC4402e
    /* renamed from: b */
    public void mo4856b(Http2Stream qVar) {
        qVar.m4835c(ErrorCode.REFUSED_STREAM, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011a A[EDGE_INSN: B:82:0x011a->B:67:0x011a ?: BREAK  , SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6967c(int r14, int r15, int r16, int r17, boolean r18, tencent.p332jt.AbstractC2791i r19, tencent.p332jt.EventListener r20) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p425mt.RealConnection.m6967c(int, int, int, int, boolean, tencent.jt.i, tencent.jt.s):void");
    }

    /* renamed from: d */
    public final void m6966d(int i, int i2, AbstractC2791i iVar, EventListener sVar) {
        Socket socket;
        Route l0Var = this.f14026c;
        Proxy proxy = l0Var.f12228b;
        Address eVar = l0Var.f12227a;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) {
            socket = eVar.f12111c.createSocket();
        } else {
            socket = new Socket(proxy);
        }
        this.f14027d = socket;
        InetSocketAddress inetSocketAddress = this.f14026c.f12229c;
        Objects.requireNonNull(sVar);
        this.f14027d.setSoTimeout(i2);
        try {
            C5248f.f20090a.mo3684h(this.f14027d, this.f14026c.f12229c, i);
            try {
                this.f14032i = new RealBufferedSource(Okio.m2094h(this.f14027d));
                this.f14033j = new RealBufferedSink(Okio.m2097e(this.f14027d));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            StringBuilder T = outline.m3646T("Failed to connect to ");
            T.append(this.f14026c.f12229c);
            ConnectException connectException = new ConnectException(T.toString());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: e */
    public final void m6965e(int i, int i2, int i3, AbstractC2791i iVar, EventListener sVar) {
        Request.C2780a aVar = new Request.C2780a();
        aVar.m7656g(this.f14026c.f12227a.f12109a);
        aVar.m7659d("CONNECT", null);
        aVar.m7661b("Host", C3002e.m7295m(this.f14026c.f12227a.f12109a, true));
        aVar.m7661b("Proxy-Connection", "Keep-Alive");
        aVar.m7661b("User-Agent", "okhttp/3.14.9");
        Request a = aVar.m7662a();
        C2793i0.C2794a aVar2 = new C2793i0.C2794a();
        aVar2.f12185a = a;
        aVar2.f12186b = Protocol.HTTP_1_1;
        aVar2.f12187c = 407;
        aVar2.f12188d = "Preemptive Authenticate";
        aVar2.f12191g = C3002e.f12978d;
        aVar2.f12195k = -1L;
        aVar2.f12196l = -1L;
        C2805v.C2806a aVar3 = aVar2.f12190f;
        Objects.requireNonNull(aVar3);
        C2805v.m7607a("Proxy-Authenticate");
        C2805v.m7606b("OkHttp-Preemptive", "Proxy-Authenticate");
        aVar3.m7594e("Proxy-Authenticate");
        aVar3.f12288a.add("Proxy-Authenticate");
        aVar3.f12288a.add("OkHttp-Preemptive");
        aVar2.m7641a();
        Objects.requireNonNull(this.f14026c.f12227a.f12112d);
        HttpUrl wVar = a.f12098a;
        m6966d(i, i2, iVar, sVar);
        BufferedSource hVar = this.f14032i;
        Http1ExchangeCodec aVar4 = new Http1ExchangeCodec(null, null, hVar, this.f14033j);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hVar.mo2040d().mo2033g(i2, timeUnit);
        this.f14033j.mo2043d().mo2033g(i3, timeUnit);
        aVar4.m5251m(a.f12100c, "CONNECT " + C3002e.m7295m(wVar, true) + " HTTP/1.1");
        aVar4.f16607d.flush();
        C2793i0.C2794a g = aVar4.mo4848g(false);
        g.f12185a = a;
        C2793i0 a2 = g.m7641a();
        long a3 = HttpHeaders.m6694a(a2);
        if (a3 != -1) {
            AbstractC5977y j = aVar4.m5254j(a3);
            C3002e.m7287u(j, Integer.MAX_VALUE, timeUnit);
            ((Http1ExchangeCodec.C4221e) j).close();
        }
        int i4 = a2.f12173c;
        if (i4 != 200) {
            if (i4 == 407) {
                Objects.requireNonNull(this.f14026c.f12227a.f12112d);
                throw new IOException("Failed to authenticate with proxy");
            }
            StringBuilder T = outline.m3646T("Unexpected response code for CONNECT: ");
            T.append(a2.f12173c);
            throw new IOException(T.toString());
        } else if (!this.f14032i.mo2063z().mo2084A() || !this.f14033j.mo2075c().mo2084A()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* renamed from: f */
    public final void m6964f(ConnectionSpecSelector cVar, int i, AbstractC2791i iVar, EventListener sVar) {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        Protocol b0Var = Protocol.HTTP_1_1;
        Address eVar = this.f14026c.f12227a;
        if (eVar.f12117i == null) {
            List<Protocol> list = eVar.f12113e;
            Protocol b0Var2 = Protocol.H2_PRIOR_KNOWLEDGE;
            if (list.contains(b0Var2)) {
                this.f14028e = this.f14027d;
                this.f14030g = b0Var2;
                m6960j(i);
                return;
            }
            this.f14028e = this.f14027d;
            this.f14030g = b0Var;
            return;
        }
        Objects.requireNonNull(sVar);
        Address eVar2 = this.f14026c.f12227a;
        SSLSocketFactory sSLSocketFactory = eVar2.f12117i;
        String str = null;
        try {
            try {
                Socket socket = this.f14027d;
                HttpUrl wVar = eVar2.f12109a;
                sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, wVar.f12293d, wVar.f12294e, true);
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = null;
            }
        } catch (AssertionError e2) {
            e = e2;
        }
        try {
            ConnectionSpec a = cVar.m6980a(sSLSocket);
            if (a.f12242b) {
                C5248f.f20090a.mo3685g(sSLSocket, eVar2.f12109a.f12293d, eVar2.f12113e);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            Handshake a2 = Handshake.m7609a(session);
            if (!eVar2.f12118j.verify(eVar2.f12109a.f12293d, session)) {
                List<Certificate> list2 = a2.f12285c;
                if (!list2.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) list2.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + eVar2.f12109a.f12293d + " not verified:\n    certificate: " + CertificatePinner.m7636b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.m3282a(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + eVar2.f12109a.f12293d + " not verified (no certificates)");
            }
            eVar2.f12119k.m7637a(eVar2.f12109a.f12293d, a2.f12285c);
            if (a.f12242b) {
                str = C5248f.f20090a.mo3682j(sSLSocket);
            }
            this.f14028e = sSLSocket;
            this.f14032i = new RealBufferedSource(Okio.m2094h(sSLSocket));
            this.f14033j = new RealBufferedSink(Okio.m2097e(this.f14028e));
            this.f14029f = a2;
            if (str != null) {
                b0Var = Protocol.m7669a(str);
            }
            this.f14030g = b0Var;
            C5248f.f20090a.mo3691a(sSLSocket);
            if (this.f14030g == Protocol.HTTP_2) {
                m6960j(i);
            }
        } catch (AssertionError e3) {
            e = e3;
            if (C3002e.m7290r(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                C5248f.f20090a.mo3691a(sSLSocket);
            }
            C3002e.m7302f(sSLSocket);
            throw th;
        }
    }

    /* renamed from: g */
    public boolean m6963g() {
        return this.f14031h != null;
    }

    /* renamed from: h */
    public ExchangeCodec m6962h(OkHttpClient a0Var, Interceptor.AbstractC2808a aVar) {
        if (this.f14031h != null) {
            return new Http2ExchangeCodec(a0Var, this, aVar, this.f14031h);
        }
        RealInterceptorChain fVar = (RealInterceptorChain) aVar;
        this.f14028e.setSoTimeout(fVar.f15042h);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f14032i.mo2040d().mo2033g(fVar.f15042h, timeUnit);
        this.f14033j.mo2043d().mo2033g(fVar.f15043i, timeUnit);
        return new Http1ExchangeCodec(a0Var, this, this.f14032i, this.f14033j);
    }

    /* renamed from: i */
    public void m6961i() {
        synchronized (this.f14025b) {
            this.f14034k = true;
        }
    }

    /* renamed from: j */
    public final void m6960j(int i) {
        int a;
        this.f14028e.setSoTimeout(0);
        Http2Connection.C4400c cVar = new Http2Connection.C4400c(true);
        Socket socket = this.f14028e;
        String str = this.f14026c.f12227a.f12109a.f12293d;
        BufferedSource hVar = this.f14032i;
        BufferedSink gVar = this.f14033j;
        cVar.f17451a = socket;
        cVar.f17452b = str;
        cVar.f17453c = hVar;
        cVar.f17454d = gVar;
        cVar.f17455e = this;
        cVar.f17456f = i;
        Http2Connection fVar = new Http2Connection(cVar);
        this.f14031h = fVar;
        Http2Writer rVar = fVar.f17444v;
        synchronized (rVar) {
            if (rVar.f17520e) {
                throw new IOException("closed");
            } else if (rVar.f17517b) {
                Logger logger = Http2Writer.f17515g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(C3002e.m7296l(">> CONNECTION %s", Http2.f17418a.mo2054k()));
                }
                rVar.f17516a.write(Http2.f17418a.mo2048r());
                rVar.f17516a.flush();
            }
        }
        Http2Writer rVar2 = fVar.f17444v;
        Settings uVar = fVar.f17441s;
        synchronized (rVar2) {
            if (!rVar2.f17520e) {
                rVar2.m4816s(0, Integer.bitCount(uVar.f17530a) * 6, (byte) 4, (byte) 0);
                int i2 = 0;
                while (i2 < 10) {
                    if (((1 << i2) & uVar.f17530a) != 0) {
                        rVar2.f17516a.writeShort(i2 == 4 ? 3 : i2 == 7 ? 4 : i2);
                        rVar2.f17516a.writeInt(uVar.f17531b[i2]);
                    }
                    i2++;
                }
                rVar2.f17516a.flush();
            } else {
                throw new IOException("closed");
            }
        }
        if (fVar.f17441s.m4815a() != 65535) {
            fVar.f17444v.m4820a0(0, a - 65535);
        }
        new Thread(fVar.f17445w).start();
    }

    /* renamed from: k */
    public boolean m6959k(HttpUrl wVar) {
        int i = wVar.f12294e;
        HttpUrl wVar2 = this.f14026c.f12227a.f12109a;
        if (i != wVar2.f12294e) {
            return false;
        }
        if (wVar.f12293d.equals(wVar2.f12293d)) {
            return true;
        }
        Handshake uVar = this.f14029f;
        return uVar != null && OkHostnameVerifier.f20889a.m3280c(wVar.f12293d, (X509Certificate) uVar.f12285c.get(0));
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Connection{");
        T.append(this.f14026c.f12227a.f12109a.f12293d);
        T.append(":");
        T.append(this.f14026c.f12227a.f12109a.f12294e);
        T.append(", proxy=");
        T.append(this.f14026c.f12228b);
        T.append(" hostAddress=");
        T.append(this.f14026c.f12229c);
        T.append(" cipherSuite=");
        Handshake uVar = this.f14029f;
        T.append(uVar != null ? uVar.f12284b : "none");
        T.append(" protocol=");
        T.append(this.f14030g);
        T.append('}');
        return T.toString();
    }
}
