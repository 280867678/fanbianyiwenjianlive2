package p451h;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p426f.p430s.C7520t;
import p426f.p431t.C7529b;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;

/* renamed from: h.l */
/* loaded from: classes2.dex */
public final class C7888l {

    /* renamed from: a */
    private static final C7679i[] f30980a;

    /* renamed from: b */
    private static final C7679i[] f30981b;

    /* renamed from: c */
    public static final C7888l f30982c;

    /* renamed from: d */
    public static final C7888l f30983d;

    /* renamed from: e */
    public static final C7888l f30984e;

    /* renamed from: h */
    private final boolean f30987h;

    /* renamed from: i */
    private final boolean f30988i;

    /* renamed from: j */
    private final String[] f30989j;

    /* renamed from: k */
    private final String[] f30990k;

    /* renamed from: g */
    public static final C7890b f30986g = new C7890b(null);

    /* renamed from: f */
    public static final C7888l f30985f = new C7889a(false).m901a();

    /* renamed from: h.l$a */
    /* loaded from: classes2.dex */
    public static final class C7889a {

        /* renamed from: a */
        private boolean f30991a;

        /* renamed from: b */
        private String[] f30992b;

        /* renamed from: c */
        private String[] f30993c;

        /* renamed from: d */
        private boolean f30994d;

        public C7889a(C7888l c7888l) {
            C7603l.m1980e(c7888l, "connectionSpec");
            this.f30991a = c7888l.m905f();
            this.f30992b = c7888l.f30989j;
            this.f30993c = c7888l.f30990k;
            this.f30994d = c7888l.m903h();
        }

        public C7889a(boolean z) {
            this.f30991a = z;
        }

        /* renamed from: a */
        public final C7888l m901a() {
            return new C7888l(this.f30991a, this.f30994d, this.f30992b, this.f30993c);
        }

        /* renamed from: b */
        public final C7889a m900b(String... strArr) {
            C7603l.m1980e(strArr, "cipherSuites");
            if (this.f30991a) {
                if (!(!(strArr.length == 0))) {
                    throw new IllegalArgumentException("At least one cipher suite is required".toString());
                }
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                this.f30992b = (String[]) clone;
                return this;
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        /* renamed from: c */
        public final C7889a m899c(C7679i... c7679iArr) {
            C7603l.m1980e(c7679iArr, "cipherSuites");
            if (this.f30991a) {
                ArrayList arrayList = new ArrayList(c7679iArr.length);
                for (C7679i c7679i : c7679iArr) {
                    arrayList.add(c7679i.m1660c());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return m900b((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        /* renamed from: d */
        public final C7889a m898d(boolean z) {
            if (this.f30991a) {
                this.f30994d = z;
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        /* renamed from: e */
        public final C7889a m897e(String... strArr) {
            C7603l.m1980e(strArr, "tlsVersions");
            if (this.f30991a) {
                if (!(!(strArr.length == 0))) {
                    throw new IllegalArgumentException("At least one TLS version is required".toString());
                }
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                this.f30993c = (String[]) clone;
                return this;
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        /* renamed from: f */
        public final C7889a m896f(EnumC7677h0... enumC7677h0Arr) {
            C7603l.m1980e(enumC7677h0Arr, "tlsVersions");
            if (this.f30991a) {
                ArrayList arrayList = new ArrayList(enumC7677h0Arr.length);
                for (EnumC7677h0 enumC7677h0 : enumC7677h0Arr) {
                    arrayList.add(enumC7677h0.javaName());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return m897e((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
    }

    /* renamed from: h.l$b */
    /* loaded from: classes2.dex */
    public static final class C7890b {
        private C7890b() {
        }

        public /* synthetic */ C7890b(C7598g c7598g) {
            this();
        }
    }

    static {
        C7679i c7679i = C7679i.f30279m1;
        C7679i c7679i2 = C7679i.f30282n1;
        C7679i c7679i3 = C7679i.f30285o1;
        C7679i c7679i4 = C7679i.f30238Y0;
        C7679i c7679i5 = C7679i.f30249c1;
        C7679i c7679i6 = C7679i.f30240Z0;
        C7679i c7679i7 = C7679i.f30252d1;
        C7679i c7679i8 = C7679i.f30270j1;
        C7679i c7679i9 = C7679i.f30267i1;
        C7679i[] c7679iArr = {c7679i, c7679i2, c7679i3, c7679i4, c7679i5, c7679i6, c7679i7, c7679i8, c7679i9};
        f30980a = c7679iArr;
        C7679i[] c7679iArr2 = {c7679i, c7679i2, c7679i3, c7679i4, c7679i5, c7679i6, c7679i7, c7679i8, c7679i9, C7679i.f30208J0, C7679i.f30210K0, C7679i.f30263h0, C7679i.f30266i0, C7679i.f30199F, C7679i.f30207J, C7679i.f30268j};
        f30981b = c7679iArr2;
        C7889a m899c = new C7889a(true).m899c((C7679i[]) Arrays.copyOf(c7679iArr, c7679iArr.length));
        EnumC7677h0 enumC7677h0 = EnumC7677h0.TLS_1_3;
        EnumC7677h0 enumC7677h02 = EnumC7677h0.TLS_1_2;
        f30982c = m899c.m896f(enumC7677h0, enumC7677h02).m898d(true).m901a();
        f30983d = new C7889a(true).m899c((C7679i[]) Arrays.copyOf(c7679iArr2, c7679iArr2.length)).m896f(enumC7677h0, enumC7677h02).m898d(true).m901a();
        f30984e = new C7889a(true).m899c((C7679i[]) Arrays.copyOf(c7679iArr2, c7679iArr2.length)).m896f(enumC7677h0, enumC7677h02, EnumC7677h0.TLS_1_1, EnumC7677h0.TLS_1_0).m898d(true).m901a();
    }

    public C7888l(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f30987h = z;
        this.f30988i = z2;
        this.f30989j = strArr;
        this.f30990k = strArr2;
    }

    /* renamed from: g */
    private final C7888l m904g(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        Comparator m2040b;
        if (this.f30989j != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            C7603l.m1981d(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = C7687b.m1640B(enabledCipherSuites2, this.f30989j, C7679i.f30294r1.m1656c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f30990k != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            C7603l.m1981d(enabledProtocols2, "sslSocket.enabledProtocols");
            String[] strArr = this.f30990k;
            m2040b = C7529b.m2040b();
            enabledProtocols = C7687b.m1640B(enabledProtocols2, strArr, m2040b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C7603l.m1981d(supportedCipherSuites, "supportedCipherSuites");
        int m1597u = C7687b.m1597u(supportedCipherSuites, "TLS_FALLBACK_SCSV", C7679i.f30294r1.m1656c());
        if (z && m1597u != -1) {
            C7603l.m1981d(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[m1597u];
            C7603l.m1981d(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = C7687b.m1606l(enabledCipherSuites, str);
        }
        C7889a c7889a = new C7889a(this);
        C7603l.m1981d(enabledCipherSuites, "cipherSuitesIntersection");
        C7889a m900b = c7889a.m900b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        C7603l.m1981d(enabledProtocols, "tlsVersionsIntersection");
        return m900b.m897e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).m901a();
    }

    /* renamed from: c */
    public final void m908c(SSLSocket sSLSocket, boolean z) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7888l m904g = m904g(sSLSocket, z);
        if (m904g.m902i() != null) {
            sSLSocket.setEnabledProtocols(m904g.f30990k);
        }
        if (m904g.m907d() != null) {
            sSLSocket.setEnabledCipherSuites(m904g.f30989j);
        }
    }

    /* renamed from: d */
    public final List<C7679i> m907d() {
        List<C7679i> m2073M;
        String[] strArr = this.f30989j;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(C7679i.f30294r1.m1657b(str));
            }
            m2073M = C7520t.m2073M(arrayList);
            return m2073M;
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m906e(SSLSocket sSLSocket) {
        Comparator m2040b;
        C7603l.m1980e(sSLSocket, "socket");
        if (!this.f30987h) {
            return false;
        }
        String[] strArr = this.f30990k;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            m2040b = C7529b.m2040b();
            if (!C7687b.m1600r(strArr, enabledProtocols, m2040b)) {
                return false;
            }
        }
        String[] strArr2 = this.f30989j;
        return strArr2 == null || C7687b.m1600r(strArr2, sSLSocket.getEnabledCipherSuites(), C7679i.f30294r1.m1656c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7888l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.f30987h;
        C7888l c7888l = (C7888l) obj;
        if (z != c7888l.f30987h) {
            return false;
        }
        return !z || (Arrays.equals(this.f30989j, c7888l.f30989j) && Arrays.equals(this.f30990k, c7888l.f30990k) && this.f30988i == c7888l.f30988i);
    }

    /* renamed from: f */
    public final boolean m905f() {
        return this.f30987h;
    }

    /* renamed from: h */
    public final boolean m903h() {
        return this.f30988i;
    }

    public int hashCode() {
        if (this.f30987h) {
            String[] strArr = this.f30989j;
            int i = 0;
            int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
            String[] strArr2 = this.f30990k;
            if (strArr2 != null) {
                i = Arrays.hashCode(strArr2);
            }
            return ((hashCode + i) * 31) + (!this.f30988i ? 1 : 0);
        }
        return 17;
    }

    /* renamed from: i */
    public final List<EnumC7677h0> m902i() {
        List<EnumC7677h0> m2073M;
        String[] strArr = this.f30990k;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(EnumC7677h0.Companion.m1663a(str));
            }
            m2073M = C7520t.m2073M(arrayList);
            return m2073M;
        }
        return null;
    }

    public String toString() {
        if (!this.f30987h) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(m907d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(m902i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f30988i + ')';
    }
}
