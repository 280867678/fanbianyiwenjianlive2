package okhttp3;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class ConnectionSpec {

    /* renamed from: a */
    public static final CipherSuite[] f41460a = {CipherSuite.f41425lb, CipherSuite.f41428mb, CipherSuite.f41431nb, CipherSuite.f41386Ya, CipherSuite.f41395bb, CipherSuite.f41388Za, CipherSuite.f41398cb, CipherSuite.f41416ib, CipherSuite.f41413hb};

    /* renamed from: b */
    public static final CipherSuite[] f41461b = {CipherSuite.f41425lb, CipherSuite.f41428mb, CipherSuite.f41431nb, CipherSuite.f41386Ya, CipherSuite.f41395bb, CipherSuite.f41388Za, CipherSuite.f41398cb, CipherSuite.f41416ib, CipherSuite.f41413hb, CipherSuite.f41356Ja, CipherSuite.f41358Ka, CipherSuite.f41412ha, CipherSuite.f41415ia, CipherSuite.f41347F, CipherSuite.f41355J, CipherSuite.f41417j};

    /* renamed from: c */
    public static final ConnectionSpec f41462c = new Builder(true).m3370a(f41460a).m3369a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).m3372a(true).m3373a();

    /* renamed from: d */
    public static final ConnectionSpec f41463d = new Builder(true).m3370a(f41461b).m3369a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).m3372a(true).m3373a();

    /* renamed from: e */
    public static final ConnectionSpec f41464e = new Builder(true).m3370a(f41461b).m3369a(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).m3372a(true).m3373a();

    /* renamed from: f */
    public static final ConnectionSpec f41465f = new Builder(false).m3373a();

    /* renamed from: g */
    public final boolean f41466g;

    /* renamed from: h */
    public final boolean f41467h;

    /* renamed from: i */
    public final String[] f41468i;

    /* renamed from: j */
    public final String[] f41469j;

    public ConnectionSpec(Builder builder) {
        this.f41466g = builder.f41470a;
        this.f41468i = builder.f41471b;
        this.f41469j = builder.f41472c;
        this.f41467h = builder.f41473d;
    }

    /* renamed from: a */
    public List<CipherSuite> m3380a() {
        String[] strArr = this.f41468i;
        if (strArr != null) {
            return CipherSuite.m3382a(strArr);
        }
        return null;
    }

    /* renamed from: b */
    public boolean m3377b() {
        return this.f41466g;
    }

    /* renamed from: c */
    public boolean m3375c() {
        return this.f41467h;
    }

    /* renamed from: d */
    public List<TlsVersion> m3374d() {
        String[] strArr = this.f41469j;
        if (strArr != null) {
            return TlsVersion.m3090a(strArr);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) obj;
        boolean z = this.f41466g;
        if (z != connectionSpec.f41466g) {
            return false;
        }
        return !z || (Arrays.equals(this.f41468i, connectionSpec.f41468i) && Arrays.equals(this.f41469j, connectionSpec.f41469j) && this.f41467h == connectionSpec.f41467h);
    }

    public int hashCode() {
        if (this.f41466g) {
            return ((((527 + Arrays.hashCode(this.f41468i)) * 31) + Arrays.hashCode(this.f41469j)) * 31) + (!this.f41467h ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.f41466g) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m3380a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m3374d(), "[all enabled]") + ", supportsTlsExtensions=" + this.f41467h + ")";
    }

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public boolean f41470a;

        /* renamed from: b */
        public String[] f41471b;

        /* renamed from: c */
        public String[] f41472c;

        /* renamed from: d */
        public boolean f41473d;

        public Builder(boolean z) {
            this.f41470a = z;
        }

        /* renamed from: a */
        public Builder m3370a(CipherSuite... cipherSuiteArr) {
            if (this.f41470a) {
                String[] strArr = new String[cipherSuiteArr.length];
                for (int i = 0; i < cipherSuiteArr.length; i++) {
                    strArr[i] = cipherSuiteArr[i].f41458qb;
                }
                return m3371a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: b */
        public Builder m3368b(String... strArr) {
            if (!this.f41470a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f41472c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public Builder(ConnectionSpec connectionSpec) {
            this.f41470a = connectionSpec.f41466g;
            this.f41471b = connectionSpec.f41468i;
            this.f41472c = connectionSpec.f41469j;
            this.f41473d = connectionSpec.f41467h;
        }

        /* renamed from: a */
        public Builder m3371a(String... strArr) {
            if (!this.f41470a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f41471b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        /* renamed from: a */
        public Builder m3369a(TlsVersion... tlsVersionArr) {
            if (this.f41470a) {
                String[] strArr = new String[tlsVersionArr.length];
                for (int i = 0; i < tlsVersionArr.length; i++) {
                    strArr[i] = tlsVersionArr[i].f41689g;
                }
                return m3368b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        /* renamed from: a */
        public Builder m3372a(boolean z) {
            if (this.f41470a) {
                this.f41473d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        /* renamed from: a */
        public ConnectionSpec m3373a() {
            return new ConnectionSpec(this);
        }
    }

    /* renamed from: a */
    public void m3378a(SSLSocket sSLSocket, boolean z) {
        ConnectionSpec b = m3376b(sSLSocket, z);
        String[] strArr = b.f41469j;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b.f41468i;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    /* renamed from: b */
    public final ConnectionSpec m3376b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.f41468i != null) {
            strArr = Util.m3056a(CipherSuite.f41390a, sSLSocket.getEnabledCipherSuites(), this.f41468i);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f41469j != null) {
            strArr2 = Util.m3056a(Util.f41701j, sSLSocket.getEnabledProtocols(), this.f41469j);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a = Util.m3057a(CipherSuite.f41390a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a != -1) {
            strArr = Util.m3046a(strArr, supportedCipherSuites[a]);
        }
        return new Builder(this).m3371a(strArr).m3368b(strArr2).m3373a();
    }

    /* renamed from: a */
    public boolean m3379a(SSLSocket sSLSocket) {
        if (!this.f41466g) {
            return false;
        }
        String[] strArr = this.f41469j;
        if (strArr != null && !Util.m3043b(Util.f41701j, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f41468i;
        return strArr2 == null || Util.m3043b(CipherSuite.f41390a, strArr2, sSLSocket.getEnabledCipherSuites());
    }
}
