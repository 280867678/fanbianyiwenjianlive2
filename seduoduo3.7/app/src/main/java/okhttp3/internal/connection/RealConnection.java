package okhttp3.internal.connection;

import com.tencent.smtt.sdk.TbsListener;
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
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.p393ws.RealWebSocket;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* loaded from: classes3.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection {

    /* renamed from: b */
    public final RealConnectionPool f41807b;

    /* renamed from: c */
    public final Route f41808c;

    /* renamed from: d */
    public Socket f41809d;

    /* renamed from: e */
    public Socket f41810e;

    /* renamed from: f */
    public Handshake f41811f;

    /* renamed from: g */
    public Protocol f41812g;

    /* renamed from: h */
    public Http2Connection f41813h;

    /* renamed from: i */
    public BufferedSource f41814i;

    /* renamed from: j */
    public BufferedSink f41815j;

    /* renamed from: k */
    public boolean f41816k;

    /* renamed from: l */
    public int f41817l;

    /* renamed from: m */
    public int f41818m;

    /* renamed from: n */
    public int f41819n;

    /* renamed from: o */
    public int f41820o = 1;

    /* renamed from: p */
    public final List<Reference<Transmitter>> f41821p = new ArrayList();

    /* renamed from: q */
    public long f41822q = Long.MAX_VALUE;

    public RealConnection(RealConnectionPool realConnectionPool, Route route) {
        this.f41807b = realConnectionPool;
        this.f41808c = route;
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
    public void m2947a(int r17, int r18, int r19, int r20, boolean r21, okhttp3.Call r22, okhttp3.EventListener r23) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.m2947a(int, int, int, int, boolean, okhttp3.Call, okhttp3.EventListener):void");
    }

    /* renamed from: b */
    public void m2934b() {
        Util.m3058a(this.f41809d);
    }

    /* renamed from: c */
    public final Request m2933c() throws IOException {
        Request a = new Request.Builder().m3148a(this.f41808c.m3095a().m3426k()).m3151a("CONNECT", (RequestBody) null).m3146b("Host", Util.m3051a(this.f41808c.m3095a().m3426k(), true)).m3146b("Proxy-Connection", "Keep-Alive").m3146b("User-Agent", Version.m3036a()).m3155a();
        Request a2 = this.f41808c.m3095a().m3430g().mo3425a(this.f41808c, new Response.Builder().m3113a(a).m3114a(Protocol.HTTP_1_1).m3121a(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5).m3119a("Preemptive Authenticate").m3111a(Util.f41695d).m3109b(-1L).m3120a(-1L).m3108b("Proxy-Authenticate", "OkHttp-Preemptive").m3122a());
        return a2 != null ? a2 : a;
    }

    /* renamed from: d */
    public Handshake m2932d() {
        return this.f41811f;
    }

    /* renamed from: e */
    public boolean m2931e() {
        return this.f41813h != null;
    }

    /* renamed from: f */
    public void m2930f() {
        synchronized (this.f41807b) {
            this.f41816k = true;
        }
    }

    /* renamed from: g */
    public Route m2929g() {
        return this.f41808c;
    }

    /* renamed from: h */
    public Socket m2928h() {
        return this.f41810e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f41808c.m3095a().m3426k().m3264g());
        sb.append(":");
        sb.append(this.f41808c.m3095a().m3426k().m3260k());
        sb.append(", proxy=");
        sb.append(this.f41808c.m3094b());
        sb.append(" hostAddress=");
        sb.append(this.f41808c.m3092d());
        sb.append(" cipherSuite=");
        Handshake handshake = this.f41811f;
        sb.append(handshake != null ? handshake.m3313a() : "none");
        sb.append(" protocol=");
        sb.append(this.f41812g);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public final void m2946a(int i, int i2, int i3, Call call, EventListener eventListener) throws IOException {
        Request c = m2933c();
        HttpUrl g = c.m3156g();
        for (int i4 = 0; i4 < 21; i4++) {
            m2945a(i, i2, call, eventListener);
            c = m2944a(i2, i3, c, g);
            if (c != null) {
                Util.m3058a(this.f41809d);
                this.f41809d = null;
                this.f41815j = null;
                this.f41814i = null;
                eventListener.m3339a(call, this.f41808c.m3092d(), this.f41808c.m3094b(), null);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m2945a(int i, int i2, Call call, EventListener eventListener) throws IOException {
        Socket socket;
        Proxy b = this.f41808c.m3094b();
        Address a = this.f41808c.m3095a();
        if (b.type() == Proxy.Type.DIRECT || b.type() == Proxy.Type.HTTP) {
            socket = a.m3428i().createSocket();
        } else {
            socket = new Socket(b);
        }
        this.f41809d = socket;
        eventListener.m3340a(call, this.f41808c.m3092d(), b);
        this.f41809d.setSoTimeout(i2);
        try {
            Platform.m2614d().mo2628a(this.f41809d, this.f41808c.m3092d(), i);
            try {
                this.f41814i = Okio.m2498a(Okio.m2496b(this.f41809d));
                this.f41815j = Okio.m2499a(Okio.m2500a(this.f41809d));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f41808c.m3092d());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* renamed from: a */
    public final void m2937a(ConnectionSpecSelector connectionSpecSelector, int i, Call call, EventListener eventListener) throws IOException {
        if (this.f41808c.m3095a().m3427j() != null) {
            eventListener.m3322g(call);
            m2938a(connectionSpecSelector);
            eventListener.m3336a(call, this.f41811f);
            if (this.f41812g == Protocol.HTTP_2) {
                m2948a(i);
            }
        } else if (this.f41808c.m3095a().m3432e().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.f41810e = this.f41809d;
            this.f41812g = Protocol.H2_PRIOR_KNOWLEDGE;
            m2948a(i);
        } else {
            this.f41810e = this.f41809d;
            this.f41812g = Protocol.HTTP_1_1;
        }
    }

    /* renamed from: a */
    public final void m2948a(int i) throws IOException {
        this.f41810e.setSoTimeout(0);
        this.f41813h = new Http2Connection.Builder(true).m2754a(this.f41810e, this.f41808c.m3095a().m3426k().m3264g(), this.f41814i, this.f41815j).m2753a(this).m2755a(i).m2756a();
        this.f41813h.m2764d();
    }

    /* renamed from: a */
    public final void m2938a(ConnectionSpecSelector connectionSpecSelector) throws IOException {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        Protocol protocol;
        Address a = this.f41808c.m3095a();
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) a.m3427j().createSocket(this.f41809d, a.m3426k().m3264g(), a.m3426k().m3260k(), true);
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
        try {
            ConnectionSpec a2 = connectionSpecSelector.m2979a(sSLSocket);
            if (a2.m3375c()) {
                Platform.m2614d().mo2625a(sSLSocket, a.m3426k().m3264g(), a.m3432e());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            Handshake a3 = Handshake.m3311a(session);
            if (!a.m3433d().verify(a.m3426k().m3264g(), session)) {
                List<Certificate> c = a3.m3308c();
                if (!c.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) c.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + a.m3426k().m3264g() + " not verified:\n    certificate: " + CertificatePinner.m3392a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.m2598a(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + a.m3426k().m3264g() + " not verified (no certificates)");
            }
            a.m3437a().m3393a(a.m3426k().m3264g(), a3.m3308c());
            if (a2.m3375c()) {
                str = Platform.m2614d().mo2619b(sSLSocket);
            }
            this.f41810e = sSLSocket;
            this.f41814i = Okio.m2498a(Okio.m2496b(this.f41810e));
            this.f41815j = Okio.m2499a(Okio.m2500a(this.f41810e));
            this.f41811f = a3;
            if (str != null) {
                protocol = Protocol.m3179a(str);
            } else {
                protocol = Protocol.HTTP_1_1;
            }
            this.f41812g = protocol;
            if (sSLSocket != null) {
                Platform.m2614d().mo2626a(sSLSocket);
            }
        } catch (AssertionError e3) {
            e = e3;
            if (Util.m3070a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                Platform.m2614d().mo2626a(sSLSocket);
            }
            Util.m3058a((Socket) sSLSocket);
            throw th;
        }
    }

    /* renamed from: a */
    public final Request m2944a(int i, int i2, Request request, HttpUrl httpUrl) throws IOException {
        String str = "CONNECT " + Util.m3051a(httpUrl, true) + " HTTP/1.1";
        while (true) {
            Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, null, this.f41814i, this.f41815j);
            this.f41814i.mo2428l().mo2419a(i, TimeUnit.MILLISECONDS);
            this.f41815j.mo2429l().mo2419a(i2, TimeUnit.MILLISECONDS);
            http1ExchangeCodec.m2845a(request.m3160c(), str);
            http1ExchangeCodec.mo2742b();
            Response a = http1ExchangeCodec.mo2743a(false).m3113a(request).m3122a();
            http1ExchangeCodec.m2837c(a);
            int c = a.m3130c();
            if (c != 200) {
                if (c == 407) {
                    Request a2 = this.f41808c.m3095a().m3430g().mo3425a(this.f41808c, a);
                    if (a2 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(a.m3133a("Connection"))) {
                        return a2;
                    } else {
                        request = a2;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a.m3130c());
                }
            } else if (this.f41814i.mo2465m().mo2461s() && this.f41815j.mo2466k().mo2461s()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    /* renamed from: a */
    public boolean m2941a(Address address, List<Route> list) {
        if (this.f41821p.size() >= this.f41820o || this.f41816k || !Internal.f41690a.mo3082a(this.f41808c.m3095a(), address)) {
            return false;
        }
        if (address.m3426k().m3264g().equals(m2929g().m3095a().m3426k().m3264g())) {
            return true;
        }
        if (this.f41813h == null || list == null || !m2942a(list) || address.m3433d() != OkHostnameVerifier.f42101a || !m2940a(address.m3426k())) {
            return false;
        }
        try {
            address.m3437a().m3393a(address.m3426k().m3264g(), m2932d().m3308c());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m2942a(List<Route> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Route route = list.get(i);
            if (route.m3094b().type() == Proxy.Type.DIRECT && this.f41808c.m3094b().type() == Proxy.Type.DIRECT && this.f41808c.m3092d().equals(route.m3092d())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m2940a(HttpUrl httpUrl) {
        if (httpUrl.m3260k() != this.f41808c.m3095a().m3426k().m3260k()) {
            return false;
        }
        if (!httpUrl.m3264g().equals(this.f41808c.m3095a().m3426k().m3264g())) {
            return this.f41811f != null && OkHostnameVerifier.f42101a.m2599a(httpUrl.m3264g(), (X509Certificate) this.f41811f.m3308c().get(0));
        }
        return true;
    }

    /* renamed from: a */
    public ExchangeCodec m2939a(OkHttpClient okHttpClient, Interceptor.Chain chain) throws SocketException {
        Http2Connection http2Connection = this.f41813h;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(okHttpClient, this, chain, http2Connection);
        }
        this.f41810e.setSoTimeout(chain.mo2861b());
        this.f41814i.mo2428l().mo2419a(chain.mo2861b(), TimeUnit.MILLISECONDS);
        this.f41815j.mo2429l().mo2419a(chain.mo2860c(), TimeUnit.MILLISECONDS);
        return new Http1ExchangeCodec(okHttpClient, this, this.f41814i, this.f41815j);
    }

    /* renamed from: a */
    public RealWebSocket.Streams m2936a(final Exchange exchange) throws SocketException {
        this.f41810e.setSoTimeout(0);
        m2930f();
        return new RealWebSocket.Streams(true, this.f41814i, this.f41815j) { // from class: okhttp3.internal.connection.RealConnection.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                exchange.m2976a(-1L, true, true, null);
            }
        };
    }

    /* renamed from: a */
    public boolean m2935a(boolean z) {
        if (this.f41810e.isClosed() || this.f41810e.isInputShutdown() || this.f41810e.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.f41813h;
        if (http2Connection != null) {
            return http2Connection.m2784a(System.nanoTime());
        }
        if (z) {
            try {
                int soTimeout = this.f41810e.getSoTimeout();
                try {
                    this.f41810e.setSoTimeout(1);
                    return !this.f41814i.mo2461s();
                } finally {
                    this.f41810e.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    /* renamed from: a */
    public void mo2751a(Http2Stream http2Stream) throws IOException {
        http2Stream.m2708a(ErrorCode.REFUSED_STREAM, (IOException) null);
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    /* renamed from: a */
    public void mo2752a(Http2Connection http2Connection) {
        synchronized (this.f41807b) {
            this.f41820o = http2Connection.m2773b();
        }
    }

    /* renamed from: a */
    public void m2943a(IOException iOException) {
        synchronized (this.f41807b) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).f42063a;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    this.f41819n++;
                    if (this.f41819n > 1) {
                        this.f41816k = true;
                        this.f41817l++;
                    }
                } else if (errorCode != ErrorCode.CANCEL) {
                    this.f41816k = true;
                    this.f41817l++;
                }
            } else if (!m2931e() || (iOException instanceof ConnectionShutdownException)) {
                this.f41816k = true;
                if (this.f41818m == 0) {
                    if (iOException != null) {
                        this.f41807b.m2924a(this.f41808c, iOException);
                    }
                    this.f41817l++;
                }
            }
        }
    }

    @Override // okhttp3.Connection
    /* renamed from: a */
    public Protocol mo2949a() {
        return this.f41812g;
    }
}
