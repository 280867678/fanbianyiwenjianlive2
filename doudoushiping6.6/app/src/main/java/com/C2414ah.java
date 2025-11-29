package com;

import arm.el;
import arm.uj;
import com.xiaomi.mipush.sdk.C16737c;
import io.reactivex.annotations.AbstractC17760g;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.jetty.http.C20552k;

/* compiled from: ۢۖۖۢۢۢۢۖۢۖۖۢۢۖۢۖۢۖۖۢۢۢۢۖۖۖۢۖۖۢ */
/* renamed from: com.ah */
/* loaded from: classes6.dex */
public final class C2414ah extends AbstractC2413ag {

    /* renamed from: b */
    public final C8586oT f4539b;

    /* renamed from: c */
    public final C8062lf f4540c;

    /* renamed from: d */
    public Socket f4541d;

    /* renamed from: e */
    public Socket f4542e;

    /* renamed from: f */
    public C3487bb f4543f;

    /* renamed from: g */
    public EnumC5155fm f4544g;

    /* renamed from: h */
    public C11388qU f4545h;

    /* renamed from: i */
    public AbstractC2609al f4546i;

    /* renamed from: j */
    public AbstractC7633hz f4547j;

    /* renamed from: k */
    public boolean f4548k;

    /* renamed from: l */
    public int f4549l;

    /* renamed from: m */
    public int f4550m = 1;

    /* renamed from: n */
    public final List<Reference<el>> f4551n = new ArrayList();

    /* renamed from: o */
    public long f4552o = Long.MAX_VALUE;

    public C2414ah(C8586oT oTVar, C8062lf lfVar) {
        this.f4539b = oTVar;
        this.f4540c = lfVar;
    }

    /* renamed from: a */
    public void m67771a(int i, int i2, int i3, boolean z) {
        boolean z2;
        if (this.f4544g == null) {
            List<uj> list = this.f4540c.f26228a.f25486f;
            C12070tM tMVar = new C12070tM(list);
            if (this.f4540c.f26228a.f25489i == null) {
                if (list.contains(C11402qi.f39038g)) {
                    String str = this.f4540c.f26228a.f25481a.f13106d;
                    if (!C7631hx.f25459a.mo44263b(str)) {
                        throw new C3967ch(new UnknownServiceException("CLEARTEXT communication to " + str + " not permitted by network security policy"));
                    }
                } else {
                    throw new C3967ch(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
                }
            }
            C3967ch chVar = null;
            do {
                boolean z3 = true;
                z2 = false;
                try {
                    C8062lf lfVar = this.f4540c;
                    if (lfVar.f26228a.f25489i != null && lfVar.f26229b.type() == Proxy.Type.HTTP) {
                        m67772a(i, i2, i3);
                    } else {
                        m67773a(i, i2);
                    }
                    m67766a(tMVar);
                    if (this.f4545h != null) {
                        synchronized (this.f4539b) {
                            this.f4550m = this.f4545h.m33689k();
                        }
                        return;
                    }
                    return;
                } catch (IOException e) {
                    C8600oh.m42071a(this.f4542e);
                    C8600oh.m42071a(this.f4541d);
                    this.f4542e = null;
                    this.f4541d = null;
                    this.f4546i = null;
                    this.f4547j = null;
                    this.f4543f = null;
                    this.f4544g = null;
                    this.f4545h = null;
                    if (chVar == null) {
                        chVar = new C3967ch(e);
                    } else {
                        chVar.addConnectException(e);
                    }
                    if (!z) {
                        break;
                    }
                    tMVar.f40987d = true;
                    if (tMVar.f40986c) {
                        if (e instanceof ProtocolException) {
                            continue;
                        } else if (e instanceof InterruptedIOException) {
                            continue;
                        } else {
                            boolean z4 = e instanceof SSLHandshakeException;
                            if (z4 && (e.getCause() instanceof CertificateException)) {
                                continue;
                            } else if (e instanceof SSLPeerUnverifiedException) {
                                continue;
                            } else {
                                if (!z4 && !(e instanceof SSLProtocolException)) {
                                    z3 = false;
                                }
                                z2 = z3;
                                continue;
                            }
                        }
                    }
                    if (!z2) {
                    }
                    throw chVar;
                }
            } while (!z2);
            throw chVar;
        }
        throw new IllegalStateException("already connected");
    }

    @Override // com.AbstractC2413ag
    /* renamed from: a */
    public void mo33707a(C3994co coVar) {
        coVar.m57169a(EnumC8090mG.REFUSED_STREAM);
    }

    @Override // com.AbstractC2413ag
    /* renamed from: a */
    public void mo67767a(C11388qU qUVar) {
        synchronized (this.f4539b) {
            this.f4550m = qUVar.m33689k();
        }
    }

    /* renamed from: a */
    public boolean m67774a() {
        return this.f4545h != null;
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("Connection{");
        a.append(this.f4540c.f26228a.f25481a.f13106d);
        a.append(C16737c.f52579I);
        a.append(this.f4540c.f26228a.f25481a.f13107e);
        a.append(", proxy=");
        a.append(this.f4540c.f26229b);
        a.append(" hostAddress=");
        a.append(this.f4540c.f26230c);
        a.append(" cipherSuite=");
        C3487bb bbVar = this.f4543f;
        a.append(bbVar != null ? bbVar.f10392b : AbstractC17760g.f56392a);
        a.append(" protocol=");
        a.append(this.f4544g);
        a.append('}');
        return a.toString();
    }

    /* renamed from: a */
    public final void m67773a(int i, int i2) {
        C8062lf lfVar = this.f4540c;
        Proxy proxy = lfVar.f26229b;
        Socket createSocket = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? lfVar.f26228a.f25483c.createSocket() : new Socket(proxy);
        this.f4541d = createSocket;
        createSocket.setSoTimeout(i2);
        try {
            C7631hx.f25459a.mo44265a(this.f4541d, this.f4540c.f26230c, i);
            this.f4546i = new C7699is(C5200ge.m52353b(this.f4541d));
            this.f4547j = new C7549hA(C5200ge.m52354a(this.f4541d));
        } catch (ConnectException e) {
            StringBuilder a = C7565hQ.m44562a("Failed to connect to ");
            a.append(this.f4540c.f26230c);
            ConnectException connectException = new ConnectException(a.toString());
            connectException.initCause(e);
            throw connectException;
        }
    }

    /* renamed from: a */
    public final void m67772a(int i, int i2, int i3) {
        C5176gG gGVar = new C5176gG();
        gGVar.m52386a(this.f4540c.f26228a.f25481a);
        gGVar.m52383a("Host", C8600oh.m42081a(this.f4540c.f26228a.f25481a, true));
        gGVar.m52383a(C20552k.f63615e, C20552k.f63461J);
        gGVar.m52383a("User-Agent", "okhttp/3.7.0");
        C5177gH a = gGVar.m52387a();
        C4490dd ddVar = a.f15409a;
        m67773a(i, i2);
        String str = "CONNECT " + C8600oh.m42081a(ddVar, true) + " HTTP/1.1";
        C8070ln lnVar = new C8070ln(null, null, this.f4546i, this.f4547j);
        this.f4546i.mo26143b().mo43465a(i2, TimeUnit.MILLISECONDS);
        this.f4547j.mo33664b().mo43465a(i3, TimeUnit.MILLISECONDS);
        lnVar.m43516a(a.f15411c, str);
        lnVar.f26252d.flush();
        C7734ja a2 = lnVar.mo33666a(false);
        a2.f25672a = a;
        C7952jb a3 = a2.m44007a();
        long a4 = C7609ht.m44341a(a3);
        if (a4 == -1) {
            a4 = 0;
        }
        AbstractC2608ak a5 = lnVar.m43517a(a4);
        C8600oh.m42066b(a5, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        ((C8068ll) a5).close();
        int i4 = a3.f25985c;
        if (i4 != 200) {
            if (i4 != 407) {
                StringBuilder a6 = C7565hQ.m44562a("Unexpected response code for CONNECT: ");
                a6.append(a3.f25985c);
                throw new IOException(a6.toString());
            } else if (((C7717jJ) this.f4540c.f26228a.f25484d) != null) {
                throw new IOException("Failed to authenticate with proxy");
            } else {
                throw null;
            }
        } else if (!this.f4546i.mo26155a().mo26130g() || !this.f4547j.mo44262a().mo26130g()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* renamed from: a */
    public final void m67766a(C12070tM tMVar) {
        Throwable th;
        SSLSocket sSLSocket;
        AssertionError e;
        int a;
        C7660iZ iZVar = this.f4540c.f26228a;
        SSLSocketFactory sSLSocketFactory = iZVar.f25489i;
        if (sSLSocketFactory == null) {
            this.f4544g = EnumC5155fm.HTTP_1_1;
            this.f4542e = this.f4541d;
            return;
        }
        String str = null;
        try {
            try {
                sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(this.f4541d, iZVar.f25481a.f13106d, iZVar.f25481a.f13107e, true);
            } catch (AssertionError e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket = null;
        }
        try {
            C11402qi a2 = tMVar.m31478a(sSLSocket);
            if (a2.f39040b) {
                C7631hx.f25459a.mo43709a(sSLSocket, iZVar.f25481a.f13106d, iZVar.f25485e);
            }
            sSLSocket.startHandshake();
            C3487bb a3 = C3487bb.m60329a(sSLSocket.getSession());
            if (iZVar.f25490j.verify(iZVar.f25481a.f13106d, sSLSocket.getSession())) {
                iZVar.f25491k.m42140a(iZVar.f25481a.f13106d, a3.f10393c);
                if (a2.f39040b) {
                    str = C7631hx.f25459a.mo43708b(sSLSocket);
                }
                this.f4542e = sSLSocket;
                this.f4546i = new C7699is(C5200ge.m52353b(sSLSocket));
                this.f4547j = new C7549hA(C5200ge.m52354a(this.f4542e));
                this.f4543f = a3;
                this.f4544g = str != null ? EnumC5155fm.get(str) : EnumC5155fm.HTTP_1_1;
                C7631hx.f25459a.mo43710a(sSLSocket);
                if (this.f4544g == EnumC5155fm.HTTP_2) {
                    this.f4542e.setSoTimeout(0);
                    C11383qP qPVar = new C11383qP(true);
                    Socket socket = this.f4542e;
                    String str2 = this.f4540c.f26228a.f25481a.f13106d;
                    AbstractC2609al alVar = this.f4546i;
                    AbstractC7633hz hzVar = this.f4547j;
                    qPVar.f38958a = socket;
                    qPVar.f38959b = str2;
                    qPVar.f38960c = alVar;
                    qPVar.f38961d = hzVar;
                    qPVar.f38962e = this;
                    C11388qU qUVar = new C11388qU(qPVar);
                    this.f4545h = qUVar;
                    qUVar.f38987q.m55544j();
                    qUVar.f38987q.m55546b(qUVar.f38983m);
                    if (qUVar.f38983m.m52361a() != 65535) {
                        qUVar.f38987q.m55554a(0, a - 65535);
                    }
                    new Thread(qUVar.f38988r).start();
                    return;
                }
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) a3.f10393c.get(0);
            throw new SSLPeerUnverifiedException("Hostname " + iZVar.f25481a.f13106d + " not verified:\n    certificate: " + C8563nx.m42139a(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + C8604ol.m42045a(x509Certificate));
        } catch (AssertionError e3) {
            e = e3;
            if (C8600oh.m42079a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            if (sSLSocket != null) {
                C7631hx.f25459a.mo43710a(sSLSocket);
            }
            C8600oh.m42071a((Socket) sSLSocket);
            throw th;
        }
    }

    /* renamed from: a */
    public boolean m67768a(C7660iZ iZVar, C8062lf lfVar) {
        if (this.f4551n.size() >= this.f4550m || this.f4548k) {
            return false;
        }
        AbstractC4656ey eyVar = AbstractC4656ey.f13552a;
        C7660iZ iZVar2 = this.f4540c.f26228a;
        if (((C4657ez) eyVar) == null) {
            throw null;
        } else if (!iZVar2.m44227a(iZVar)) {
            return false;
        } else {
            if (iZVar.f25481a.f13106d.equals(this.f4540c.f26228a.f25481a.f13106d)) {
                return true;
            }
            if (this.f4545h == null || lfVar == null || lfVar.f26229b.type() != Proxy.Type.DIRECT || this.f4540c.f26229b.type() != Proxy.Type.DIRECT || !this.f4540c.f26230c.equals(lfVar.f26230c) || lfVar.f26228a.f25490j != C8604ol.f27745a || !m67770a(iZVar.f25481a)) {
                return false;
            }
            try {
                iZVar.f25491k.m42140a(iZVar.f25481a.f13106d, this.f4543f.f10393c);
                return true;
            } catch (SSLPeerUnverifiedException unused) {
                return false;
            }
        }
    }

    /* renamed from: a */
    public AbstractC5197gb m67769a(C4547eA eAVar, C4377dQ dQVar) {
        if (this.f4545h != null) {
            return new C11405ql(eAVar, dQVar, this.f4545h);
        }
        this.f4542e.setSoTimeout(eAVar.f13246y);
        this.f4546i.mo26143b().mo43465a(eAVar.f13246y, TimeUnit.MILLISECONDS);
        this.f4547j.mo33664b().mo43465a(eAVar.f13247z, TimeUnit.MILLISECONDS);
        return new C8070ln(eAVar, dQVar, this.f4546i, this.f4547j);
    }

    /* renamed from: a */
    public boolean m67770a(C4490dd ddVar) {
        int i = ddVar.f13107e;
        C4490dd ddVar2 = this.f4540c.f26228a.f25481a;
        if (i != ddVar2.f13107e) {
            return false;
        }
        if (ddVar.f13106d.equals(ddVar2.f13106d)) {
            return true;
        }
        C3487bb bbVar = this.f4543f;
        return bbVar != null && C8604ol.f27745a.m42046a(ddVar.f13106d, (X509Certificate) bbVar.f10393c.get(0));
    }
}
