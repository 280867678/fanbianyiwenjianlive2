package g;

import g.k0.c;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* compiled from: ConnectionSpec.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    final boolean f12340a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f12341b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final String[] f12342c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final String[] f12343d;

    /* renamed from: e  reason: collision with root package name */
    private static final i[] f12338e = {i.TLS_AES_128_GCM_SHA256, i.TLS_AES_256_GCM_SHA384, i.TLS_CHACHA20_POLY1305_SHA256, i.TLS_AES_128_CCM_SHA256, i.TLS_AES_256_CCM_8_SHA256, i.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, i.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, i.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, i.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, i.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, i.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256};

    /* renamed from: f  reason: collision with root package name */
    private static final i[] f12339f = {i.TLS_AES_128_GCM_SHA256, i.TLS_AES_256_GCM_SHA384, i.TLS_CHACHA20_POLY1305_SHA256, i.TLS_AES_128_CCM_SHA256, i.TLS_AES_256_CCM_8_SHA256, i.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, i.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, i.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, i.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, i.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, i.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, i.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, i.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, i.TLS_RSA_WITH_AES_128_GCM_SHA256, i.TLS_RSA_WITH_AES_256_GCM_SHA384, i.TLS_RSA_WITH_AES_128_CBC_SHA, i.TLS_RSA_WITH_AES_256_CBC_SHA, i.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
    public static final l RESTRICTED_TLS = new a(true).a(f12338e).a(h0.TLS_1_3, h0.TLS_1_2).a(true).c();
    public static final l MODERN_TLS = new a(true).a(f12339f).a(h0.TLS_1_3, h0.TLS_1_2, h0.TLS_1_1, h0.TLS_1_0).a(true).c();
    public static final l COMPATIBLE_TLS = new a(true).a(f12339f).a(h0.TLS_1_0).a(true).c();
    public static final l CLEARTEXT = new a(false).c();

    l(a aVar) {
        this.f12340a = aVar.f12344a;
        this.f12342c = aVar.f12345b;
        this.f12343d = aVar.f12346c;
        this.f12341b = aVar.f12347d;
    }

    @Nullable
    public List<i> a() {
        String[] strArr = this.f12342c;
        if (strArr != null) {
            return i.a(strArr);
        }
        return null;
    }

    public boolean b() {
        return this.f12340a;
    }

    public boolean c() {
        return this.f12341b;
    }

    @Nullable
    public List<h0> d() {
        String[] strArr = this.f12343d;
        if (strArr != null) {
            return h0.a(strArr);
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        l lVar = (l) obj;
        boolean z = this.f12340a;
        if (z != lVar.f12340a) {
            return false;
        }
        return !z || (Arrays.equals(this.f12342c, lVar.f12342c) && Arrays.equals(this.f12343d, lVar.f12343d) && this.f12341b == lVar.f12341b);
    }

    public int hashCode() {
        if (this.f12340a) {
            return ((((527 + Arrays.hashCode(this.f12342c)) * 31) + Arrays.hashCode(this.f12343d)) * 31) + (!this.f12341b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f12340a) {
            return "ConnectionSpec()";
        }
        String str = "[all enabled]";
        String obj = this.f12342c != null ? a().toString() : str;
        if (this.f12343d != null) {
            str = d().toString();
        }
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + str + ", supportsTlsExtensions=" + this.f12341b + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f12344a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String[] f12345b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        String[] f12346c;

        /* renamed from: d  reason: collision with root package name */
        boolean f12347d;

        a(boolean z) {
            this.f12344a = z;
        }

        public a a() {
            if (this.f12344a) {
                this.f12345b = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b() {
            if (this.f12344a) {
                this.f12346c = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public l c() {
            return new l(this);
        }

        public a(l lVar) {
            this.f12344a = lVar.f12340a;
            this.f12345b = lVar.f12342c;
            this.f12346c = lVar.f12343d;
            this.f12347d = lVar.f12341b;
        }

        public a a(i... iVarArr) {
            if (this.f12344a) {
                String[] strArr = new String[iVarArr.length];
                for (int i2 = 0; i2 < iVarArr.length; i2++) {
                    strArr[i2] = iVarArr[i2].f11867a;
                }
                return a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b(String... strArr) {
            if (!this.f12344a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f12346c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public a a(String... strArr) {
            if (!this.f12344a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f12345b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        public a a(h0... h0VarArr) {
            if (this.f12344a) {
                String[] strArr = new String[h0VarArr.length];
                for (int i2 = 0; i2 < h0VarArr.length; i2++) {
                    strArr[i2] = h0VarArr[i2].f11864a;
                }
                return b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a a(boolean z) {
            if (this.f12344a) {
                this.f12347d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
    }

    private l b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f12342c != null) {
            strArr = c.a(i.f11865b, sSLSocket.getEnabledCipherSuites(), this.f12342c);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f12343d != null) {
            strArr2 = c.a(c.NATURAL_ORDER, sSLSocket.getEnabledProtocols(), this.f12343d);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a2 = c.a(i.f11865b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a2 != -1) {
            strArr = c.a(strArr, supportedCipherSuites[a2]);
        }
        return new a(this).a(strArr).b(strArr2).c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(SSLSocket sSLSocket, boolean z) {
        l b2 = b(sSLSocket, z);
        String[] strArr = b2.f12343d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b2.f12342c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.f12340a) {
            return false;
        }
        String[] strArr = this.f12343d;
        if (strArr != null && !c.b(c.NATURAL_ORDER, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f12342c;
        return strArr2 == null || c.b(i.f11865b, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
