package e.j0.h;

import d.g.h;
import d.j.b.d;
import e.a;
import e.a0;
import e.b0;
import e.c0;
import e.d0;
import e.e0;
import e.g;
import e.g0;
import e.h0;
import e.j0.g.c;
import e.j0.g.e;
import e.j0.g.j;
import e.j0.g.l;
import e.j0.g.m;
import e.v;
import e.w;
import e.x;
import e.y;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class i implements y {

    /* renamed from: a  reason: collision with root package name */
    public final a0 f3152a;

    public i(a0 a0Var) {
        d.d(a0Var, "client");
        this.f3152a = a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.y
    public e0 a(y.a aVar) {
        Throwable th;
        int i;
        h hVar;
        Throwable th2;
        i iVar;
        e0 b2;
        c cVar;
        i iVar2;
        g gVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory;
        e eVar = this;
        d.d(aVar, "chain");
        g gVar2 = (g) aVar;
        c0 c0Var = gVar2.f3147f;
        e eVar2 = gVar2.f3143b;
        boolean z = true;
        h hVar2 = h.f2897b;
        int i2 = 0;
        e0 e0Var = null;
        c0 c0Var2 = c0Var;
        boolean z2 = true;
        while (true) {
            eVar2.getClass();
            d.d(c0Var2, "request");
            if (eVar2.j == null) {
                synchronized (eVar2) {
                    try {
                        try {
                            if (!(eVar2.l ^ z)) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                            } else if (!(eVar2.k ^ z)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        eVar = eVar2;
                    }
                }
                if (z2) {
                    j jVar = eVar2.f3099b;
                    x xVar = c0Var2.f2976b;
                    if (xVar.f3406a) {
                        a0 a0Var = eVar2.q;
                        SSLSocketFactory sSLSocketFactory2 = a0Var.p;
                        if (sSLSocketFactory2 != null) {
                            HostnameVerifier hostnameVerifier2 = a0Var.t;
                            gVar = a0Var.u;
                            sSLSocketFactory = sSLSocketFactory2;
                            hostnameVerifier = hostnameVerifier2;
                        } else {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                    } else {
                        sSLSocketFactory = null;
                        hostnameVerifier = null;
                        gVar = null;
                    }
                    String str = xVar.f3410e;
                    int i3 = xVar.f3411f;
                    a0 a0Var2 = eVar2.q;
                    hVar = hVar2;
                    i = i2;
                    a aVar2 = r15;
                    a aVar3 = new a(str, i3, a0Var2.l, a0Var2.o, sSLSocketFactory, hostnameVerifier, gVar, a0Var2.n, null, a0Var2.s, a0Var2.r, a0Var2.m);
                    eVar2.f3104g = new e.j0.g.d(jVar, aVar2, eVar2, eVar2.f3100c);
                    eVar2 = aVar2;
                } else {
                    hVar = hVar2;
                    i = i2;
                    eVar2 = eVar;
                }
                try {
                    if (!eVar2.n) {
                        try {
                            b2 = gVar2.b(c0Var2);
                            if (e0Var != null) {
                                try {
                                    d.d(b2, "response");
                                    c0 c0Var3 = b2.f2993b;
                                    b0 b0Var = b2.f2994c;
                                    int i4 = b2.f2996e;
                                    String str2 = b2.f2995d;
                                    v vVar = b2.f2997f;
                                    w.a c2 = b2.f2998g.c();
                                    g0 g0Var = b2.h;
                                    e0 e0Var2 = b2.i;
                                    e0 e0Var3 = b2.j;
                                    long j = b2.l;
                                    eVar2 = eVar2;
                                    try {
                                        long j2 = b2.m;
                                        c cVar2 = b2.n;
                                        gVar2 = gVar2;
                                        d.d(e0Var, "response");
                                        c0 c0Var4 = e0Var.f2993b;
                                        b0 b0Var2 = e0Var.f2994c;
                                        int i5 = e0Var.f2996e;
                                        String str3 = e0Var.f2995d;
                                        v vVar2 = e0Var.f2997f;
                                        w.a c3 = e0Var.f2998g.c();
                                        e0 e0Var4 = e0Var.i;
                                        e0 e0Var5 = e0Var.j;
                                        e0 e0Var6 = e0Var.k;
                                        long j3 = e0Var.l;
                                        long j4 = e0Var.m;
                                        c cVar3 = e0Var.n;
                                        if (!(i5 >= 0)) {
                                            throw new IllegalStateException(("code < 0: " + i5).toString());
                                        } else if (c0Var4 == null) {
                                            throw new IllegalStateException("request == null".toString());
                                        } else if (b0Var2 == null) {
                                            throw new IllegalStateException("protocol == null".toString());
                                        } else if (str3 != null) {
                                            e0 e0Var7 = new e0(c0Var4, b0Var2, str3, i5, vVar2, c3.b(), null, e0Var4, e0Var5, e0Var6, j3, j4, cVar3);
                                            if (e0Var7.h == null) {
                                                if (!(i4 >= 0)) {
                                                    throw new IllegalStateException(("code < 0: " + i4).toString());
                                                } else if (c0Var3 == null) {
                                                    throw new IllegalStateException("request == null".toString());
                                                } else if (b0Var == null) {
                                                    throw new IllegalStateException("protocol == null".toString());
                                                } else if (str2 != null) {
                                                    b2 = new e0(c0Var3, b0Var, str2, i4, vVar, c2.b(), g0Var, e0Var2, e0Var3, e0Var7, j, j2, cVar2);
                                                } else {
                                                    throw new IllegalStateException("message == null".toString());
                                                }
                                            } else {
                                                throw new IllegalArgumentException("priorResponse.body != null".toString());
                                            }
                                        } else {
                                            throw new IllegalStateException("message == null".toString());
                                        }
                                    } catch (Throwable th5) {
                                        th2 = th5;
                                        eVar2.e(true);
                                        throw th2;
                                    }
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    eVar2 = eVar2;
                                }
                            } else {
                                gVar2 = gVar2;
                                eVar2 = eVar2;
                            }
                            try {
                                cVar = eVar2.j;
                                iVar2 = this;
                            } catch (Throwable th7) {
                                th2 = th7;
                                eVar2.e(true);
                                throw th2;
                            }
                        } catch (l e2) {
                            eVar2 = eVar2;
                            iVar = this;
                            if (iVar.c(e2.f3124b, eVar2, c0Var2, false)) {
                                IOException iOException = e2.f3125c;
                                d.d(hVar, "$this$plus");
                                ArrayList arrayList = new ArrayList(hVar.size() + 1);
                                arrayList.addAll(hVar);
                                arrayList.add(iOException);
                                eVar2.e(true);
                                hVar2 = arrayList;
                                gVar2 = gVar2;
                                i2 = i;
                                z2 = false;
                            } else {
                                IOException iOException2 = e2.f3125c;
                                e.j0.c.z(iOException2, hVar);
                                throw iOException2;
                            }
                        } catch (IOException e3) {
                            gVar2 = gVar2;
                            eVar2 = eVar2;
                            i iVar3 = this;
                            if (iVar3.c(e3, eVar2, c0Var2, !(e3 instanceof e.j0.j.a))) {
                                d.d(hVar, "$this$plus");
                                ArrayList arrayList2 = new ArrayList(hVar.size() + 1);
                                arrayList2.addAll(hVar);
                                arrayList2.add(e3);
                                eVar2.e(true);
                                hVar2 = arrayList2;
                                i2 = i;
                                z2 = false;
                                iVar = iVar3;
                            } else {
                                e.j0.c.z(e3, hVar);
                                throw e3;
                            }
                        }
                        try {
                            c0Var2 = iVar2.b(b2, cVar);
                            if (c0Var2 == null) {
                                if (cVar != null && cVar.f3075a) {
                                    if (!eVar2.i) {
                                        eVar2.i = true;
                                        eVar2.f3101d.i();
                                    } else {
                                        throw new IllegalStateException("Check failed.".toString());
                                    }
                                }
                                eVar2.e(false);
                                return b2;
                            }
                            g0 g0Var2 = b2.h;
                            if (g0Var2 != null) {
                                e.j0.c.c(g0Var2);
                            }
                            i2 = i + 1;
                            if (i2 <= 20) {
                                eVar2.e(true);
                                e0Var = b2;
                                hVar2 = hVar;
                                z2 = true;
                                iVar = iVar2;
                                z = true;
                                eVar = iVar;
                            } else {
                                throw new ProtocolException("Too many follow-up requests: " + i2);
                            }
                        } catch (Throwable th8) {
                            th2 = th8;
                            eVar2.e(true);
                            throw th2;
                        }
                    } else {
                        throw new IOException("Canceled");
                    }
                } catch (Throwable th9) {
                    th2 = th9;
                    eVar2 = eVar2;
                }
            } else {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    public final c0 b(e0 e0Var, c cVar) {
        h0 h0Var;
        String y;
        x.a aVar;
        x xVar;
        e.j0.g.i iVar;
        d0 d0Var = null;
        if (cVar == null || (iVar = cVar.f3077c) == null) {
            h0Var = null;
        } else {
            h0Var = iVar.q;
        }
        int i = e0Var.f2996e;
        String str = e0Var.f2993b.f2977c;
        boolean z = false;
        if (!(i == 307 || i == 308)) {
            if (i == 401) {
                return this.f3152a.h.a(h0Var, e0Var);
            }
            if (i != 421) {
                if (i == 503) {
                    e0 e0Var2 = e0Var.k;
                    if ((e0Var2 == null || e0Var2.f2996e != 503) && d(e0Var, Integer.MAX_VALUE) == 0) {
                        return e0Var.f2993b;
                    }
                    return null;
                } else if (i == 407) {
                    d.b(h0Var);
                    if (h0Var.f3018b.type() == Proxy.Type.HTTP) {
                        return this.f3152a.n.a(h0Var, e0Var);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                } else if (i != 408) {
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                } else if (!this.f3152a.f2960g) {
                    return null;
                } else {
                    e0 e0Var3 = e0Var.k;
                    if ((e0Var3 == null || e0Var3.f2996e != 408) && d(e0Var, 0) <= 0) {
                        return e0Var.f2993b;
                    }
                    return null;
                }
            } else if (cVar == null || !(!d.a(cVar.f3080f.h.f2948a.f3410e, cVar.f3077c.q.f3017a.f2948a.f3410e))) {
                return null;
            } else {
                e.j0.g.i iVar2 = cVar.f3077c;
                synchronized (iVar2) {
                    iVar2.j = true;
                }
                return e0Var.f2993b;
            }
        }
        if (!this.f3152a.i || (y = e0.y(e0Var, "Location", null, 2)) == null) {
            return null;
        }
        x xVar2 = e0Var.f2993b.f2976b;
        xVar2.getClass();
        d.d(y, "link");
        d.d(y, "link");
        try {
            aVar = new x.a();
            aVar.d(xVar2, y);
        } catch (IllegalArgumentException unused) {
            aVar = null;
        }
        if (aVar != null) {
            xVar = aVar.a();
        } else {
            xVar = null;
        }
        if (xVar == null) {
            return null;
        }
        if (!d.a(xVar.f3407b, e0Var.f2993b.f2976b.f3407b) && !this.f3152a.j) {
            return null;
        }
        c0 c0Var = e0Var.f2993b;
        c0Var.getClass();
        c0.a aVar2 = new c0.a(c0Var);
        if (f.a(str)) {
            int i2 = e0Var.f2996e;
            d.d(str, "method");
            if (d.a(str, "PROPFIND") || i2 == 308 || i2 == 307) {
                z = true;
            }
            d.d(str, "method");
            if ((true ^ d.a(str, "PROPFIND")) && i2 != 308 && i2 != 307) {
                str = "GET";
            } else if (z) {
                d0Var = e0Var.f2993b.f2979e;
            }
            aVar2.c(str, d0Var);
            if (!z) {
                aVar2.d("Transfer-Encoding");
                aVar2.d("Content-Length");
                aVar2.d("Content-Type");
            }
        }
        if (!e.j0.c.a(e0Var.f2993b.f2976b, xVar)) {
            aVar2.d("Authorization");
        }
        aVar2.e(xVar);
        return aVar2.a();
    }

    public final boolean c(IOException iOException, e eVar, c0 c0Var, boolean z) {
        boolean z2;
        m mVar;
        e.j0.g.i iVar;
        if (!this.f3152a.f2960g) {
            return false;
        }
        if (z) {
            d0 d0Var = c0Var.f2979e;
            if (iOException instanceof FileNotFoundException) {
                return false;
            }
        }
        if (!(!(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) : (iOException instanceof SocketTimeoutException) && !z))) {
            return false;
        }
        e.j0.g.d dVar = eVar.f3104g;
        d.b(dVar);
        int i = dVar.f3094c;
        if (i == 0 && dVar.f3095d == 0 && dVar.f3096e == 0) {
            z2 = false;
        } else {
            if (dVar.f3097f == null) {
                h0 h0Var = null;
                if (i <= 1 && dVar.f3095d <= 1 && dVar.f3096e <= 0 && (iVar = dVar.i.h) != null) {
                    synchronized (iVar) {
                        if (iVar.k == 0 && e.j0.c.a(iVar.q.f3017a.f2948a, dVar.h.f2948a)) {
                            h0Var = iVar.q;
                        }
                    }
                }
                if (h0Var != null) {
                    dVar.f3097f = h0Var;
                } else {
                    m.a aVar = dVar.f3092a;
                    if ((aVar == null || !aVar.a()) && (mVar = dVar.f3093b) != null) {
                        z2 = mVar.a();
                    }
                }
            }
            z2 = true;
        }
        return z2;
    }

    public final int d(e0 e0Var, int i) {
        String y = e0.y(e0Var, "Retry-After", null, 2);
        if (y == null) {
            return i;
        }
        d.d("\\d+", "pattern");
        Pattern compile = Pattern.compile("\\d+");
        d.c(compile, "Pattern.compile(pattern)");
        d.d(compile, "nativePattern");
        d.d(y, "input");
        if (!compile.matcher(y).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(y);
        d.c(valueOf, "Integer.valueOf(header)");
        return valueOf.intValue();
    }
}
