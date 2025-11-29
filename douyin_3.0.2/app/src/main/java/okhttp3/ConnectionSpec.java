package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.C6448c;

/* renamed from: okhttp3.l */
/* loaded from: classes2.dex */
public final class ConnectionSpec {

    /* renamed from: e */
    final boolean f33737e;

    /* renamed from: f */
    final boolean f33738f;
    @Nullable

    /* renamed from: g */
    final String[] f33739g;
    @Nullable

    /* renamed from: h */
    final String[] f33740h;

    /* renamed from: i */
    private static final CipherSuite[] f33735i = {CipherSuite.f33096bl, CipherSuite.f33097bm, CipherSuite.f33098bn, CipherSuite.f33099bo, CipherSuite.f33100bp, CipherSuite.f33055aX, CipherSuite.f33086bb, CipherSuite.f33056aY, CipherSuite.f33087bc, CipherSuite.f33093bi, CipherSuite.f33092bh};

    /* renamed from: j */
    private static final CipherSuite[] f33736j = {CipherSuite.f33096bl, CipherSuite.f33097bm, CipherSuite.f33098bn, CipherSuite.f33099bo, CipherSuite.f33100bp, CipherSuite.f33055aX, CipherSuite.f33086bb, CipherSuite.f33056aY, CipherSuite.f33087bc, CipherSuite.f33093bi, CipherSuite.f33092bh, CipherSuite.f33040aI, CipherSuite.f33041aJ, CipherSuite.f33064ag, CipherSuite.f33065ah, CipherSuite.f33009E, CipherSuite.f33013I, CipherSuite.f33108i};

    /* renamed from: a */
    public static final ConnectionSpec f33731a = new C6504a(true).m1161a(f33735i).m1162a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).m1164a(true).m1158c();

    /* renamed from: b */
    public static final ConnectionSpec f33732b = new C6504a(true).m1161a(f33736j).m1162a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m1164a(true).m1158c();

    /* renamed from: c */
    public static final ConnectionSpec f33733c = new C6504a(true).m1161a(f33736j).m1162a(TlsVersion.TLS_1_0).m1164a(true).m1158c();

    /* renamed from: d */
    public static final ConnectionSpec f33734d = new C6504a(false).m1158c();

    ConnectionSpec(C6504a aVar) {
        this.f33737e = aVar.f33741a;
        this.f33739g = aVar.f33742b;
        this.f33740h = aVar.f33743c;
        this.f33738f = aVar.f33744d;
    }

    /* renamed from: a */
    public boolean m1172a() {
        return this.f33737e;
    }

    @Nullable
    /* renamed from: b */
    public List<CipherSuite> m1169b() {
        String[] strArr = this.f33739g;
        if (strArr != null) {
            return CipherSuite.m1720a(strArr);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public List<TlsVersion> m1167c() {
        String[] strArr = this.f33740h;
        if (strArr != null) {
            return TlsVersion.m1918a(strArr);
        }
        return null;
    }

    /* renamed from: d */
    public boolean m1166d() {
        return this.f33738f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1170a(SSLSocket sSLSocket, boolean z) {
        ConnectionSpec b = m1168b(sSLSocket, z);
        String[] strArr = b.f33740h;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b.f33739g;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    /* renamed from: b */
    private ConnectionSpec m1168b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f33739g != null) {
            strArr = C6448c.m1625a(CipherSuite.f33031a, sSLSocket.getEnabledCipherSuites(), this.f33739g);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f33740h != null) {
            strArr2 = C6448c.m1625a(C6448c.f33234h, sSLSocket.getEnabledProtocols(), this.f33740h);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a = C6448c.m1626a(CipherSuite.f33031a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a != -1) {
            strArr = C6448c.m1617a(strArr, supportedCipherSuites[a]);
        }
        return new C6504a(this).m1163a(strArr).m1159b(strArr2).m1158c();
    }

    /* renamed from: a */
    public boolean m1171a(SSLSocket sSLSocket) {
        if (!this.f33737e) {
            return false;
        }
        if (this.f33740h == null || C6448c.m1614b(C6448c.f33234h, this.f33740h, sSLSocket.getEnabledProtocols())) {
            return this.f33739g == null || C6448c.m1614b(CipherSuite.f33031a, this.f33739g, sSLSocket.getEnabledCipherSuites());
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
        boolean z = this.f33737e;
        if (z != lVar.f33737e) {
            return false;
        }
        return !z || (Arrays.equals(this.f33739g, lVar.f33739g) && Arrays.equals(this.f33740h, lVar.f33740h) && this.f33738f == lVar.f33738f);
    }

    public int hashCode() {
        if (this.f33737e) {
            return ((((527 + Arrays.hashCode(this.f33739g)) * 31) + Arrays.hashCode(this.f33740h)) * 31) + (!this.f33738f ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f33737e) {
            return "ConnectionSpec()";
        }
        String obj = this.f33739g != null ? m1169b().toString() : "[all enabled]";
        String obj2 = this.f33740h != null ? m1167c().toString() : "[all enabled]";
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + obj2 + ", supportsTlsExtensions=" + this.f33738f + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* renamed from: okhttp3.l$a */
    /* loaded from: classes2.dex */
    public static final class C6504a {

        /* renamed from: a */
        boolean f33741a;
        @Nullable

        /* renamed from: b */
        String[] f33742b;
        @Nullable

        /* renamed from: c */
        String[] f33743c;

        /* renamed from: d */
        boolean f33744d;

        C6504a(boolean z) {
            this.f33741a = z;
        }

        public C6504a(ConnectionSpec lVar) {
            this.f33741a = lVar.f33737e;
            this.f33742b = lVar.f33739g;
            this.f33743c = lVar.f33740h;
            this.f33744d = lVar.f33738f;
        }

        /* renamed from: a */
        public C6504a m1165a() {
            if (this.f33741a) {
                this.f33742b = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C6504a m1161a(CipherSuite... iVarArr) {
            if (this.f33741a) {
                String[] strArr = new String[iVarArr.length];
                for (int i = 0; i < iVarArr.length; i++) {
                    strArr[i] = iVarArr[i].f33126bq;
                }
                return m1163a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C6504a m1163a(String... strArr) {
            if (!this.f33741a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f33742b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        /* renamed from: b */
        public C6504a m1160b() {
            if (this.f33741a) {
                this.f33743c = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: a */
        public C6504a m1162a(TlsVersion... tlsVersionArr) {
            if (this.f33741a) {
                String[] strArr = new String[tlsVersionArr.length];
                for (int i = 0; i < tlsVersionArr.length; i++) {
                    strArr[i] = tlsVersionArr[i].javaName;
                }
                return m1159b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: b */
        public C6504a m1159b(String... strArr) {
            if (!this.f33741a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f33743c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        /* renamed from: a */
        public C6504a m1164a(boolean z) {
            if (this.f33741a) {
                this.f33744d = z;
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
