package p054c;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import p054c.p055a.Util;

/* renamed from: c.k */
/* loaded from: classes.dex */
public final class ConnectionSpec {

    /* renamed from: d */
    final boolean f5024d;

    /* renamed from: e */
    final boolean f5025e;
    @Nullable

    /* renamed from: f */
    final String[] f5026f;
    @Nullable

    /* renamed from: g */
    final String[] f5027g;

    /* renamed from: h */
    private static final CipherSuite[] f5023h = {CipherSuite.f4946aX, CipherSuite.f4977bb, CipherSuite.f4947aY, CipherSuite.f4978bc, CipherSuite.f4984bi, CipherSuite.f4983bh, CipherSuite.f4973ay, CipherSuite.f4931aI, CipherSuite.f4974az, CipherSuite.f4932aJ, CipherSuite.f4955ag, CipherSuite.f4956ah, CipherSuite.f4900E, CipherSuite.f4904I, CipherSuite.f4992i};

    /* renamed from: a */
    public static final ConnectionSpec f5020a = new C0885a(true).m21085a(f5023h).m21086a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m21087a(true).m21088a();

    /* renamed from: b */
    public static final ConnectionSpec f5021b = new C0885a(f5020a).m21086a(TlsVersion.TLS_1_0).m21087a(true).m21088a();

    /* renamed from: c */
    public static final ConnectionSpec f5022c = new C0885a(false).m21088a();

    ConnectionSpec(C0885a aVar) {
        this.f5024d = aVar.f5028a;
        this.f5026f = aVar.f5029b;
        this.f5027g = aVar.f5030c;
        this.f5025e = aVar.f5031d;
    }

    /* renamed from: a */
    public boolean m21095a() {
        return this.f5024d;
    }

    @Nullable
    /* renamed from: b */
    public List<CipherSuite> m21092b() {
        String[] strArr = this.f5026f;
        if (strArr != null) {
            return CipherSuite.m21105a(strArr);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public List<TlsVersion> m21090c() {
        String[] strArr = this.f5027g;
        if (strArr != null) {
            return TlsVersion.m21132a(strArr);
        }
        return null;
    }

    /* renamed from: d */
    public boolean m21089d() {
        return this.f5025e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21093a(SSLSocket sSLSocket, boolean z) {
        ConnectionSpec b = m21091b(sSLSocket, z);
        String[] strArr = b.f5027g;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b.f5026f;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    /* renamed from: b */
    private ConnectionSpec m21091b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f5026f != null) {
            strArr = Util.m21468a(CipherSuite.f4922a, sSLSocket.getEnabledCipherSuites(), this.f5026f);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f5027g != null) {
            strArr2 = Util.m21468a(Util.f4522g, sSLSocket.getEnabledProtocols(), this.f5027g);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a = Util.m21469a(CipherSuite.f4922a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a != -1) {
            strArr = Util.m21465a(strArr, supportedCipherSuites[a]);
        }
        return new C0885a(this).m21084a(strArr).m21083b(strArr2).m21088a();
    }

    /* renamed from: a */
    public boolean m21094a(SSLSocket sSLSocket) {
        if (!this.f5024d) {
            return false;
        }
        if (this.f5027g == null || Util.m21461b(Util.f4522g, this.f5027g, sSLSocket.getEnabledProtocols())) {
            return this.f5026f == null || Util.m21461b(CipherSuite.f4922a, this.f5026f, sSLSocket.getEnabledCipherSuites());
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec kVar = (ConnectionSpec) obj;
        boolean z = this.f5024d;
        if (z != kVar.f5024d) {
            return false;
        }
        return !z || (Arrays.equals(this.f5026f, kVar.f5026f) && Arrays.equals(this.f5027g, kVar.f5027g) && this.f5025e == kVar.f5025e);
    }

    public int hashCode() {
        if (this.f5024d) {
            return ((((527 + Arrays.hashCode(this.f5026f)) * 31) + Arrays.hashCode(this.f5027g)) * 31) + (!this.f5025e ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f5024d) {
            return "ConnectionSpec()";
        }
        String obj = this.f5026f != null ? m21092b().toString() : "[all enabled]";
        String obj2 = this.f5027g != null ? m21090c().toString() : "[all enabled]";
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + obj2 + ", supportsTlsExtensions=" + this.f5025e + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* renamed from: c.k$a */
    /* loaded from: classes.dex */
    public static final class C0885a {

        /* renamed from: a */
        boolean f5028a;
        @Nullable

        /* renamed from: b */
        String[] f5029b;
        @Nullable

        /* renamed from: c */
        String[] f5030c;

        /* renamed from: d */
        boolean f5031d;

        C0885a(boolean z) {
            this.f5028a = z;
        }

        public C0885a(ConnectionSpec kVar) {
            this.f5028a = kVar.f5024d;
            this.f5029b = kVar.f5026f;
            this.f5030c = kVar.f5027g;
            this.f5031d = kVar.f5025e;
        }

        /* renamed from: a */
        public C0885a m21085a(CipherSuite... hVarArr) {
            if (this.f5028a) {
                String[] strArr = new String[hVarArr.length];
                for (int i = 0; i < hVarArr.length; i++) {
                    strArr[i] = hVarArr[i].f5010bj;
                }
                return m21084a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C0885a m21084a(String... strArr) {
            if (!this.f5028a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f5029b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        /* renamed from: a */
        public C0885a m21086a(TlsVersion... afVarArr) {
            if (this.f5028a) {
                String[] strArr = new String[afVarArr.length];
                for (int i = 0; i < afVarArr.length; i++) {
                    strArr[i] = afVarArr[i].f4861f;
                }
                return m21083b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: b */
        public C0885a m21083b(String... strArr) {
            if (!this.f5028a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f5030c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        /* renamed from: a */
        public C0885a m21087a(boolean z) {
            if (this.f5028a) {
                this.f5031d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        /* renamed from: a */
        public ConnectionSpec m21088a() {
            return new ConnectionSpec(this);
        }
    }
}
