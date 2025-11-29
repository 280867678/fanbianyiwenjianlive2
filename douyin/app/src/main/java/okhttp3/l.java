package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.i0.c;

/* compiled from: ConnectionSpec.java */
/* loaded from: classes2.dex */
public final class l {
    private static final i[] e = {i.n1, i.o1, i.p1, i.q1, i.r1, i.Z0, i.d1, i.a1, i.e1, i.k1, i.j1};
    private static final i[] f = {i.n1, i.o1, i.p1, i.q1, i.r1, i.Z0, i.d1, i.a1, i.e1, i.k1, i.j1, i.K0, i.L0, i.i0, i.j0, i.G, i.K, i.k};
    public static final l g = new a(true).a(e).a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).a(true).c();
    public static final l h = new a(true).a(f).a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).a(true).c();
    public static final l i = new a(true).a(f).a(TlsVersion.TLS_1_0).a(true).c();
    public static final l j = new a(false).c();

    /* renamed from: a  reason: collision with root package name */
    final boolean f10514a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f10515b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    final String[] f10516c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final String[] f10517d;

    l(a aVar) {
        this.f10514a = aVar.f10518a;
        this.f10516c = aVar.f10519b;
        this.f10517d = aVar.f10520c;
        this.f10515b = aVar.f10521d;
    }

    @Nullable
    public List<i> a() {
        String[] strArr = this.f10516c;
        if (strArr != null) {
            return i.a(strArr);
        }
        return null;
    }

    public boolean b() {
        return this.f10514a;
    }

    public boolean c() {
        return this.f10515b;
    }

    @Nullable
    public List<TlsVersion> d() {
        String[] strArr = this.f10517d;
        if (strArr != null) {
            return TlsVersion.a(strArr);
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
        boolean z = this.f10514a;
        if (z != lVar.f10514a) {
            return false;
        }
        return !z || (Arrays.equals(this.f10516c, lVar.f10516c) && Arrays.equals(this.f10517d, lVar.f10517d) && this.f10515b == lVar.f10515b);
    }

    public int hashCode() {
        if (this.f10514a) {
            return ((((527 + Arrays.hashCode(this.f10516c)) * 31) + Arrays.hashCode(this.f10517d)) * 31) + (!this.f10515b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f10514a) {
            return "ConnectionSpec()";
        }
        String str = "[all enabled]";
        String obj = this.f10516c != null ? a().toString() : str;
        if (this.f10517d != null) {
            str = d().toString();
        }
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + str + ", supportsTlsExtensions=" + this.f10515b + ")";
    }

    /* compiled from: ConnectionSpec.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f10518a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String[] f10519b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        String[] f10520c;

        /* renamed from: d  reason: collision with root package name */
        boolean f10521d;

        a(boolean z) {
            this.f10518a = z;
        }

        public a a() {
            if (this.f10518a) {
                this.f10519b = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b() {
            if (this.f10518a) {
                this.f10520c = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public l c() {
            return new l(this);
        }

        public a(l lVar) {
            this.f10518a = lVar.f10514a;
            this.f10519b = lVar.f10516c;
            this.f10520c = lVar.f10517d;
            this.f10521d = lVar.f10515b;
        }

        public a a(i... iVarArr) {
            if (this.f10518a) {
                String[] strArr = new String[iVarArr.length];
                for (int i = 0; i < iVarArr.length; i++) {
                    strArr[i] = iVarArr[i].f10346a;
                }
                return a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b(String... strArr) {
            if (!this.f10518a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f10520c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public a a(String... strArr) {
            if (!this.f10518a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f10519b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        public a a(TlsVersion... tlsVersionArr) {
            if (this.f10518a) {
                String[] strArr = new String[tlsVersionArr.length];
                for (int i = 0; i < tlsVersionArr.length; i++) {
                    strArr[i] = tlsVersionArr[i].javaName;
                }
                return b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a a(boolean z) {
            if (this.f10518a) {
                this.f10521d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
    }

    private l b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f10516c != null) {
            strArr = c.a(i.f10343b, sSLSocket.getEnabledCipherSuites(), this.f10516c);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f10517d != null) {
            strArr2 = c.a(c.q, sSLSocket.getEnabledProtocols(), this.f10517d);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a2 = c.a(i.f10343b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a2 != -1) {
            strArr = c.a(strArr, supportedCipherSuites[a2]);
        }
        return new a(this).a(strArr).b(strArr2).c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(SSLSocket sSLSocket, boolean z) {
        l b2 = b(sSLSocket, z);
        String[] strArr = b2.f10517d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b2.f10516c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.f10514a) {
            return false;
        }
        String[] strArr = this.f10517d;
        if (strArr != null && !c.b(c.q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f10516c;
        return strArr2 == null || c.b(i.f10343b, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
