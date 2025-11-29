package okhttp3;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.C20026c;

/* renamed from: okhttp3.l */
/* loaded from: classes3.dex */
public final class C20135l {

    /* renamed from: e */
    final boolean f62204e;

    /* renamed from: f */
    final boolean f62205f;
    @Nullable

    /* renamed from: g */
    final String[] f62206g;
    @Nullable

    /* renamed from: h */
    final String[] f62207h;

    /* renamed from: i */
    private static final C20006i[] f62202i = {C20006i.f61563bl, C20006i.f61564bm, C20006i.f61565bn, C20006i.f61566bo, C20006i.f61567bp, C20006i.f61522aX, C20006i.f61553bb, C20006i.f61523aY, C20006i.f61554bc, C20006i.f61560bi, C20006i.f61559bh};

    /* renamed from: j */
    private static final C20006i[] f62203j = {C20006i.f61563bl, C20006i.f61564bm, C20006i.f61565bn, C20006i.f61566bo, C20006i.f61567bp, C20006i.f61522aX, C20006i.f61553bb, C20006i.f61523aY, C20006i.f61554bc, C20006i.f61560bi, C20006i.f61559bh, C20006i.f61507aI, C20006i.f61508aJ, C20006i.f61531ag, C20006i.f61532ah, C20006i.f61476E, C20006i.f61480I, C20006i.f61575i};

    /* renamed from: a */
    public static final C20135l f62198a = new C20136a(true).m7851a(f62202i).m7852a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).m7854a(true).m7848c();

    /* renamed from: b */
    public static final C20135l f62199b = new C20136a(true).m7851a(f62203j).m7852a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m7854a(true).m7848c();

    /* renamed from: c */
    public static final C20135l f62200c = new C20136a(true).m7851a(f62203j).m7852a(TlsVersion.TLS_1_0).m7854a(true).m7848c();

    /* renamed from: d */
    public static final C20135l f62201d = new C20136a(false).m7848c();

    C20135l(C20136a aVar) {
        this.f62204e = aVar.f62208a;
        this.f62206g = aVar.f62209b;
        this.f62207h = aVar.f62210c;
        this.f62205f = aVar.f62211d;
    }

    /* renamed from: a */
    public boolean m7862a() {
        return this.f62204e;
    }

    @Nullable
    /* renamed from: b */
    public List<C20006i> m7859b() {
        String[] strArr = this.f62206g;
        if (strArr != null) {
            return C20006i.m8405a(strArr);
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public List<TlsVersion> m7857c() {
        String[] strArr = this.f62207h;
        if (strArr != null) {
            return TlsVersion.forJavaNames(strArr);
        }
        return null;
    }

    /* renamed from: d */
    public boolean m7856d() {
        return this.f62205f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7860a(SSLSocket sSLSocket, boolean z) {
        C20135l b = m7858b(sSLSocket, z);
        String[] strArr = b.f62207h;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b.f62206g;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    /* renamed from: b */
    private C20135l m7858b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f62206g != null) {
            strArr = C20026c.m8320a(C20006i.f61498a, sSLSocket.getEnabledCipherSuites(), this.f62206g);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f62207h != null) {
            strArr2 = C20026c.m8320a(C20026c.f61681h, sSLSocket.getEnabledProtocols(), this.f62207h);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a = C20026c.m8321a(C20006i.f61498a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a != -1) {
            strArr = C20026c.m8312a(strArr, supportedCipherSuites[a]);
        }
        return new C20136a(this).m7853a(strArr).m7849b(strArr2).m7848c();
    }

    /* renamed from: a */
    public boolean m7861a(SSLSocket sSLSocket) {
        if (!this.f62204e) {
            return false;
        }
        if (this.f62207h == null || C20026c.m8309b(C20026c.f61681h, this.f62207h, sSLSocket.getEnabledProtocols())) {
            return this.f62206g == null || C20026c.m8309b(C20006i.f61498a, this.f62206g, sSLSocket.getEnabledCipherSuites());
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C20135l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C20135l lVar = (C20135l) obj;
        boolean z = this.f62204e;
        if (z != lVar.f62204e) {
            return false;
        }
        return !z || (Arrays.equals(this.f62206g, lVar.f62206g) && Arrays.equals(this.f62207h, lVar.f62207h) && this.f62205f == lVar.f62205f);
    }

    public int hashCode() {
        if (this.f62204e) {
            return ((((527 + Arrays.hashCode(this.f62206g)) * 31) + Arrays.hashCode(this.f62207h)) * 31) + (!this.f62205f ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f62204e) {
            return "ConnectionSpec()";
        }
        String str = "[all enabled]";
        String obj = this.f62206g != null ? m7859b().toString() : str;
        if (this.f62207h != null) {
            str = m7857c().toString();
        }
        return "ConnectionSpec(cipherSuites=" + obj + ", tlsVersions=" + str + ", supportsTlsExtensions=" + this.f62205f + ")";
    }

    /* renamed from: okhttp3.l$a */
    /* loaded from: classes3.dex */
    public static final class C20136a {

        /* renamed from: a */
        boolean f62208a;
        @Nullable

        /* renamed from: b */
        String[] f62209b;
        @Nullable

        /* renamed from: c */
        String[] f62210c;

        /* renamed from: d */
        boolean f62211d;

        C20136a(boolean z) {
            this.f62208a = z;
        }

        public C20136a(C20135l lVar) {
            this.f62208a = lVar.f62204e;
            this.f62209b = lVar.f62206g;
            this.f62210c = lVar.f62207h;
            this.f62211d = lVar.f62205f;
        }

        /* renamed from: a */
        public C20136a m7855a() {
            if (this.f62208a) {
                this.f62209b = null;
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C20136a m7851a(C20006i... iVarArr) {
            if (this.f62208a) {
                String[] strArr = new String[iVarArr.length];
                for (int i = 0; i < iVarArr.length; i++) {
                    strArr[i] = iVarArr[i].f61593bq;
                }
                return m7853a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: a */
        public C20136a m7853a(String... strArr) {
            if (!this.f62208a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f62209b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        /* renamed from: b */
        public C20136a m7850b() {
            if (this.f62208a) {
                this.f62210c = null;
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: a */
        public C20136a m7852a(TlsVersion... tlsVersionArr) {
            if (this.f62208a) {
                String[] strArr = new String[tlsVersionArr.length];
                for (int i = 0; i < tlsVersionArr.length; i++) {
                    strArr[i] = tlsVersionArr[i].javaName;
                }
                return m7849b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: b */
        public C20136a m7849b(String... strArr) {
            if (!this.f62208a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f62210c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        /* renamed from: a */
        public C20136a m7854a(boolean z) {
            if (this.f62208a) {
                this.f62211d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        /* renamed from: c */
        public C20135l m7848c() {
            return new C20135l(this);
        }
    }
}
