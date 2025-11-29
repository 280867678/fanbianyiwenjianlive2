package e.j0.g;

import d.j.b.d;
import d.m.e;
import e.a;
import e.a0;
import e.b0;
import e.h0;
import e.j0.c;
import e.j0.j.b;
import e.j0.j.f;
import e.j0.j.o;
import e.j0.j.p;
import e.j0.j.t;
import e.j0.k.h;
import e.k;
import e.m;
import e.v;
import e.x;
import f.g;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class i extends f.c implements k {

    /* renamed from: b  reason: collision with root package name */
    public Socket f3111b;

    /* renamed from: c  reason: collision with root package name */
    public Socket f3112c;

    /* renamed from: d  reason: collision with root package name */
    public v f3113d;

    /* renamed from: e  reason: collision with root package name */
    public b0 f3114e;

    /* renamed from: f  reason: collision with root package name */
    public f f3115f;

    /* renamed from: g  reason: collision with root package name */
    public g f3116g;
    public f.f h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n = 1;
    public final List<Reference<e>> o = new ArrayList();
    public long p = Long.MAX_VALUE;
    public final h0 q;

    public i(j jVar, h0 h0Var) {
        d.d(jVar, "connectionPool");
        d.d(h0Var, "route");
        this.q = h0Var;
    }

    @Override // e.j0.j.f.c
    public synchronized void a(f fVar, t tVar) {
        d.d(fVar, "connection");
        d.d(tVar, "settings");
        this.n = (tVar.f3312a & 16) != 0 ? tVar.f3313b[4] : Integer.MAX_VALUE;
    }

    @Override // e.j0.j.f.c
    public void b(o oVar) {
        d.d(oVar, "stream");
        oVar.c(b.REFUSED_STREAM, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015c A[EDGE_INSN: B:84:0x015c->B:70:0x015c ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r17, int r18, int r19, int r20, boolean r21, e.f r22, e.t r23) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.i.c(int, int, int, int, boolean, e.f, e.t):void");
    }

    public final void d(a0 a0Var, h0 h0Var, IOException iOException) {
        d.d(a0Var, "client");
        d.d(h0Var, "failedRoute");
        d.d(iOException, "failure");
        if (h0Var.f3018b.type() != Proxy.Type.DIRECT) {
            a aVar = h0Var.f3017a;
            aVar.k.connectFailed(aVar.f2948a.g(), h0Var.f3018b.address(), iOException);
        }
        k kVar = a0Var.z;
        synchronized (kVar) {
            d.d(h0Var, "failedRoute");
            kVar.f3123a.add(h0Var);
        }
    }

    public final void e(int i, int i2, e.f fVar, e.t tVar) {
        Socket socket;
        int i3;
        h0 h0Var = this.q;
        Proxy proxy = h0Var.f3018b;
        a aVar = h0Var.f3017a;
        Proxy.Type type = proxy.type();
        if (type != null && ((i3 = f.f3106a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = aVar.f2952e.createSocket();
            d.b(socket);
        } else {
            socket = new Socket(proxy);
        }
        this.f3111b = socket;
        InetSocketAddress inetSocketAddress = this.q.f3019c;
        tVar.getClass();
        d.d(fVar, "call");
        d.d(inetSocketAddress, "inetSocketAddress");
        d.d(proxy, "proxy");
        socket.setSoTimeout(i2);
        try {
            h.a aVar2 = h.f3345c;
            h.f3343a.e(socket, this.q.f3019c, i);
            try {
                this.f3116g = b.b.a.a.a.g(b.b.a.a.a.S(socket));
                this.h = b.b.a.a.a.f(b.b.a.a.a.R(socket));
            } catch (NullPointerException e2) {
                if (d.a(e2.getMessage(), "throw with null exception")) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e3) {
            StringBuilder i4 = b.a.a.a.a.i("Failed to connect to ");
            i4.append(this.q.f3019c);
            ConnectException connectException = new ConnectException(i4.toString());
            connectException.initCause(e3);
            throw connectException;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x017e, code lost:
        if (r3 == null) goto L_0x01b0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0180, code lost:
        r5 = r19.f3111b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0182, code lost:
        if (r5 == null) goto L_0x0187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0184, code lost:
        e.j0.c.d(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0187, code lost:
        r5 = null;
        r19.f3111b = null;
        r19.h = null;
        r19.f3116g = null;
        r6 = r19.q;
        r8 = r6.f3019c;
        r6 = r6.f3018b;
        d.j.b.d.d(r23, "call");
        d.j.b.d.d(r8, "inetSocketAddress");
        d.j.b.d.d(r6, "proxy");
        r7 = r7 + 1;
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r20, int r21, int r22, e.f r23, e.t r24) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.i.f(int, int, int, e.f, e.t):void");
    }

    public final void g(b bVar, int i, e.f fVar, e.t tVar) {
        SSLSocket sSLSocket;
        Throwable th;
        String str;
        b0 b0Var = b0.HTTP_2;
        b0 b0Var2 = b0.H2_PRIOR_KNOWLEDGE;
        b0 b0Var3 = b0.HTTP_1_1;
        a aVar = this.q.f3017a;
        if (aVar.f2953f != null) {
            d.d(fVar, "call");
            a aVar2 = this.q.f3017a;
            SSLSocketFactory sSLSocketFactory = aVar2.f2953f;
            try {
                d.b(sSLSocketFactory);
                Socket socket = this.f3111b;
                x xVar = aVar2.f2948a;
                Socket createSocket = sSLSocketFactory.createSocket(socket, xVar.f3410e, xVar.f3411f, true);
                if (createSocket != null) {
                    sSLSocket = (SSLSocket) createSocket;
                    try {
                        m a2 = bVar.a(sSLSocket);
                        if (a2.f3376b) {
                            h.a aVar3 = h.f3345c;
                            h.f3343a.d(sSLSocket, aVar2.f2948a.f3410e, aVar2.f2949b);
                        }
                        sSLSocket.startHandshake();
                        SSLSession session = sSLSocket.getSession();
                        d.c(session, "sslSocketSession");
                        v a3 = v.a(session);
                        HostnameVerifier hostnameVerifier = aVar2.f2954g;
                        d.b(hostnameVerifier);
                        if (!hostnameVerifier.verify(aVar2.f2948a.f3410e, session)) {
                            List<Certificate> c2 = a3.c();
                            if (!c2.isEmpty()) {
                                Certificate certificate = c2.get(0);
                                if (certificate == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                                }
                                X509Certificate x509Certificate = (X509Certificate) certificate;
                                StringBuilder sb = new StringBuilder();
                                sb.append("\n              |Hostname ");
                                sb.append(aVar2.f2948a.f3410e);
                                sb.append(" not verified:\n              |    certificate: ");
                                sb.append(e.g.f3010d.a(x509Certificate));
                                sb.append("\n              |    DN: ");
                                Principal subjectDN = x509Certificate.getSubjectDN();
                                d.c(subjectDN, "cert.subjectDN");
                                sb.append(subjectDN.getName());
                                sb.append("\n              |    subjectAltNames: ");
                                e.j0.m.d dVar = e.j0.m.d.f3370a;
                                d.d(x509Certificate, "certificate");
                                List<String> b2 = dVar.b(x509Certificate, 7);
                                List<String> b3 = dVar.b(x509Certificate, 2);
                                d.d(b2, "$this$plus");
                                d.d(b3, "elements");
                                ArrayList arrayList = new ArrayList(b3.size() + b2.size());
                                arrayList.addAll(b2);
                                arrayList.addAll(b3);
                                sb.append(arrayList);
                                sb.append("\n              ");
                                throw new SSLPeerUnverifiedException(e.y(sb.toString(), null, 1));
                            }
                            throw new SSLPeerUnverifiedException("Hostname " + aVar2.f2948a.f3410e + " not verified (no certificates)");
                        }
                        e.g gVar = aVar2.h;
                        d.b(gVar);
                        this.f3113d = new v(a3.f3399b, a3.f3400c, a3.f3401d, new g(gVar, a3, aVar2));
                        gVar.a(aVar2.f2948a.f3410e, new h(this));
                        if (a2.f3376b) {
                            h.a aVar4 = h.f3345c;
                            str = h.f3343a.f(sSLSocket);
                        } else {
                            str = null;
                        }
                        this.f3112c = sSLSocket;
                        this.f3116g = b.b.a.a.a.g(b.b.a.a.a.S(sSLSocket));
                        this.h = b.b.a.a.a.f(b.b.a.a.a.R(sSLSocket));
                        if (str != null) {
                            d.d(str, "protocol");
                            b0Var3 = b0.HTTP_1_0;
                            if (!d.a(str, "http/1.0")) {
                                if (!d.a(str, "http/1.1")) {
                                    if (d.a(str, "h2_prior_knowledge")) {
                                        b0Var3 = b0Var2;
                                    } else if (d.a(str, "h2")) {
                                        b0Var3 = b0Var;
                                    } else {
                                        b0Var3 = b0.SPDY_3;
                                        if (!d.a(str, "spdy/3.1")) {
                                            b0Var3 = b0.QUIC;
                                            if (!d.a(str, "quic")) {
                                                throw new IOException("Unexpected protocol: " + str);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        this.f3114e = b0Var3;
                        h.a aVar5 = h.f3345c;
                        h.f3343a.a(sSLSocket);
                        d.d(fVar, "call");
                        if (this.f3114e == b0Var) {
                            m(i);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (sSLSocket != null) {
                            h.a aVar6 = h.f3345c;
                            h.f3343a.a(sSLSocket);
                        }
                        if (sSLSocket != null) {
                            c.d(sSLSocket);
                        }
                        throw th;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                }
            } catch (Throwable th3) {
                th = th3;
                sSLSocket = null;
            }
        } else if (aVar.f2949b.contains(b0Var2)) {
            this.f3112c = this.f3111b;
            this.f3114e = b0Var2;
            m(i);
        } else {
            this.f3112c = this.f3111b;
            this.f3114e = b0Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d7, code lost:
        if (r8 == false) goto L_0x00db;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(e.a r7, java.util.List<e.h0> r8) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.i.h(e.a, java.util.List):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        if (r0 >= r2.s) goto L_0x0039;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i(boolean r10) {
        /*
            r9 = this;
            byte[] r0 = e.j0.c.f3038a
            long r0 = java.lang.System.nanoTime()
            java.net.Socket r2 = r9.f3111b
            d.j.b.d.b(r2)
            java.net.Socket r3 = r9.f3112c
            d.j.b.d.b(r3)
            f.g r4 = r9.f3116g
            d.j.b.d.b(r4)
            boolean r2 = r2.isClosed()
            r5 = 0
            if (r2 != 0) goto L_0x0086
            boolean r2 = r3.isClosed()
            if (r2 != 0) goto L_0x0086
            boolean r2 = r3.isInputShutdown()
            if (r2 != 0) goto L_0x0086
            boolean r2 = r3.isOutputShutdown()
            if (r2 == 0) goto L_0x002f
            goto L_0x0086
        L_0x002f:
            e.j0.j.f r2 = r9.f3115f
            r6 = 1
            if (r2 == 0) goto L_0x0050
            monitor-enter(r2)
            boolean r10 = r2.h     // Catch: all -> 0x004d
            if (r10 == 0) goto L_0x003b
        L_0x0039:
            monitor-exit(r2)
            goto L_0x004c
        L_0x003b:
            long r3 = r2.q     // Catch: all -> 0x004d
            long r7 = r2.p     // Catch: all -> 0x004d
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 >= 0) goto L_0x004a
            long r3 = r2.s     // Catch: all -> 0x004d
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 < 0) goto L_0x004a
            goto L_0x0039
        L_0x004a:
            monitor-exit(r2)
            r5 = 1
        L_0x004c:
            return r5
        L_0x004d:
            r10 = move-exception
            monitor-exit(r2)
            throw r10
        L_0x0050:
            monitor-enter(r9)
            long r7 = r9.p     // Catch: all -> 0x0083
            long r0 = r0 - r7
            monitor-exit(r9)
            r7 = 10000000000(0x2540be400, double:4.9406564584E-314)
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 < 0) goto L_0x0082
            if (r10 == 0) goto L_0x0082
            java.lang.String r10 = "$this$isHealthy"
            d.j.b.d.d(r3, r10)
            java.lang.String r10 = "source"
            d.j.b.d.d(r4, r10)
            int r10 = r3.getSoTimeout()     // Catch: SocketTimeoutException -> 0x0080, IOException -> 0x0081
            r3.setSoTimeout(r6)     // Catch: all -> 0x007b
            boolean r0 = r4.r()     // Catch: all -> 0x007b
            r0 = r0 ^ r6
            r3.setSoTimeout(r10)     // Catch: SocketTimeoutException -> 0x0080, IOException -> 0x0081
            r5 = r0
            goto L_0x0081
        L_0x007b:
            r0 = move-exception
            r3.setSoTimeout(r10)     // Catch: SocketTimeoutException -> 0x0080, IOException -> 0x0081
            throw r0     // Catch: SocketTimeoutException -> 0x0080, IOException -> 0x0081
        L_0x0080:
            r5 = 1
        L_0x0081:
            return r5
        L_0x0082:
            return r6
        L_0x0083:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        L_0x0086:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.g.i.i(boolean):boolean");
    }

    public final boolean j() {
        return this.f3115f != null;
    }

    public final e.j0.h.d k(a0 a0Var, e.j0.h.g gVar) {
        d.d(a0Var, "client");
        d.d(gVar, "chain");
        Socket socket = this.f3112c;
        d.b(socket);
        g gVar2 = this.f3116g;
        d.b(gVar2);
        f.f fVar = this.h;
        d.b(fVar);
        f fVar2 = this.f3115f;
        if (fVar2 != null) {
            return new e.j0.j.m(a0Var, this, gVar, fVar2);
        }
        socket.setSoTimeout(gVar.h);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        gVar2.b().g(gVar.h, timeUnit);
        fVar.b().g(gVar.i, timeUnit);
        return new e.j0.i.b(a0Var, this, gVar2, fVar);
    }

    public final synchronized void l() {
        this.i = true;
    }

    public final void m(int i) {
        StringBuilder sb;
        Socket socket = this.f3112c;
        d.b(socket);
        g gVar = this.f3116g;
        d.b(gVar);
        f.f fVar = this.h;
        d.b(fVar);
        socket.setSoTimeout(0);
        e.j0.f.d dVar = e.j0.f.d.h;
        f.b bVar = new f.b(true, dVar);
        String str = this.q.f3017a.f2948a.f3410e;
        d.d(socket, "socket");
        d.d(str, "peerName");
        d.d(gVar, "source");
        d.d(fVar, "sink");
        bVar.f3223a = socket;
        if (bVar.h) {
            sb = new StringBuilder();
            sb.append(c.f3044g);
            sb.append(' ');
        } else {
            sb = b.a.a.a.a.i("MockWebServer ");
        }
        sb.append(str);
        bVar.f3224b = sb.toString();
        bVar.f3225c = gVar;
        bVar.f3226d = fVar;
        d.d(this, "listener");
        bVar.f3227e = this;
        bVar.f3229g = i;
        f fVar2 = new f(bVar);
        this.f3115f = fVar2;
        f fVar3 = f.E;
        t tVar = f.D;
        this.n = (tVar.f3312a & 16) != 0 ? tVar.f3313b[4] : Integer.MAX_VALUE;
        d.d(dVar, "taskRunner");
        p pVar = fVar2.A;
        synchronized (pVar) {
            if (pVar.f3300d) {
                throw new IOException("closed");
            } else if (pVar.f3303g) {
                Logger logger = p.h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(c.h(">> CONNECTION " + e.j0.j.e.f3210a.d(), new Object[0]));
                }
                pVar.f3302f.e(e.j0.j.e.f3210a);
                pVar.f3302f.flush();
            }
        }
        p pVar2 = fVar2.A;
        t tVar2 = fVar2.t;
        synchronized (pVar2) {
            d.d(tVar2, "settings");
            if (!pVar2.f3300d) {
                pVar2.A(0, Integer.bitCount(tVar2.f3312a) * 6, 4, 0);
                int i2 = 0;
                while (i2 < 10) {
                    if (((1 << i2) & tVar2.f3312a) != 0) {
                        pVar2.f3302f.l(i2 != 4 ? i2 != 7 ? i2 : 4 : 3);
                        pVar2.f3302f.n(tVar2.f3313b[i2]);
                    }
                    i2++;
                }
                pVar2.f3302f.flush();
            } else {
                throw new IOException("closed");
            }
        }
        int a2 = fVar2.t.a();
        if (a2 != 65535) {
            fVar2.A.F(0, a2 - 65535);
        }
        e.j0.f.c f2 = dVar.f();
        String str2 = fVar2.f3218e;
        f2.c(new e.j0.f.b(fVar2.B, str2, true, str2, true), 0L);
    }

    public String toString() {
        Object obj;
        StringBuilder i = b.a.a.a.a.i("Connection{");
        i.append(this.q.f3017a.f2948a.f3410e);
        i.append(':');
        i.append(this.q.f3017a.f2948a.f3411f);
        i.append(',');
        i.append(" proxy=");
        i.append(this.q.f3018b);
        i.append(" hostAddress=");
        i.append(this.q.f3019c);
        i.append(" cipherSuite=");
        v vVar = this.f3113d;
        if (vVar == null || (obj = vVar.f3400c) == null) {
            obj = "none";
        }
        i.append(obj);
        i.append(" protocol=");
        i.append(this.f3114e);
        i.append('}');
        return i.toString();
    }
}
