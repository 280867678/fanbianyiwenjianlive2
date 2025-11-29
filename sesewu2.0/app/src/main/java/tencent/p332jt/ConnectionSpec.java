package tencent.p332jt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import tencent.p363kt.C3002e;
import tencent.p583s1.outline;

/* renamed from: tencent.jt.n */
/* loaded from: classes.dex */
public final class ConnectionSpec {

    /* renamed from: e */
    public static final CipherSuite[] f12237e;

    /* renamed from: f */
    public static final CipherSuite[] f12238f;

    /* renamed from: g */
    public static final ConnectionSpec f12239g;

    /* renamed from: h */
    public static final ConnectionSpec f12240h = new ConnectionSpec(new C2799a(false));

    /* renamed from: a */
    public final boolean f12241a;

    /* renamed from: b */
    public final boolean f12242b;
    @Nullable

    /* renamed from: c */
    public final String[] f12243c;
    @Nullable

    /* renamed from: d */
    public final String[] f12244d;

    /* compiled from: ConnectionSpec.java */
    /* renamed from: tencent.jt.n$a */
    /* loaded from: classes.dex */
    public static final class C2799a {

        /* renamed from: a */
        public boolean f12245a;
        @Nullable

        /* renamed from: b */
        public String[] f12246b;
        @Nullable

        /* renamed from: c */
        public String[] f12247c;

        /* renamed from: d */
        public boolean f12248d;

        public C2799a(boolean z) {
            this.f12245a = z;
        }

        /* renamed from: a */
        public C2799a m7626a(String... strArr) {
            if (!this.f12245a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f12246b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        /* renamed from: b */
        public C2799a m7625b(CipherSuite... lVarArr) {
            if (this.f12245a) {
                String[] strArr = new String[lVarArr.length];
                for (int i = 0; i < lVarArr.length; i++) {
                    strArr[i] = lVarArr[i].f12226a;
                }
                m7626a(strArr);
                return this;
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        /* renamed from: c */
        public C2799a m7624c(boolean z) {
            if (this.f12245a) {
                this.f12248d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        /* renamed from: d */
        public C2799a m7623d(String... strArr) {
            if (!this.f12245a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.f12247c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        /* renamed from: e */
        public C2799a m7622e(TlsVersion... m0VarArr) {
            if (this.f12245a) {
                String[] strArr = new String[m0VarArr.length];
                for (int i = 0; i < m0VarArr.length; i++) {
                    strArr[i] = m0VarArr[i].javaName;
                }
                m7623d(strArr);
                return this;
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
    }

    static {
        CipherSuite lVar = CipherSuite.f12223p;
        CipherSuite lVar2 = CipherSuite.f12224q;
        CipherSuite lVar3 = CipherSuite.f12225r;
        CipherSuite lVar4 = CipherSuite.f12217j;
        CipherSuite lVar5 = CipherSuite.f12219l;
        CipherSuite lVar6 = CipherSuite.f12218k;
        CipherSuite lVar7 = CipherSuite.f12220m;
        CipherSuite lVar8 = CipherSuite.f12222o;
        CipherSuite lVar9 = CipherSuite.f12221n;
        CipherSuite[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9};
        f12237e = lVarArr;
        CipherSuite[] lVarArr2 = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, CipherSuite.f12215h, CipherSuite.f12216i, CipherSuite.f12213f, CipherSuite.f12214g, CipherSuite.f12211d, CipherSuite.f12212e, CipherSuite.f12210c};
        f12238f = lVarArr2;
        C2799a aVar = new C2799a(true);
        aVar.m7625b(lVarArr);
        TlsVersion m0Var = TlsVersion.TLS_1_3;
        TlsVersion m0Var2 = TlsVersion.TLS_1_2;
        aVar.m7622e(m0Var, m0Var2);
        aVar.m7624c(true);
        C2799a aVar2 = new C2799a(true);
        aVar2.m7625b(lVarArr2);
        aVar2.m7622e(m0Var, m0Var2);
        aVar2.m7624c(true);
        f12239g = new ConnectionSpec(aVar2);
        C2799a aVar3 = new C2799a(true);
        aVar3.m7625b(lVarArr2);
        aVar3.m7622e(m0Var, m0Var2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        aVar3.m7624c(true);
    }

    public ConnectionSpec(C2799a aVar) {
        this.f12241a = aVar.f12245a;
        this.f12243c = aVar.f12246b;
        this.f12244d = aVar.f12247c;
        this.f12242b = aVar.f12248d;
    }

    /* renamed from: a */
    public boolean m7627a(SSLSocket sSLSocket) {
        if (!this.f12241a) {
            return false;
        }
        String[] strArr = this.f12244d;
        if (strArr != null && !C3002e.m7289s(C3002e.f12983i, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f12243c;
        if (strArr2 == null) {
            return true;
        }
        Map<String, CipherSuite> map = CipherSuite.f12209b;
        return C3002e.m7289s(C2776b.f12081a, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ConnectionSpec)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ConnectionSpec nVar = (ConnectionSpec) obj;
        boolean z = this.f12241a;
        if (z != nVar.f12241a) {
            return false;
        }
        return !z || (Arrays.equals(this.f12243c, nVar.f12243c) && Arrays.equals(this.f12244d, nVar.f12244d) && this.f12242b == nVar.f12242b);
    }

    public int hashCode() {
        if (this.f12241a) {
            return ((((527 + Arrays.hashCode(this.f12243c)) * 31) + Arrays.hashCode(this.f12244d)) * 31) + (!this.f12242b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        List list;
        if (!this.f12241a) {
            return "ConnectionSpec()";
        }
        StringBuilder T = outline.m3646T("ConnectionSpec(cipherSuites=");
        String[] strArr = this.f12243c;
        List list2 = null;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(CipherSuite.m7631a(str));
            }
            list = Collections.unmodifiableList(arrayList);
        } else {
            list = null;
        }
        T.append(Objects.toString(list, "[all enabled]"));
        T.append(", tlsVersions=");
        String[] strArr2 = this.f12244d;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                arrayList2.add(TlsVersion.m7628a(str2));
            }
            list2 = Collections.unmodifiableList(arrayList2);
        }
        T.append(Objects.toString(list2, "[all enabled]"));
        T.append(", supportsTlsExtensions=");
        T.append(this.f12242b);
        T.append(")");
        return T.toString();
    }
}
