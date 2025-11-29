package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11886g;
import com.squareup.okhttp.internal.p331a.AbstractC11861o;
import com.squareup.okhttp.internal.p331a.C11839d;
import com.squareup.okhttp.internal.p331a.C11849f;
import com.squareup.okhttp.internal.p331a.C11852h;
import com.squareup.okhttp.internal.p331a.C11853i;
import com.squareup.okhttp.internal.p331a.C11858m;
import com.squareup.okhttp.internal.spdy.C11920m;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.URL;
import javax.net.ssl.SSLSocket;

/* renamed from: com.squareup.okhttp.h */
/* loaded from: classes5.dex */
public final class C11826h {

    /* renamed from: a */
    private final C11827i f40151a;

    /* renamed from: b */
    private final C11962w f40152b;

    /* renamed from: c */
    private Socket f40153c;

    /* renamed from: e */
    private C11839d f40155e;

    /* renamed from: f */
    private C11920m f40156f;

    /* renamed from: h */
    private long f40158h;

    /* renamed from: i */
    private C11941m f40159i;

    /* renamed from: j */
    private int f40160j;

    /* renamed from: k */
    private Object f40161k;

    /* renamed from: d */
    private boolean f40154d = false;

    /* renamed from: g */
    private Protocol f40157g = Protocol.HTTP_1_1;

    public C11826h(C11827i iVar, C11962w wVar) {
        this.f40151a = iVar;
        this.f40152b = wVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Object m32688a() {
        Object obj;
        synchronized (this.f40151a) {
            obj = this.f40161k;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32681a(Object obj) {
        if (!m32668l()) {
            synchronized (this.f40151a) {
                if (this.f40161k == null) {
                    this.f40161k = obj;
                } else {
                    throw new IllegalStateException("Connection already has an owner!");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m32680b() {
        synchronized (this.f40151a) {
            if (this.f40161k == null) {
                return false;
            }
            this.f40161k = null;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32678b(Object obj) throws IOException {
        if (!m32668l()) {
            synchronized (this.f40151a) {
                if (this.f40161k == obj) {
                    this.f40161k = null;
                    this.f40153c.close();
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32686a(int i, int i2, int i3, C11952s sVar) throws IOException {
        if (!this.f40154d) {
            if (this.f40152b.f40721b.type() != Proxy.Type.HTTP) {
                this.f40153c = new Socket(this.f40152b.f40721b);
            } else {
                this.f40153c = this.f40152b.f40720a.f40090d.createSocket();
            }
            this.f40153c.setSoTimeout(i2);
            C11886g.m32386a().mo32379a(this.f40153c, this.f40152b.f40722c, i);
            if (this.f40152b.f40720a.f40091e != null) {
                m32682a(sVar, i2, i3);
            } else {
                this.f40155e = new C11839d(this.f40151a, this, this.f40153c);
            }
            this.f40154d = true;
            return;
        }
        throw new IllegalStateException("already connected");
    }

    /* renamed from: a */
    private void m32682a(C11952s sVar, int i, int i2) throws IOException {
        String a;
        C11886g a2 = C11886g.m32386a();
        if (sVar != null) {
            m32679b(sVar, i, i2);
        }
        this.f40153c = this.f40152b.f40720a.f40091e.createSocket(this.f40153c, this.f40152b.f40720a.f40088b, this.f40152b.f40720a.f40089c, true);
        SSLSocket sSLSocket = (SSLSocket) this.f40153c;
        a2.mo32378a(sSLSocket, this.f40152b.f40720a.f40088b, this.f40152b.f40723d);
        boolean e = this.f40152b.m31877e();
        if (e) {
            a2.mo32375a(sSLSocket, this.f40152b.f40720a.f40094h);
        }
        sSLSocket.startHandshake();
        if (this.f40152b.f40720a.f40092f.verify(this.f40152b.f40720a.f40088b, sSLSocket.getSession())) {
            this.f40159i = C11941m.m32085a(sSLSocket.getSession());
            if (e && (a = a2.mo32376a(sSLSocket)) != null) {
                this.f40157g = Protocol.get(a);
            }
            if (this.f40157g == Protocol.SPDY_3 || this.f40157g == Protocol.HTTP_2) {
                sSLSocket.setSoTimeout(0);
                this.f40156f = new C11920m.C11928a(this.f40152b.f40720a.m32759a(), true, this.f40153c).m32167a(this.f40157g).m32168a();
                this.f40156f.m32173g();
                return;
            }
            this.f40155e = new C11839d(this.f40151a, this, this.f40153c);
            return;
        }
        throw new IOException("Hostname '" + this.f40152b.f40720a.f40088b + "' was not verified");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m32677c() {
        return this.f40154d;
    }

    /* renamed from: d */
    public C11962w m32676d() {
        return this.f40152b;
    }

    /* renamed from: e */
    public Socket m32675e() {
        return this.f40153c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m32674f() {
        return !this.f40153c.isClosed() && !this.f40153c.isInputShutdown() && !this.f40153c.isOutputShutdown();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m32673g() {
        C11839d dVar = this.f40155e;
        if (dVar != null) {
            return dVar.m32604f();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m32672h() {
        if (this.f40156f == null) {
            this.f40158h = System.nanoTime();
            return;
        }
        throw new IllegalStateException("spdyConnection != null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m32671i() {
        C11920m mVar = this.f40156f;
        return mVar == null || mVar.m32185c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32685a(long j) {
        return m32670j() < System.nanoTime() - j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public long m32670j() {
        C11920m mVar = this.f40156f;
        return mVar == null ? this.f40158h : mVar.m32180d();
    }

    /* renamed from: k */
    public C11941m m32669k() {
        return this.f40159i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC11861o m32683a(C11849f fVar) throws IOException {
        C11920m mVar = this.f40156f;
        return mVar != null ? new C11858m(fVar, mVar) : new C11852h(fVar, this.f40155e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean m32668l() {
        return this.f40156f != null;
    }

    /* renamed from: m */
    public Protocol m32667m() {
        return this.f40157g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32684a(Protocol protocol) {
        if (protocol != null) {
            this.f40157g = protocol;
            return;
        }
        throw new IllegalArgumentException("protocol == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32687a(int i, int i2) throws IOException {
        if (!this.f40154d) {
            throw new IllegalStateException("setTimeouts - not connected");
        } else if (this.f40155e != null) {
            this.f40153c.setSoTimeout(i);
            this.f40155e.m32625a(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m32666n() {
        this.f40160j++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int m32665o() {
        return this.f40160j;
    }

    /* renamed from: b */
    private void m32679b(C11952s sVar, int i, int i2) throws IOException {
        C11839d dVar = new C11839d(this.f40151a, this, this.f40153c);
        dVar.m32625a(i, i2);
        URL a = sVar.m31988a();
        String str = "CONNECT " + a.getHost() + C16737c.f52579I + a.getPort() + " HTTP/1.1";
        do {
            dVar.m32619a(sVar.m31978e(), str);
            dVar.m32608d();
            C11958u a2 = dVar.m32602g().m31910a(sVar).m31915a();
            dVar.m32600i();
            int c = a2.m31936c();
            if (c != 200) {
                if (c == 407) {
                    sVar = C11853i.m32555a(this.f40152b.f40720a.f40093g, a2, this.f40152b.f40721b);
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a2.m31936c());
                }
            } else if (dVar.m32606e() > 0) {
                throw new IOException("TLS tunnel buffered too many bytes!");
            } else {
                return;
            }
        } while (sVar != null);
        throw new IOException("Failed to authenticate with proxy");
    }
}
