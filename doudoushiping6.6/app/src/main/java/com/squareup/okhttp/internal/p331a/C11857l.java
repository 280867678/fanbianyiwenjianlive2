package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.C11810a;
import com.squareup.okhttp.C11826h;
import com.squareup.okhttp.C11827i;
import com.squareup.okhttp.C11962w;
import com.squareup.okhttp.internal.AbstractC11879c;
import com.squareup.okhttp.internal.AbstractC11883d;
import com.squareup.okhttp.internal.C11891h;
import com.squareup.okhttp.internal.C11892i;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLProtocolException;

/* renamed from: com.squareup.okhttp.internal.a.l */
/* loaded from: classes5.dex */
public final class C11857l {

    /* renamed from: a */
    public static final String f40266a = "TLSv1";

    /* renamed from: b */
    public static final String f40267b = "SSLv3";

    /* renamed from: c */
    private final C11810a f40268c;

    /* renamed from: d */
    private final URI f40269d;

    /* renamed from: e */
    private final ProxySelector f40270e;

    /* renamed from: f */
    private final C11827i f40271f;

    /* renamed from: g */
    private final AbstractC11879c f40272g;

    /* renamed from: h */
    private final C11891h f40273h;

    /* renamed from: i */
    private Proxy f40274i;

    /* renamed from: j */
    private InetSocketAddress f40275j;

    /* renamed from: k */
    private boolean f40276k;

    /* renamed from: l */
    private Proxy f40277l;

    /* renamed from: m */
    private Iterator<Proxy> f40278m;

    /* renamed from: n */
    private InetAddress[] f40279n;

    /* renamed from: o */
    private int f40280o;

    /* renamed from: p */
    private int f40281p;

    /* renamed from: q */
    private String f40282q;

    /* renamed from: r */
    private final List<C11962w> f40283r = new LinkedList();

    public C11857l(C11810a aVar, URI uri, ProxySelector proxySelector, C11827i iVar, AbstractC11879c cVar, C11891h hVar) {
        this.f40268c = aVar;
        this.f40269d = uri;
        this.f40270e = proxySelector;
        this.f40271f = iVar;
        this.f40272g = cVar;
        this.f40273h = hVar;
        m32530a(uri, aVar.m32752h());
    }

    /* renamed from: a */
    public boolean m32534a() {
        return m32524g() || m32527d() || m32529b() || m32522i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
        return r0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.squareup.okhttp.C11826h m32532a(java.lang.String r6) throws java.io.IOException {
        /*
            r5 = this;
        L0:
            com.squareup.okhttp.i r0 = r5.f40271f
            com.squareup.okhttp.a r1 = r5.f40268c
            com.squareup.okhttp.h r0 = r0.m32663a(r1)
            if (r0 == 0) goto L24
            java.lang.String r1 = "GET"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L23
            com.squareup.okhttp.internal.d r1 = com.squareup.okhttp.internal.AbstractC11883d.f40381a
            boolean r1 = r1.mo31995f(r0)
            if (r1 == 0) goto L1b
            goto L23
        L1b:
            java.net.Socket r0 = r0.m32675e()
            r0.close()
            goto L0
        L23:
            return r0
        L24:
            boolean r0 = r5.m32524g()
            if (r0 != 0) goto L62
            boolean r0 = r5.m32527d()
            if (r0 != 0) goto L59
            boolean r0 = r5.m32529b()
            if (r0 != 0) goto L4e
            boolean r6 = r5.m32522i()
            if (r6 == 0) goto L48
            com.squareup.okhttp.h r6 = new com.squareup.okhttp.h
            com.squareup.okhttp.i r0 = r5.f40271f
            com.squareup.okhttp.w r1 = r5.m32521j()
            r6.<init>(r0, r1)
            return r6
        L48:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            r6.<init>()
            throw r6
        L4e:
            java.net.Proxy r0 = r5.m32528c()
            r5.f40274i = r0
            java.net.Proxy r0 = r5.f40274i
            r5.m32531a(r0)
        L59:
            java.net.InetSocketAddress r0 = r5.m32526e()
            r5.f40275j = r0
            r5.m32525f()
        L62:
            java.lang.String r0 = r5.m32523h()
            com.squareup.okhttp.w r1 = new com.squareup.okhttp.w
            com.squareup.okhttp.a r2 = r5.f40268c
            java.net.Proxy r3 = r5.f40274i
            java.net.InetSocketAddress r4 = r5.f40275j
            r1.<init>(r2, r3, r4, r0)
            com.squareup.okhttp.internal.h r0 = r5.f40273h
            boolean r0 = r0.m32369c(r1)
            if (r0 == 0) goto L83
            java.util.List<com.squareup.okhttp.w> r0 = r5.f40283r
            r0.add(r1)
            com.squareup.okhttp.h r6 = r5.m32532a(r6)
            return r6
        L83:
            com.squareup.okhttp.h r6 = new com.squareup.okhttp.h
            com.squareup.okhttp.i r0 = r5.f40271f
            r6.<init>(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.p331a.C11857l.m32532a(java.lang.String):com.squareup.okhttp.h");
    }

    /* renamed from: a */
    public void m32533a(C11826h hVar, IOException iOException) {
        ProxySelector proxySelector;
        if (AbstractC11883d.f40381a.mo32002b(hVar) <= 0) {
            C11962w d = hVar.m32676d();
            if (!(d.m31880b().type() == Proxy.Type.DIRECT || (proxySelector = this.f40270e) == null)) {
                proxySelector.connectFailed(this.f40269d, d.m31880b().address(), iOException);
            }
            this.f40273h.m32371a(d);
            if (!(iOException instanceof SSLHandshakeException) && !(iOException instanceof SSLProtocolException)) {
                while (m32524g()) {
                    this.f40273h.m32371a(new C11962w(this.f40268c, this.f40274i, this.f40275j, m32523h()));
                }
            }
        }
    }

    /* renamed from: a */
    private void m32530a(URI uri, Proxy proxy) {
        this.f40276k = true;
        if (proxy != null) {
            this.f40277l = proxy;
            return;
        }
        List<Proxy> select = this.f40270e.select(uri);
        if (select != null) {
            this.f40278m = select.iterator();
        }
    }

    /* renamed from: b */
    private boolean m32529b() {
        return this.f40276k;
    }

    /* renamed from: c */
    private Proxy m32528c() {
        Proxy proxy = this.f40277l;
        if (proxy != null) {
            this.f40276k = false;
            return proxy;
        }
        if (this.f40278m != null) {
            while (this.f40278m.hasNext()) {
                Proxy next = this.f40278m.next();
                if (next.type() != Proxy.Type.DIRECT) {
                    return next;
                }
            }
        }
        this.f40276k = false;
        return Proxy.NO_PROXY;
    }

    /* renamed from: a */
    private void m32531a(Proxy proxy) throws UnknownHostException {
        String str;
        this.f40279n = null;
        if (proxy.type() == Proxy.Type.DIRECT) {
            str = this.f40269d.getHost();
            this.f40281p = C11892i.m32357a(this.f40269d);
        } else {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                String hostName = inetSocketAddress.getHostName();
                this.f40281p = inetSocketAddress.getPort();
                str = hostName;
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        }
        this.f40279n = this.f40272g.mo32407a(str);
        this.f40280o = 0;
    }

    /* renamed from: d */
    private boolean m32527d() {
        return this.f40279n != null;
    }

    /* renamed from: e */
    private InetSocketAddress m32526e() throws UnknownHostException {
        InetAddress[] inetAddressArr = this.f40279n;
        int i = this.f40280o;
        this.f40280o = i + 1;
        InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddressArr[i], this.f40281p);
        if (this.f40280o == this.f40279n.length) {
            this.f40279n = null;
            this.f40280o = 0;
        }
        return inetSocketAddress;
    }

    /* renamed from: f */
    private void m32525f() {
        this.f40282q = this.f40268c.m32756d() != null ? f40266a : f40267b;
    }

    /* renamed from: g */
    private boolean m32524g() {
        return this.f40282q != null;
    }

    /* renamed from: h */
    private String m32523h() {
        String str = this.f40282q;
        if (str == null) {
            throw new IllegalStateException("No next TLS version");
        } else if (str.equals(f40266a)) {
            this.f40282q = f40267b;
            return f40266a;
        } else if (this.f40282q.equals(f40267b)) {
            this.f40282q = null;
            return f40267b;
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: i */
    private boolean m32522i() {
        return !this.f40283r.isEmpty();
    }

    /* renamed from: j */
    private C11962w m32521j() {
        return this.f40283r.remove(0);
    }
}
