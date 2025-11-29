package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.c50;
import com.google.android.exoplayer2.util.o50;
import com.google.android.exoplayer2.util.r50;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes5.dex */
public class w50 implements Cloneable, c50.OooO00o {
    public static final List<x50> Oooo000 = j60.OooOo00(x50.HTTP_2, x50.HTTP_1_1);
    public static final List<i50> Oooo00O = j60.OooOo00(i50.OooO0oO, i50.OooO0oo);
    public final List<t50> OooO;
    public final l50 OooO0Oo;
    public final List<x50> OooO0o;
    @Nullable
    public final Proxy OooO0o0;
    public final List<i50> OooO0oO;
    public final List<t50> OooO0oo;
    public final o50.OooO0O0 OooOO0;
    public final ProxySelector OooOO0O;
    public final k50 OooOO0o;
    @Nullable
    public final q60 OooOOO;
    @Nullable
    public final a50 OooOOO0;
    public final SocketFactory OooOOOO;
    public final SSLSocketFactory OooOOOo;
    public final HostnameVerifier OooOOo;
    public final m80 OooOOo0;
    public final e50 OooOOoo;
    public final boolean OooOo;
    public final z40 OooOo0;
    public final z40 OooOo00;
    public final h50 OooOo0O;
    public final n50 OooOo0o;
    public final boolean OooOoO;
    public final boolean OooOoO0;
    public final int OooOoOO;
    public final int OooOoo;
    public final int OooOoo0;
    public final int OooOooO;
    public final int OooOooo;

    /* loaded from: classes5.dex */
    public class OooO00o extends h60 {
        @Override // com.google.android.exoplayer2.util.h60
        public void OooO00o(r50.OooO00o oooO00o, String str) {
            oooO00o.OooO0O0(str);
        }

        @Override // com.google.android.exoplayer2.util.h60
        public void OooO0O0(r50.OooO00o oooO00o, String str, String str2) {
            oooO00o.OooO0OO(str, str2);
        }

        @Override // com.google.android.exoplayer2.util.h60
        public void OooO0OO(i50 i50Var, SSLSocket sSLSocket, boolean z) {
            i50Var.OooO00o(sSLSocket, z);
        }

        @Override // com.google.android.exoplayer2.util.h60
        public int OooO0Oo(b60.OooO00o oooO00o) {
            return oooO00o.OooO0OO;
        }

        @Override // com.google.android.exoplayer2.util.h60
        @Nullable
        public u60 OooO0o(b60 b60Var) {
            return b60Var.OooOOOo;
        }

        @Override // com.google.android.exoplayer2.util.h60
        public boolean OooO0o0(x40 x40Var, x40 x40Var2) {
            return x40Var.OooO0Oo(x40Var2);
        }

        @Override // com.google.android.exoplayer2.util.h60
        public void OooO0oO(b60.OooO00o oooO00o, u60 u60Var) {
            oooO00o.OooOO0O(u60Var);
        }

        @Override // com.google.android.exoplayer2.util.h60
        public x60 OooO0oo(h50 h50Var) {
            return h50Var.OooO00o;
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 {
        public k50 OooO;
        @Nullable
        public Proxy OooO0O0;
        public ProxySelector OooO0oo;
        @Nullable
        public a50 OooOO0;
        @Nullable
        public q60 OooOO0O;
        public SocketFactory OooOO0o;
        @Nullable
        public m80 OooOOO;
        @Nullable
        public SSLSocketFactory OooOOO0;
        public HostnameVerifier OooOOOO;
        public e50 OooOOOo;
        public z40 OooOOo;
        public z40 OooOOo0;
        public h50 OooOOoo;
        public int OooOo;
        public boolean OooOo0;
        public n50 OooOo00;
        public boolean OooOo0O;
        public boolean OooOo0o;
        public int OooOoO;
        public int OooOoO0;
        public int OooOoOO;
        public int OooOoo0;
        public final List<t50> OooO0o0 = new ArrayList();
        public final List<t50> OooO0o = new ArrayList();
        public l50 OooO00o = new l50();
        public List<x50> OooO0OO = w50.Oooo000;
        public List<i50> OooO0Oo = w50.Oooo00O;
        public o50.OooO0O0 OooO0oO = o50.OooOO0O(o50.OooO00o);

        public OooO0O0() {
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.OooO0oo = proxySelector;
            if (proxySelector == null) {
                this.OooO0oo = new j80();
            }
            this.OooO = k50.OooO00o;
            this.OooOO0o = SocketFactory.getDefault();
            this.OooOOOO = n80.OooO00o;
            this.OooOOOo = e50.OooO0OO;
            z40 z40Var = z40.OooO00o;
            this.OooOOo0 = z40Var;
            this.OooOOo = z40Var;
            this.OooOOoo = new h50();
            this.OooOo00 = n50.OooO00o;
            this.OooOo0 = true;
            this.OooOo0O = true;
            this.OooOo0o = true;
            this.OooOo = 0;
            this.OooOoO0 = 10000;
            this.OooOoO = 10000;
            this.OooOoOO = 10000;
            this.OooOoo0 = 0;
        }

        public OooO0O0 OooO(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.OooOOO0 = sSLSocketFactory;
                this.OooOOO = i80.OooOOO0().OooO0OO(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        public OooO0O0 OooO00o(t50 t50Var) {
            if (t50Var != null) {
                this.OooO0o0.add(t50Var);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public w50 OooO0O0() {
            return new w50(this);
        }

        public OooO0O0 OooO0OO(@Nullable a50 a50Var) {
            this.OooOO0 = a50Var;
            this.OooOO0O = null;
            return this;
        }

        public OooO0O0 OooO0Oo(long j, TimeUnit timeUnit) {
            this.OooOoO0 = j60.OooO0Oo("timeout", j, timeUnit);
            return this;
        }

        public OooO0O0 OooO0o(@Nullable Proxy proxy) {
            this.OooO0O0 = proxy;
            return this;
        }

        public OooO0O0 OooO0o0(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.OooOOOO = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        public OooO0O0 OooO0oO(long j, TimeUnit timeUnit) {
            this.OooOoO = j60.OooO0Oo("timeout", j, timeUnit);
            return this;
        }

        public OooO0O0 OooO0oo(boolean z) {
            this.OooOo0o = z;
            return this;
        }

        public OooO0O0 OooOO0(long j, TimeUnit timeUnit) {
            this.OooOoOO = j60.OooO0Oo("timeout", j, timeUnit);
            return this;
        }
    }

    static {
        h60.OooO00o = new OooO00o();
    }

    public w50() {
        this(new OooO0O0());
    }

    public static SSLSocketFactory OooOo0o(X509TrustManager x509TrustManager) {
        try {
            SSLContext OooOOOO = i80.OooOOO0().OooOOOO();
            OooOOOO.init(null, new TrustManager[]{x509TrustManager}, null);
            return OooOOOO.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    public e50 OooO() {
        return this.OooOOoo;
    }

    @Override // com.google.android.exoplayer2.util.c50.OooO00o
    public c50 OooO0o(z50 z50Var) {
        return y50.OooO(this, z50Var, false);
    }

    public z40 OooO0oO() {
        return this.OooOo0;
    }

    public int OooO0oo() {
        return this.OooOoOO;
    }

    public int OooOO0() {
        return this.OooOoo0;
    }

    public h50 OooOO0O() {
        return this.OooOo0O;
    }

    public List<i50> OooOO0o() {
        return this.OooO0oO;
    }

    public l50 OooOOO() {
        return this.OooO0Oo;
    }

    public k50 OooOOO0() {
        return this.OooOO0o;
    }

    public n50 OooOOOO() {
        return this.OooOo0o;
    }

    public o50.OooO0O0 OooOOOo() {
        return this.OooOO0;
    }

    public boolean OooOOo() {
        return this.OooOo;
    }

    public boolean OooOOo0() {
        return this.OooOoO0;
    }

    public HostnameVerifier OooOOoo() {
        return this.OooOOo;
    }

    public int OooOo() {
        return this.OooOooo;
    }

    @Nullable
    public q60 OooOo0() {
        a50 a50Var = this.OooOOO0;
        return a50Var != null ? a50Var.OooO0Oo : this.OooOOO;
    }

    public List<t50> OooOo00() {
        return this.OooO0oo;
    }

    public List<t50> OooOo0O() {
        return this.OooO;
    }

    @Nullable
    public Proxy OooOoO() {
        return this.OooO0o0;
    }

    public List<x50> OooOoO0() {
        return this.OooO0o;
    }

    public z40 OooOoOO() {
        return this.OooOo00;
    }

    public int OooOoo() {
        return this.OooOoo;
    }

    public ProxySelector OooOoo0() {
        return this.OooOO0O;
    }

    public boolean OooOooO() {
        return this.OooOoO;
    }

    public SocketFactory OooOooo() {
        return this.OooOOOO;
    }

    public SSLSocketFactory Oooo000() {
        return this.OooOOOo;
    }

    public int Oooo00O() {
        return this.OooOooO;
    }

    public w50(OooO0O0 oooO0O0) {
        boolean z;
        this.OooO0Oo = oooO0O0.OooO00o;
        this.OooO0o0 = oooO0O0.OooO0O0;
        this.OooO0o = oooO0O0.OooO0OO;
        this.OooO0oO = oooO0O0.OooO0Oo;
        this.OooO0oo = j60.OooOOoo(oooO0O0.OooO0o0);
        this.OooO = j60.OooOOoo(oooO0O0.OooO0o);
        this.OooOO0 = oooO0O0.OooO0oO;
        this.OooOO0O = oooO0O0.OooO0oo;
        this.OooOO0o = oooO0O0.OooO;
        this.OooOOO0 = oooO0O0.OooOO0;
        this.OooOOO = oooO0O0.OooOO0O;
        this.OooOOOO = oooO0O0.OooOO0o;
        loop0: while (true) {
            z = false;
            for (i50 i50Var : this.OooO0oO) {
                z = (z || i50Var.OooO0Oo()) ? true : z;
            }
        }
        if (oooO0O0.OooOOO0 != null || !z) {
            this.OooOOOo = oooO0O0.OooOOO0;
            this.OooOOo0 = oooO0O0.OooOOO;
        } else {
            X509TrustManager OooOoo = j60.OooOoo();
            this.OooOOOo = OooOo0o(OooOoo);
            this.OooOOo0 = m80.OooO0O0(OooOoo);
        }
        if (this.OooOOOo != null) {
            i80.OooOOO0().OooO0oO(this.OooOOOo);
        }
        this.OooOOo = oooO0O0.OooOOOO;
        this.OooOOoo = oooO0O0.OooOOOo.OooO0o(this.OooOOo0);
        this.OooOo00 = oooO0O0.OooOOo0;
        this.OooOo0 = oooO0O0.OooOOo;
        this.OooOo0O = oooO0O0.OooOOoo;
        this.OooOo0o = oooO0O0.OooOo00;
        this.OooOo = oooO0O0.OooOo0;
        this.OooOoO0 = oooO0O0.OooOo0O;
        this.OooOoO = oooO0O0.OooOo0o;
        this.OooOoOO = oooO0O0.OooOo;
        this.OooOoo0 = oooO0O0.OooOoO0;
        this.OooOoo = oooO0O0.OooOoO;
        this.OooOooO = oooO0O0.OooOoOO;
        this.OooOooo = oooO0O0.OooOoo0;
        if (this.OooO0oo.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.OooO0oo);
        } else if (this.OooO.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.OooO);
        }
    }
}
