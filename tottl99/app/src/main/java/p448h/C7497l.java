package p448h;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p423f.p427s.C7151t;
import p423f.p428t.C7160b;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;

/* renamed from: h.l */
/* loaded from: classes2.dex */
public final class C7497l {

    /* renamed from: a */
    private static final C7309i[] f27269a;

    /* renamed from: b */
    private static final C7309i[] f27270b;

    /* renamed from: c */
    public static final C7497l f27271c;

    /* renamed from: d */
    public static final C7497l f27272d;

    /* renamed from: e */
    public static final C7497l f27273e;

    /* renamed from: h */
    private final boolean f27276h;

    /* renamed from: i */
    private final boolean f27277i;

    /* renamed from: j */
    private final String[] f27278j;

    /* renamed from: k */
    private final String[] f27279k;

    /* renamed from: g */
    public static final C7499b f27275g = new C7499b(null);

    /* renamed from: f */
    public static final C7497l f27274f = new C7498a(false).mo25813a();

    /* renamed from: h.l$a */
    /* loaded from: classes2.dex */
    public static final class C7498a {

        /* renamed from: a */
        private boolean f27280a;

        /* renamed from: b */
        private String[] f27281b;

        /* renamed from: c */
        private String[] f27282c;

        /* renamed from: d */
        private boolean f27283d;

        public C7498a(C7497l c7497l) {
            C7234l.m30617e(c7497l, "connectionSpec");
            this.f27280a = c7497l.mo25808f();
            this.f27281b = c7497l.f27278j;
            this.f27282c = c7497l.f27279k;
            this.f27283d = c7497l.mo25809h();
        }

        public C7498a(boolean z) {
            this.f27280a = z;
        }

        /* renamed from: a */
        public final C7497l mo25813a() {
            return new C7497l(this.f27280a, this.f27283d, this.f27281b, this.f27282c);
        }

        /* renamed from: b */
        public final C7498a mo25814b(String... strArr) {
            C7234l.m30617e(strArr, "cipherSuites");
            if (this.f27280a) {
                if (!(!(strArr.length == 0))) {
                    throw new IllegalArgumentException("At least one cipher suite is required".toString());
                }
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                this.f27281b = (String[]) clone;
                return this;
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        /* renamed from: c */
        public final C7498a mo25815c(C7309i... c7309iArr) {
            C7234l.m30617e(c7309iArr, "cipherSuites");
            if (this.f27280a) {
                ArrayList arrayList = new ArrayList(c7309iArr.length);
                for (C7309i c7309i : c7309iArr) {
                    arrayList.add(c7309i.mo25326c());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return mo25814b((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }

        /* renamed from: d */
        public final C7498a mo25816d(boolean z) {
            if (this.f27280a) {
                this.f27283d = z;
                return this;
            }
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }

        /* renamed from: e */
        public final C7498a mo25817e(String... strArr) {
            C7234l.m30617e(strArr, "tlsVersions");
            if (this.f27280a) {
                if (!(!(strArr.length == 0))) {
                    throw new IllegalArgumentException("At least one TLS version is required".toString());
                }
                Object clone = strArr.clone();
                Objects.requireNonNull(clone, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                this.f27282c = (String[]) clone;
                return this;
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }

        /* renamed from: f */
        public final C7498a mo25818f(EnumC7307h0... enumC7307h0Arr) {
            C7234l.m30617e(enumC7307h0Arr, "tlsVersions");
            if (this.f27280a) {
                ArrayList arrayList = new ArrayList(enumC7307h0Arr.length);
                for (EnumC7307h0 enumC7307h0 : enumC7307h0Arr) {
                    arrayList.add(enumC7307h0.javaName());
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                String[] strArr = (String[]) array;
                return mo25817e((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
    }

    /* renamed from: h.l$b */
    /* loaded from: classes2.dex */
    public static final class C7499b {
        private C7499b() {
        }

        public /* synthetic */ C7499b(C7229g c7229g) {
            this();
        }
    }

    static {
        C7309i c7309i = C7309i.f26671m1;
        C7309i c7309i2 = C7309i.f26674n1;
        C7309i c7309i3 = C7309i.f26677o1;
        C7309i c7309i4 = C7309i.f26630Y0;
        C7309i c7309i5 = C7309i.f26641c1;
        C7309i c7309i6 = C7309i.f26632Z0;
        C7309i c7309i7 = C7309i.f26644d1;
        C7309i c7309i8 = C7309i.f26662j1;
        C7309i c7309i9 = C7309i.f26659i1;
        C7309i[] c7309iArr = {c7309i, c7309i2, c7309i3, c7309i4, c7309i5, c7309i6, c7309i7, c7309i8, c7309i9};
        f27269a = c7309iArr;
        C7309i[] c7309iArr2 = {c7309i, c7309i2, c7309i3, c7309i4, c7309i5, c7309i6, c7309i7, c7309i8, c7309i9, C7309i.f26600J0, C7309i.f26602K0, C7309i.f26655h0, C7309i.f26658i0, C7309i.f26591F, C7309i.f26599J, C7309i.f26660j};
        f27270b = c7309iArr2;
        C7498a mo25815c = new C7498a(true).mo25815c((C7309i[]) Arrays.copyOf(c7309iArr, c7309iArr.length));
        EnumC7307h0 enumC7307h0 = EnumC7307h0.TLS_1_3;
        EnumC7307h0 enumC7307h02 = EnumC7307h0.TLS_1_2;
        f27271c = mo25815c.mo25818f(enumC7307h0, enumC7307h02).mo25816d(true).mo25813a();
        f27272d = new C7498a(true).mo25815c((C7309i[]) Arrays.copyOf(c7309iArr2, c7309iArr2.length)).mo25818f(enumC7307h0, enumC7307h02).mo25816d(true).mo25813a();
        f27273e = new C7498a(true).mo25815c((C7309i[]) Arrays.copyOf(c7309iArr2, c7309iArr2.length)).mo25818f(enumC7307h0, enumC7307h02, EnumC7307h0.TLS_1_1, EnumC7307h0.TLS_1_0).mo25816d(true).mo25813a();
    }

    public C7497l(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.f27276h = z;
        this.f27277i = z2;
        this.f27278j = strArr;
        this.f27279k = strArr2;
    }

    /* renamed from: g */
    private final C7497l m31805g(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        Comparator m30544b;
        if (this.f27278j != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            C7234l.m30616d(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = C7313b.m30978B(enabledCipherSuites2, this.f27278j, C7309i.f26686r1.mo25331c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f27279k != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            C7234l.m30616d(enabledProtocols2, "sslSocket.enabledProtocols");
            String[] strArr = this.f27279k;
            m30544b = C7160b.m30544b();
            enabledProtocols = C7313b.m30978B(enabledProtocols2, strArr, m30544b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        C7234l.m30616d(supportedCipherSuites, "supportedCipherSuites");
        int m31019u = C7313b.m31019u(supportedCipherSuites, "TLS_FALLBACK_SCSV", C7309i.f26686r1.mo25331c());
        if (z && m31019u != -1) {
            C7234l.m30616d(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[m31019u];
            C7234l.m30616d(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = C7313b.m31010l(enabledCipherSuites, str);
        }
        C7498a c7498a = new C7498a(this);
        C7234l.m30616d(enabledCipherSuites, "cipherSuitesIntersection");
        C7498a mo25814b = c7498a.mo25814b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        C7234l.m30616d(enabledProtocols, "tlsVersionsIntersection");
        return mo25814b.mo25817e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).mo25813a();
    }

    /* renamed from: c */
    public final void mo25804c(SSLSocket sSLSocket, boolean z) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7497l m31805g = m31805g(sSLSocket, z);
        if (m31805g.mo25811i() != null) {
            sSLSocket.setEnabledProtocols(m31805g.f27279k);
        }
        if (m31805g.mo25805d() != null) {
            sSLSocket.setEnabledCipherSuites(m31805g.f27278j);
        }
    }

    /* renamed from: d */
    public final List<C7309i> mo25805d() {
        List<C7309i> m30508J;
        String[] strArr = this.f27278j;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(C7309i.f26686r1.mo25330b(str));
            }
            m30508J = C7151t.m30508J(arrayList);
            return m30508J;
        }
        return null;
    }

    /* renamed from: e */
    public final boolean mo25806e(SSLSocket sSLSocket) {
        Comparator m30544b;
        C7234l.m30617e(sSLSocket, "socket");
        if (!this.f27276h) {
            return false;
        }
        String[] strArr = this.f27279k;
        if (strArr != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            m30544b = C7160b.m30544b();
            if (!C7313b.m31016r(strArr, enabledProtocols, m30544b)) {
                return false;
            }
        }
        String[] strArr2 = this.f27278j;
        return strArr2 == null || C7313b.m31016r(strArr2, sSLSocket.getEnabledCipherSuites(), C7309i.f26686r1.mo25331c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7497l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.f27276h;
        C7497l c7497l = (C7497l) obj;
        if (z != c7497l.f27276h) {
            return false;
        }
        return !z || (Arrays.equals(this.f27278j, c7497l.f27278j) && Arrays.equals(this.f27279k, c7497l.f27279k) && this.f27277i == c7497l.f27277i);
    }

    /* renamed from: f */
    public final boolean mo25808f() {
        return this.f27276h;
    }

    /* renamed from: h */
    public final boolean mo25809h() {
        return this.f27277i;
    }

    public int hashCode() {
        if (this.f27276h) {
            String[] strArr = this.f27278j;
            int i = 0;
            int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
            String[] strArr2 = this.f27279k;
            if (strArr2 != null) {
                i = Arrays.hashCode(strArr2);
            }
            return ((hashCode + i) * 31) + (!this.f27277i ? 1 : 0);
        }
        return 17;
    }

    /* renamed from: i */
    public final List<EnumC7307h0> mo25811i() {
        List<EnumC7307h0> m30508J;
        String[] strArr = this.f27279k;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(EnumC7307h0.Companion.mo25325a(str));
            }
            m30508J = C7151t.m30508J(arrayList);
            return m30508J;
        }
        return null;
    }

    public String toString() {
        if (!this.f27276h) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(mo25805d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(mo25811i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f27277i + ')';
    }
}
