package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.l */
/* loaded from: classes2.dex */
public final class ConnectionSpec {

    /* renamed from: e */
    final boolean f37255e;

    /* renamed from: f */
    final boolean f37256f;
    @Nullable

    /* renamed from: g */
    final String[] f37257g;
    @Nullable

    /* renamed from: h */
    final String[] f37258h;

    /* renamed from: i */
    private static final CipherSuite[] f37253i = {CipherSuite.f36614bl, CipherSuite.f36615bm, CipherSuite.f36616bn, CipherSuite.f36617bo, CipherSuite.f36618bp, CipherSuite.f36573aX, CipherSuite.f36604bb, CipherSuite.f36574aY, CipherSuite.f36605bc, CipherSuite.f36611bi, CipherSuite.f36610bh};

    /* renamed from: j */
    private static final CipherSuite[] f37254j = {CipherSuite.f36614bl, CipherSuite.f36615bm, CipherSuite.f36616bn, CipherSuite.f36617bo, CipherSuite.f36618bp, CipherSuite.f36573aX, CipherSuite.f36604bb, CipherSuite.f36574aY, CipherSuite.f36605bc, CipherSuite.f36611bi, CipherSuite.f36610bh, CipherSuite.f36558aI, CipherSuite.f36559aJ, CipherSuite.f36582ag, CipherSuite.f36583ah, CipherSuite.f36527E, CipherSuite.f36531I, CipherSuite.f36626i};

    /* renamed from: a */
    public static final ConnectionSpec f37249a = new C7572a(true).m1161a(f37253i).m1162a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).m1164a(true).m1158c();

    /* renamed from: b */
    public static final ConnectionSpec f37250b = new C7572a(true).m1161a(f37254j).m1162a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m1164a(true).m1158c();

    /* renamed from: c */
    public static final ConnectionSpec f37251c = new C7572a(true).m1161a(f37254j).m1162a(TlsVersion.TLS_1_0).m1164a(true).m1158c();

    /* renamed from: d */
    public static final ConnectionSpec f37252d = new C7572a(false).m1158c();

    ConnectionSpec(C7572a aVar) {
        this.f37255e = aVar.f37259a;
        this.f37257g = aVar.f37260b;
        this.f37258h = aVar.f37261c;
        this.f37256f = aVar.f37262d;
    }

    /* renamed from: a */
    public boolean m1172a() {
        return this.f37255e;
    }

    @Nullable
    /* renamed from: b */
    public List<CipherSuite> m1169b() {
        String[] strArr = this.f37257g;
        if (strArr != null) {
            return CipherSuite.m1720a(strArr);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public List<TlsVersion> m1167c() {
        String[] strArr = this.f37258h;
        if (strArr != null) {
            return TlsVersion.m1918a(strArr);
        }
        return null;
    }

    /* renamed from: d */
    public boolean m1166d() {
        return this.f37256f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1170a(SSLSocket sSLSocket, boolean z) {
        ConnectionSpec b = m1168b(sSLSocket, z);
        String[] strArr = b.f37258h;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b.f37257g;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    /* renamed from: b */
    private ConnectionSpec m1168b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f37257g != null) {
            strArr = C7516c.m1625a(CipherSuite.f36549a, sSLSocket.getEnabledCipherSuites(), this.f37257g);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f37258h != null) {
            strArr2 = C7516c.m1625a(C7516c.f36752h, sSLSocket.getEnabledProtocols(), this.f37258h);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a = C7516c.m1626a(CipherSuite.f36549a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a != -1) {
            strArr = C7516c.m1617a(strArr, supportedCipherSuites[a]);
        }
        return new C7572a(this).m1163a(strArr).m1159b(strArr2).m1158c();
    }

    /* renamed from: a */
    public boolean m1171a(SSLSocket sSLSocket) {
        if (!this.f37255e) {
            return false;
        }
        if (this.f37258h == null || C7516c.m1614b(C7516c.f36752h, this.f37258h, sSLSocket.getEnabledProtocols())) {
            return this.f37257g == null || C7516c.m1614b(CipherSuite.f36549a, this.f37257g, sSLSocket.getEnabledCipherSuites());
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
        ConnectionSpec lVar = (ConnectionSpec) obj;
        boolean z = this.f37255e;
        if (z != lVar.f37255e) {
            return false;
        }
        return !z || (Arrays.equals(this.f37257g, lVar.f37257g) && Arrays.equals(this.f37258h, lVar.f37258h) && this.f37256f == lVar.f37256f);
    }

    public int hashCode() {
        if (this.f37255e) {
            return ((((527 + Arrays.hashCode(this.f37257g)) * 31) + Arrays.hashCode(this.f37258h)) * 31) + (!this.f37256f ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f37255e) {
            return "ConnectionSpec()";
        }
        String obj = this.f37257g != null ? m1169b().toString() : "[all enabled]";
        String obj2 = this.f37258h != null ? m1167c().toString() : "[all enabled]";
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + obj2 + ", supportsTlsExtensions=" + this.f37256f + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* renamed from: okhttp3.l$a */
    /* loaded from: classes2.dex */
    public static final class C7572a {

        /* renamed from: a */
        boolean f37259a;
        @Nullable

        /* renamed from: b */
        String[] f37260b;
        @Nullable

        /* renamed from: c */
        String[] f37261c;

        /* renamed from: d */
        boolean f37262d;

        C7572a(boolean z) {
            this.f37259a = z;
        }

        public C7572a(ConnectionSpec lVar) {
            this.f37259a = lVar.f37255e;
            this.f37260b = lVar.f37257g;
            this.f37261c = lVar.f37258h;
            this.f37262d = lVar.f37256f;
        }

        /* renamed from: a */
        public C7572a m1165a() {
            if (this.f37259a) {
                this.f37260b = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C7572a m1161a(CipherSuite... iVarArr) {
            if (this.f37259a) {
                String[] strArr = new String[iVarArr.length];
                for (int i = 0; i < iVarArr.length; i++) {
                    strArr[i] = iVarArr[i].f36644bq;
                }
                return m1163a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C7572a m1163a(String... strArr) {
            if (!this.f37259a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f37260b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        /* renamed from: b */
        public C7572a m1160b() {
            if (this.f37259a) {
                this.f37261c = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: a */
        public C7572a m1162a(TlsVersion... tlsVersionArr) {
            if (this.f37259a) {
                String[] strArr = new String[tlsVersionArr.length];
                for (int i = 0; i < tlsVersionArr.length; i++) {
                    strArr[i] = tlsVersionArr[i].javaName;
                }
                return m1159b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: b */
        public C7572a m1159b(String... strArr) {
            if (!this.f37259a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f37261c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        /* renamed from: a */
        public C7572a m1164a(boolean z) {
            if (this.f37259a) {
                this.f37262d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        /* renamed from: c */
        public ConnectionSpec m1158c() {
            return new ConnectionSpec(this);
        }
    }
}
