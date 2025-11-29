package p446h;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p421f.p425s.C7178t;
import p421f.p426t.C7187b;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;

/* renamed from: h.l */
/* loaded from: classes2.dex */
public final class C7524l {

    /* renamed from: a */
    private static final C7336i[] f30118a;

    /* renamed from: b */
    private static final C7336i[] f30119b;

    /* renamed from: c */
    public static final C7524l f30120c;

    /* renamed from: d */
    public static final C7524l f30121d;

    /* renamed from: e */
    public static final C7524l f30122e;

    /* renamed from: h */
    private final boolean f30125h;

    /* renamed from: i */
    private final boolean f30126i;

    /* renamed from: j */
    private final String[] f30127j;

    /* renamed from: k */
    private final String[] f30128k;

    /* renamed from: g */
    public static final C7526b f30124g = new C7526b(null);

    /* renamed from: f */
    public static final C7524l f30123f = new C7525a(false).m853a();

    /* renamed from: h.l$a */
    /* loaded from: classes2.dex */
    public static final class C7525a {

        /* renamed from: a */
        private boolean f30129a;

        /* renamed from: b */
        private String[] f30130b;

        /* renamed from: c */
        private String[] f30131c;

        /* renamed from: d */
        private boolean f30132d;

        public C7525a(C7524l c7524l) {
            C7261l.m1863e(c7524l, "connectionSpec");
            this.f30129a = c7524l.m857f();
            this.f30130b = c7524l.f30127j;
            this.f30131c = c7524l.f30128k;
            this.f30132d = c7524l.m855h();
        }

        public C7525a(boolean z) {
            this.f30129a = z;
        }

        /* renamed from: a */
        public final C7524l m853a() {
            return new C7524l(this.f30129a, this.f30132d, this.f30130b, this.f30131c);
        }

        /* renamed from: b */
        public final C7525a m852b(String... strArr) {
            C7261l.m1863e(strArr, "cipherSuites");
            if (this.f30129a) {
                if (!(!(strArr.length == 0))) {
                    throw new IllegalArgumentException("At least one cipher suite is required".toString());
                }
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                this.f30130b = (String[]) clone;
                return this;
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        /* renamed from: c */
        public final C7525a m851c(C7336i... c7336iArr) {
            C7261l.m1863e(c7336iArr, "cipherSuites");
            if (this.f30129a) {
                ArrayList arrayList = new ArrayList(c7336iArr.length);
                for (C7336i c7336i : c7336iArr) {
                    arrayList.add(c7336i.m1549c());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return m852b((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        /* renamed from: d */
        public final C7525a m850d(boolean z) {
            if (this.f30129a) {
                this.f30132d = z;
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        /* renamed from: e */
        public final C7525a m849e(String... strArr) {
            C7261l.m1863e(strArr, "tlsVersions");
            if (this.f30129a) {
                if (!(!(strArr.length == 0))) {
                    throw new IllegalArgumentException("At least one TLS version is required".toString());
                }
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                this.f30131c = (String[]) clone;
                return this;
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        /* renamed from: f */
        public final C7525a m848f(EnumC7334h0... enumC7334h0Arr) {
            C7261l.m1863e(enumC7334h0Arr, "tlsVersions");
            if (this.f30129a) {
                ArrayList arrayList = new ArrayList(enumC7334h0Arr.length);
                for (EnumC7334h0 enumC7334h0 : enumC7334h0Arr) {
                    arrayList.add(enumC7334h0.javaName());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return m849e((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
    }

    /* renamed from: h.l$b */
    /* loaded from: classes2.dex */
    public static final class C7526b {
        private C7526b() {
        }

        public /* synthetic */ C7526b(C7256g c7256g) {
            this();
        }
    }

    static {
        C7336i c7336i = C7336i.f29520m1;
        C7336i c7336i2 = C7336i.f29523n1;
        C7336i c7336i3 = C7336i.f29526o1;
        C7336i c7336i4 = C7336i.f29479Y0;
        C7336i c7336i5 = C7336i.f29490c1;
        C7336i c7336i6 = C7336i.f29481Z0;
        C7336i c7336i7 = C7336i.f29493d1;
        C7336i c7336i8 = C7336i.f29511j1;
        C7336i c7336i9 = C7336i.f29508i1;
        C7336i[] c7336iArr = {c7336i, c7336i2, c7336i3, c7336i4, c7336i5, c7336i6, c7336i7, c7336i8, c7336i9};
        f30118a = c7336iArr;
        C7336i[] c7336iArr2 = {c7336i, c7336i2, c7336i3, c7336i4, c7336i5, c7336i6, c7336i7, c7336i8, c7336i9, C7336i.f29449J0, C7336i.f29451K0, C7336i.f29504h0, C7336i.f29507i0, C7336i.f29440F, C7336i.f29448J, C7336i.f29509j};
        f30119b = c7336iArr2;
        C7525a m851c = new C7525a(true).m851c((C7336i[]) Arrays.copyOf(c7336iArr, c7336iArr.length));
        EnumC7334h0 enumC7334h0 = EnumC7334h0.TLS_1_3;
        EnumC7334h0 enumC7334h02 = EnumC7334h0.TLS_1_2;
        f30120c = m851c.m848f(enumC7334h0, enumC7334h02).m850d(true).m853a();
        f30121d = new C7525a(true).m851c((C7336i[]) Arrays.copyOf(c7336iArr2, c7336iArr2.length)).m848f(enumC7334h0, enumC7334h02).m850d(true).m853a();
        f30122e = new C7525a(true).m851c((C7336i[]) Arrays.copyOf(c7336iArr2, c7336iArr2.length)).m848f(enumC7334h0, enumC7334h02, EnumC7334h0.TLS_1_1, EnumC7334h0.TLS_1_0).m850d(true).m853a();
    }

    public C7524l(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f30125h = z;
        this.f30126i = z2;
        this.f30127j = strArr;
        this.f30128k = strArr2;
    }

    /* renamed from: g */
    private final C7524l m856g(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        Comparator m1923b;
        if (this.f30127j != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            C7261l.m1864d(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = C7340b.m1536B(enabledCipherSuites2, this.f30127j, C7336i.f29535r1.m1545c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f30128k != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            C7261l.m1864d(enabledProtocols2, "sslSocket.enabledProtocols");
            String[] strArr = this.f30128k;
            m1923b = C7187b.m1923b();
            enabledProtocols = C7340b.m1536B(enabledProtocols2, strArr, m1923b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C7261l.m1864d(supportedCipherSuites, "supportedCipherSuites");
        int m1495u = C7340b.m1495u(supportedCipherSuites, "TLS_FALLBACK_SCSV", C7336i.f29535r1.m1545c());
        if (z && m1495u != -1) {
            C7261l.m1864d(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[m1495u];
            C7261l.m1864d(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = C7340b.m1504l(enabledCipherSuites, str);
        }
        C7525a c7525a = new C7525a(this);
        C7261l.m1864d(enabledCipherSuites, "cipherSuitesIntersection");
        C7525a m852b = c7525a.m852b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        C7261l.m1864d(enabledProtocols, "tlsVersionsIntersection");
        return m852b.m849e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).m853a();
    }

    /* renamed from: c */
    public final void m860c(SSLSocket sSLSocket, boolean z) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7524l m856g = m856g(sSLSocket, z);
        if (m856g.m854i() != null) {
            sSLSocket.setEnabledProtocols(m856g.f30128k);
        }
        if (m856g.m859d() != null) {
            sSLSocket.setEnabledCipherSuites(m856g.f30127j);
        }
    }

    /* renamed from: d */
    public final List<C7336i> m859d() {
        List<C7336i> m1958J;
        String[] strArr = this.f30127j;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(C7336i.f29535r1.m1546b(str));
            }
            m1958J = C7178t.m1958J(arrayList);
            return m1958J;
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m858e(SSLSocket sSLSocket) {
        Comparator m1923b;
        C7261l.m1863e(sSLSocket, "socket");
        if (!this.f30125h) {
            return false;
        }
        String[] strArr = this.f30128k;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            m1923b = C7187b.m1923b();
            if (!C7340b.m1498r(strArr, enabledProtocols, m1923b)) {
                return false;
            }
        }
        String[] strArr2 = this.f30127j;
        return strArr2 == null || C7340b.m1498r(strArr2, sSLSocket.getEnabledCipherSuites(), C7336i.f29535r1.m1545c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7524l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.f30125h;
        C7524l c7524l = (C7524l) obj;
        if (z != c7524l.f30125h) {
            return false;
        }
        return !z || (Arrays.equals(this.f30127j, c7524l.f30127j) && Arrays.equals(this.f30128k, c7524l.f30128k) && this.f30126i == c7524l.f30126i);
    }

    /* renamed from: f */
    public final boolean m857f() {
        return this.f30125h;
    }

    /* renamed from: h */
    public final boolean m855h() {
        return this.f30126i;
    }

    public int hashCode() {
        if (this.f30125h) {
            String[] strArr = this.f30127j;
            int i = 0;
            int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
            String[] strArr2 = this.f30128k;
            if (strArr2 != null) {
                i = Arrays.hashCode(strArr2);
            }
            return ((hashCode + i) * 31) + (!this.f30126i ? 1 : 0);
        }
        return 17;
    }

    /* renamed from: i */
    public final List<EnumC7334h0> m854i() {
        List<EnumC7334h0> m1958J;
        String[] strArr = this.f30128k;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(EnumC7334h0.Companion.m1552a(str));
            }
            m1958J = C7178t.m1958J(arrayList);
            return m1958J;
        }
        return null;
    }

    public String toString() {
        if (!this.f30125h) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m859d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m854i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f30126i + ')';
    }
}
